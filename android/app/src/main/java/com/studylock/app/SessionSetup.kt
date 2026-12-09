package com.studylock.app

import android.app.TimePickerDialog
import android.text.format.DateFormat
import android.widget.Toast
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.util.Calendar
import kotlinx.coroutines.delay

private const val MINUTE = 60_000L
private val durations = listOf(15, 30, 45, 60, 90, 120)

@Composable
internal fun SessionSetup(visible: Boolean, start: (String, Long) -> Unit, settings: () -> Unit) {
    var mode by rememberSaveable { mutableStateOf("Homework") }
    var minutes by rememberSaveable { mutableStateOf("60") }
    var custom by rememberSaveable { mutableStateOf(false) }
    var target by rememberSaveable { mutableStateOf<Long?>(null) }
    var pickTime by rememberSaveable { mutableStateOf(false) }
    var focusGuide by rememberSaveable { mutableStateOf(false) }
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(visible, target) {
        while (visible) {
            now = System.currentTimeMillis()
            delay(if (target == null) MINUTE - now % MINUTE else 1000)
        }
    }
    fun durationAt(time: Long): Long? {
        val duration = target?.minus(time) ?: minutes.toIntOrNull()?.takeIf { it in 15..720 }?.times(MINUTE)
        return duration?.takeIf { it in sessionDurationRange }
    }
    val duration = durationAt(now)
    val plannedEnd = duration?.let { now + it }
    Text("Start a focus session", style = MaterialTheme.typography.headlineMedium)
    Panel {
        Text("$mode mode", style = MaterialTheme.typography.titleMedium)
        val display = if (duration == null) "Choose a duration" else "${(duration + MINUTE - 1) / MINUTE} min"
        Text(display, style = if (duration == null) MaterialTheme.typography.titleLarge else MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.SemiBold)
        val planned = if (plannedEnd == null && target != null) "Choose an end time 15 minutes to 12 hours from now"
            else if (plannedEnd == null) "Choose 15 minutes to 12 hours"
            else "Planned end · ${endTime(plannedEnd)}${if (differentDay(now, plannedEnd)) " tomorrow" else ""}"
        Text(planned, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }

    Text("Focus mode", style = MaterialTheme.typography.titleMedium)
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("Homework", "Study", "Custom").forEach { name ->
            FilterChip(selected = mode == name, onClick = { mode = name },
                label = { Text(name) })
        }
    }
    Text("Duration", style = MaterialTheme.typography.titleMedium)
    Column {
        durations.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { preset ->
                    FilterChip(selected = !custom && target == null && minutes == preset.toString(),
                        onClick = { custom = false; target = null; minutes = preset.toString() },
                        label = { Text("$preset min") }, modifier = Modifier.weight(1f))
                }
            }
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = custom, onClick = { custom = true; target = null }, label = { Text("Custom duration") })
            FilterChip(selected = target != null, onClick = { pickTime = true }, label = { Text("End time") })
        }
    }
    if (custom) OutlinedTextField(value = minutes, onValueChange = { minutes = it },
        label = { Text("Duration in minutes") }, singleLine = true, isError = duration == null,
        supportingText = { Text("15 to 720 minutes") }, modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
    Text("StudyLock runs a timer. To pause distracting apps separately, use Android’s Focus mode.",
        color = MaterialTheme.colorScheme.onSurfaceVariant)
    PrimaryButton("Start ${mode.lowercase()} session", enabled = duration != null) {
        now = System.currentTimeMillis()
        durationAt(now)?.let { start(mode, it) }
    }
    TextButton(onClick = { focusGuide = true }) { Text("Set up Android Focus mode") }

    if (pickTime) {
        val context = LocalContext.current
        val dialogTheme = if (isSystemInDarkTheme()) android.R.style.Theme_Material_Dialog_Alert
            else android.R.style.Theme_Material_Light_Dialog_Alert
        DisposableEffect(context, dialogTheme) {
            val initial = Calendar.getInstance().apply { timeInMillis = target ?: (now + (duration ?: 60 * MINUTE)) }
            val dialog = TimePickerDialog(context, dialogTheme, { _, hour, minute ->
                val chosen = Calendar.getInstance()
                val currentMinute = chosen[Calendar.HOUR_OF_DAY] * 60 + chosen[Calendar.MINUTE]
                chosen.apply {
                    if (hour * 60 + minute <= currentMinute) add(Calendar.DAY_OF_YEAR, 1)
                    set(Calendar.HOUR_OF_DAY, hour)
                    set(Calendar.MINUTE, minute)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }
                // A skipped local time during a DST change is not a selectable deadline.
                if (chosen[Calendar.HOUR_OF_DAY] == hour && chosen[Calendar.MINUTE] == minute) {
                    custom = false
                    target = chosen.timeInMillis
                } else {
                    Toast.makeText(context, "The clock skips that time on this date.", Toast.LENGTH_LONG).show()
                }
            }, initial[Calendar.HOUR_OF_DAY], initial[Calendar.MINUTE], DateFormat.is24HourFormat(context))
            dialog.setOnDismissListener { pickTime = false }
            dialog.show()
            onDispose { dialog.setOnDismissListener(null); dialog.dismiss() }
        }
    }
    if (focusGuide) AlertDialog(onDismissRequest = { focusGuide = false }, title = { Text("Pause distracting apps") },
        text = { Text("In Android Settings, look for Digital Wellbeing, then Focus mode. If available, choose which apps to pause and turn Focus mode on. Turn it off there when you’re ready. Your StudyLock timer runs independently.") },
        confirmButton = { TextButton(onClick = { focusGuide = false; settings() }) { Text("Open Settings") } },
        dismissButton = { TextButton(onClick = { focusGuide = false }) { Text("Close") } })
}

private fun differentDay(start: Long, end: Long): Boolean {
    val day = Calendar.getInstance()
    day.timeInMillis = start
    val startDay = day[Calendar.DAY_OF_YEAR]
    day.timeInMillis = end
    return startDay != day[Calendar.DAY_OF_YEAR]
}
