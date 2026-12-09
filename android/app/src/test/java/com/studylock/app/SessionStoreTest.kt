package com.studylock.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SessionStoreTest {
    private val duration = 15 * 60_000L
    private val startedAt = 1_800_000_000_000L
    private val uptime = 60_000L
    private val saved = mapOf(
        "id" to "homework-1", "mode" to "Homework", "duration" to duration,
        "startedAt" to startedAt, "uptime" to uptime, "boot" to "10",
    )

    @Test fun clockChangesDoNotAddOrRemoveFocusTime() {
        for (clockShift in listOf(-3_600_000L, 3_600_000L)) {
            val now = startedAt + 30_000L + clockShift
            val view = readSession(saved, "10", uptime + 30_000L, now)!!
            assertNull(view.outcome)
            assertEquals(duration - 30_000L, view.remainingMillis)
            assertEquals(now + view.remainingMillis, view.plannedEndMillis)
        }
    }

    @Test fun reopeningAfterTheDeadlineCapsElapsedAtThePlannedDuration() {
        for (lateBy in listOf(0L, 100_000_000L)) {
            val view = readSession(saved, "10", uptime + duration + lateBy, startedAt + duration + lateBy)!!
            assertEquals(Outcome.COMPLETED, view.outcome)
            assertEquals(duration, view.elapsedMillis)
            assertEquals(0L, view.remainingMillis)
        }
    }

    @Test fun rebootCannotReviveAStoredTimerEvenWhenNewUptimeLooksPlausible() {
        val view = readSession(saved, "11", uptime + 100L, startedAt + duration * 2)!!
        assertEquals(Outcome.RECOVERED, view.outcome)
        assertEquals(0L, view.remainingMillis)
    }

    @Test fun earlyEndRemainsFinalAfterReboot() {
        val ended = saved + mapOf("outcome" to "ENDED_EARLY", "elapsed" to 50_000L)
        val view = readSession(ended, "11", 100, startedAt + duration * 2)!!
        assertEquals(Outcome.ENDED_EARLY, view.outcome)
        assertEquals(50_000L, view.elapsedMillis)
        assertEquals(0L, view.remainingMillis)
    }

    @Test fun partialOrMalformedStateDoesNotStartATimer() {
        for (invalid in listOf(
            saved - "boot", saved + ("duration" to 899_999L), saved + ("duration" to 43_200_001L),
            saved + ("duration" to "60"), saved + ("outcome" to "UNKNOWN"),
        )) {
            assertNull(readSession(invalid, "10", uptime, startedAt))
        }
    }

    @Test fun lateReconciliationRecordsWhenTheTimerExpired() {
        val now = startedAt + 3 * duration
        val completed = readSession(saved, "10", uptime + duration + 30_000L, now)!!
        assertEquals(now - 30_000L, completed.plannedEndMillis)
    }

    @Test fun historyRetainsOneEntryPerSessionWithRecentResultsFirst() {
        val newest = SessionHistoryEntry("two", "Study", startedAt, startedAt + duration,
            duration, duration, Outcome.COMPLETED)
        val previous = newest.copy(id = "one", endedAtMillis = startedAt, outcome = Outcome.RECOVERED)
        val duplicate = newest.copy(outcome = Outcome.ENDED_EARLY)
        val entries = recentHistory(listOf(newest, previous, duplicate), newest.endedAtMillis)
        assertEquals(listOf(newest, previous), entries)
    }

    @Test fun historyExpiresAtNinetyDays() {
        val expired = SessionHistoryEntry("old", "Study", startedAt, startedAt + duration,
            duration, duration, Outcome.COMPLETED)
        val recent = expired.copy(id = "recent", endedAtMillis = expired.endedAtMillis + 1)
        val entries = recentHistory(listOf(expired, recent), expired.endedAtMillis + historyRetentionMillis)
        assertEquals(listOf(recent), entries)
    }
}
