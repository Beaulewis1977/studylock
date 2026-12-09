package com.studylock.app

import android.content.Context
import android.os.SystemClock
import android.provider.Settings
import java.util.UUID

internal val sessionDurationRange = 15 * 60_000L..720 * 60_000L

internal enum class Outcome { COMPLETED, ENDED_EARLY, RECOVERED }

internal data class SessionView(
    val id: String,
    val mode: String,
    val durationMillis: Long,
    val startedAtMillis: Long,
    val plannedEndMillis: Long,
    val elapsedMillis: Long,
    val outcome: Outcome?,
) {
    val remainingMillis: Long get() = if (outcome == null) durationMillis - elapsedMillis else 0L
}

/** Reconcile the saved timer against elapsed real time, including time spent asleep. */
internal fun readSession(
    saved: Map<String, *>,
    boot: String,
    uptime: Long,
    now: Long,
): SessionView? {
    val id = saved["id"] as? String ?: return null
    val mode = saved["mode"] as? String ?: return null
    val duration = saved["duration"] as? Long ?: return null
    val startedAt = saved["startedAt"] as? Long ?: return null
    val startedUptime = saved["uptime"] as? Long ?: return null
    val startedBoot = saved["boot"] as? String ?: return null
    if (mode.isBlank() || duration !in sessionDurationRange || startedUptime < 0 ||
        startedAt !in 0..(Long.MAX_VALUE - duration)
    ) return null

    val outcome: Outcome?
    val elapsed: Long
    if ("outcome" in saved) {
        outcome = Outcome.entries.find { it.name == saved["outcome"] } ?: return null
        elapsed = saved["elapsed"] as? Long ?: return null
        if (elapsed !in 0..duration) return null
    } else if (boot != startedBoot || uptime < startedUptime) {
        // A reboot invalidates the monotonic time anchor. Never restart a stale timer.
        outcome = Outcome.RECOVERED
        elapsed = 0
    } else {
        elapsed = (uptime - startedUptime).coerceAtMost(duration)
        outcome = if (elapsed == duration) Outcome.COMPLETED else null
    }
    val plannedEnd = when {
        outcome == null -> now + (duration - elapsed)
        outcome == Outcome.COMPLETED && "outcome" !in saved -> now - (uptime - startedUptime - duration)
        outcome == Outcome.COMPLETED -> saved["endedAt"] as? Long ?: startedAt + duration
        else -> startedAt + duration
    }
    return SessionView(id, mode, duration, startedAt, plannedEnd, elapsed, outcome)
}

/** One local timer and its history. All callers run on the main thread. */
internal class SessionStore(context: Context) {
    private val prefs = context.getSharedPreferences("focus_session", Context.MODE_PRIVATE)
    private val boot = try {
        Settings.Global.getInt(context.contentResolver, Settings.Global.BOOT_COUNT, -1)
            .takeIf { it >= 0 }?.toString() ?: processBootFallback
    } catch (_: SecurityException) {
        processBootFallback
    }

    init {
        history() // Enforce retention at launch, even if the history screen is never opened.
    }

    fun current(): SessionView? {
        val saved = prefs.all
        val now = System.currentTimeMillis()
        val view = readSession(saved, boot, SystemClock.elapsedRealtime(), now)
        if (view?.outcome != null) {
            val endedAt = saved["endedAt"] as? Long ?: saveOutcome(view)
            if (endedAt <= now - historyRetentionMillis) {
                dismiss(view)
                return null
            }
        }
        return view
    }

    fun start(mode: String, durationMillis: Long): SessionView {
        current()?.let { return it }
        require(mode.isNotBlank() && durationMillis in sessionDurationRange)
        val id = UUID.randomUUID().toString()
        val now = System.currentTimeMillis()
        prefs.edit().remove("elapsed").remove("outcome").remove("endedAt")
            .putString("id", id)
            .putString("mode", mode)
            .putLong("duration", durationMillis)
            .putLong("startedAt", now)
            .putLong("uptime", SystemClock.elapsedRealtime())
            .putString("boot", boot)
            .apply()
        return SessionView(id, mode, durationMillis, now, now + durationMillis, 0, null)
    }

    fun end(session: SessionView): SessionView? {
        val latest = current() ?: return null
        if (latest.id != session.id || latest.outcome != null) return latest
        return latest.copy(outcome = Outcome.ENDED_EARLY).also(::saveOutcome)
    }

    fun dismiss(session: SessionView) {
        if (session.outcome != null && prefs.all["id"] == session.id) {
            prefs.edit().clear().putStringSet("history", storedHistory()).apply()
        }
    }

    private fun storedHistory() = (prefs.all["history"] as? Set<*>)
        .orEmpty().filterIsInstance<String>().toSet()

    fun history(): List<SessionHistoryEntry> {
        val stored = storedHistory()
        val recent = recentHistory(stored.mapNotNull(SessionHistoryEntry::decode), System.currentTimeMillis())
        if (stored.size != recent.size) {
            prefs.edit().putStringSet("history", recent.map { it.encode() }.toSet()).apply()
        }
        return recent
    }

    fun clearHistory() {
        prefs.edit().remove("history").apply()
    }

    private fun saveOutcome(view: SessionView): Long {
        val outcome = requireNotNull(view.outcome)
        val now = System.currentTimeMillis()
        val endedAt = when (outcome) {
            Outcome.COMPLETED -> view.plannedEndMillis
            Outcome.ENDED_EARLY -> if (prefs.contains("outcome")) view.startedAtMillis + view.elapsedMillis else now
            Outcome.RECOVERED -> now
        }
        val entry = SessionHistoryEntry(view.id, view.mode, view.startedAtMillis, endedAt,
            view.durationMillis, view.elapsedMillis, outcome)
        val recent = recentHistory(listOf(entry) + history(), now)
        // Finish and archive together so a restart or dismissal cannot duplicate a result.
        prefs.edit().putString("outcome", outcome.name).putLong("elapsed", view.elapsedMillis)
            .putLong("endedAt", endedAt).putStringSet("history", recent.map { it.encode() }.toSet()).apply()
        return endedAt
    }

    private companion object {
        // Devices that withhold the boot count can safely resume only within this process.
        val processBootFallback = UUID.randomUUID().toString()
    }
}
