package com.studylock.app

import org.json.JSONException
import org.json.JSONObject

internal const val historyRetentionMillis = 90L * 24 * 60 * 60 * 1000

internal data class SessionHistoryEntry(
    val id: String,
    val mode: String,
    val startedAtMillis: Long,
    val endedAtMillis: Long,
    val durationMillis: Long,
    val elapsedMillis: Long,
    val outcome: Outcome,
) {
    fun encode(): String = JSONObject()
        .put("id", id).put("mode", mode)
        .put("start", startedAtMillis).put("end", endedAtMillis)
        .put("duration", durationMillis).put("elapsed", elapsedMillis)
        .put("outcome", outcome.name).toString()

    companion object {
        fun decode(value: String): SessionHistoryEntry? = try {
            val json = JSONObject(value)
            val outcome = Outcome.entries.find { it.name == json.optString("outcome") }
            outcome?.let {
                SessionHistoryEntry(json.getString("id"), json.getString("mode"),
                    json.getLong("start"), json.getLong("end"), json.getLong("duration"),
                    json.getLong("elapsed"), it)
            }
        } catch (_: JSONException) {
            null
        }
    }
}

internal fun recentHistory(entries: List<SessionHistoryEntry>, now: Long) =
    entries.filter { it.endedAtMillis > now - historyRetentionMillis }
        .distinctBy { it.id }
        .sortedByDescending { it.endedAtMillis }
