package com.studylock.app

import android.text.format.DateFormat
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.util.Date

@Composable
internal fun SessionHistory(store: SessionStore, close: () -> Unit) {
    var entries by remember(store) { mutableStateOf(store.history()) }
    var confirmClear by rememberSaveable { mutableStateOf(false) }
    val dateFormat = DateFormat.getMediumDateFormat(LocalContext.current)

    AlertDialog(onDismissRequest = close, title = { Text("Session history") },
        text = {
            if (entries.isEmpty()) Text("Your finished sessions will appear here for 90 days.")
            else LazyColumn(Modifier.fillMaxWidth().heightIn(max = 420.dp)) {
                items(entries, key = { it.id }) { entry ->
                    Column(Modifier.padding(vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("${entry.mode} · ${when (entry.outcome) {
                            Outcome.COMPLETED -> "Completed"
                            Outcome.ENDED_EARLY -> "Ended early"
                            Outcome.RECOVERED -> "Recovered"
                        }}", style = MaterialTheme.typography.titleMedium)
                        Text("${dateFormat.format(Date(entry.startedAtMillis))} · ${endTime(entry.startedAtMillis)}")
                        if (entry.outcome == Outcome.RECOVERED) Text("Elapsed time unavailable")
                        else Text("${spokenDuration(entry.elapsedMillis / 1000)} on the timer")
                    }
                    HorizontalDivider()
                }
            }
        },
        confirmButton = { TextButton(onClick = close) { Text("Done") } },
        dismissButton = {
            if (entries.isNotEmpty()) TextButton(onClick = { confirmClear = true }) { Text("Clear history") }
        })
    if (confirmClear) AlertDialog(onDismissRequest = { confirmClear = false },
        title = { Text("Clear session history?") }, text = { Text("This permanently removes the saved sessions on this device.") },
        confirmButton = { TextButton(onClick = {
            store.clearHistory()
            entries = store.history()
            confirmClear = false
        }) { Text("Clear history") } },
        dismissButton = { TextButton(onClick = { confirmClear = false }) { Text("Keep history") } })
}
