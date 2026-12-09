package com.studylock.app

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.text.format.DateFormat
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    private var inForeground by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val store = SessionStore(this)
        setContent {
            StudyTheme {
                var session by remember { mutableStateOf(store.current()) }
                var showHistory by rememberSaveable { mutableStateOf(false) }
                val current = session
                val active = current != null && current.outcome == null
                LaunchedEffect(inForeground, active) {
                    if (inForeground) {
                        session = store.current()
                        while (active && session?.outcome == null) {
                            delay(1000)
                            session = store.current()
                        }
                    }
                }
                Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxSize()) {
                    Box(Modifier.safeDrawingPadding().imePadding(), contentAlignment = Alignment.TopCenter) {
                        key(current == null, active) {
                            Column(
                                Modifier.widthIn(max = 520.dp).fillMaxWidth()
                                    .verticalScroll(rememberScrollState()).padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Wordmark {
                                    if (current == null) TextButton(onClick = { showHistory = true }) { Text("History") }
                                }
                                when {
                                    current == null -> SessionSetup(
                                        visible = inForeground,
                                        start = { mode, duration -> session = store.start(mode, duration) },
                                        settings = { open(Intent(Settings.ACTION_SETTINGS), "Open Settings on your device.") }
                                    )
                                    active -> ActiveSession(current,
                                        end = { session = store.end(current) },
                                        phone = { open(Intent(Intent.ACTION_DIAL), "Open your phone’s dialer or use the lock screen’s Emergency call option.") }
                                    )
                                    else -> SessionSummary(current) {
                                        store.dismiss(current)
                                        session = store.current()
                                    }
                                }
                            }
                        }
                    }
                }
                if (showHistory && current == null) SessionHistory(store) { showHistory = false }
            }
        }
    }

    override fun onStart() { super.onStart(); inForeground = true }
    override fun onStop() { inForeground = false; super.onStop() }

    private fun open(intent: Intent, fallback: String) {
        try {
            startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, fallback, Toast.LENGTH_LONG).show()
        } catch (_: SecurityException) {
            Toast.makeText(this, fallback, Toast.LENGTH_LONG).show()
        }
    }
}

private val Navy = Color(0xFF101820)
private val Slate = Color(0xFF202E3B)
private val Blue = Color(0xFF245DA1)
private val Sky = Color(0xFF78BBFF)
private val Emergency = Color(0xFF9F252C)

@Composable
private fun StudyTheme(content: @Composable () -> Unit) {
    val colors = if (isSystemInDarkTheme()) darkColorScheme(
        background = Navy, onBackground = Color.White, surface = Slate, onSurface = Color.White,
        primary = Sky, onPrimary = Navy, primaryContainer = Color(0xFF285782),
        onPrimaryContainer = Color.White, onSurfaceVariant = Color(0xFFB3C0CE),
        outlineVariant = Color(0xFF344658), surfaceContainerHigh = Slate
    ) else lightColorScheme(
        background = Color(0xFFF4F7FA), onBackground = Color(0xFF142334),
        surface = Color.White, onSurface = Color(0xFF142334), primary = Blue,
        onPrimary = Color.White, primaryContainer = Color(0xFFD8E9FC),
        onPrimaryContainer = Color(0xFF183C68), onSurfaceVariant = Color(0xFF47596B),
        outlineVariant = Color(0xFFD7E0EA), surfaceContainerHigh = Color.White
    )
    MaterialTheme(colorScheme = colors, content = content)
}

@Composable
private fun Wordmark(action: @Composable () -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Image(painterResource(R.drawable.ic_studylock_mark), contentDescription = null,
            modifier = Modifier.size(48.dp).background(Navy, RoundedCornerShape(12.dp)))
        Text("StudyLock", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.weight(1f))
        action()
    }
}

@Composable
internal fun Panel(content: @Composable ColumnScope.() -> Unit) {
    Surface(shape = RoundedCornerShape(18.dp), color = MaterialTheme.colorScheme.surface) {
        Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp), content = content)
    }
}

@Composable
internal fun PrimaryButton(label: String, enabled: Boolean = true, onClick: () -> Unit) {
    Button(onClick = onClick, enabled = enabled, modifier = Modifier.fillMaxWidth().heightIn(min = 54.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = if (isSystemInDarkTheme()) Color(0xFF2966AE) else Blue,
            contentColor = Color.White)) {
        Text(label, textAlign = TextAlign.Center)
    }
}

@Composable
internal fun endTime(timestamp: Long): String =
    DateFormat.getTimeFormat(LocalContext.current).format(Date(timestamp))

private fun stopwatch(seconds: Long): String = if (seconds >= 3600)
    String.format(Locale.getDefault(), "%d:%02d:%02d", seconds / 3600, seconds / 60 % 60, seconds % 60)
else String.format(Locale.getDefault(), "%d:%02d", seconds / 60, seconds % 60)

internal fun spokenDuration(seconds: Long): String {
    val minutes = seconds / 60
    val remainder = seconds % 60
    return "$minutes ${if (minutes == 1L) "minute" else "minutes"}, $remainder ${if (remainder == 1L) "second" else "seconds"}"
}

@Composable
private fun ActiveSession(session: SessionView, end: () -> Unit, phone: () -> Unit) {
    var showHelp by rememberSaveable { mutableStateOf(false) }
    var confirmEnd by rememberSaveable { mutableStateOf(false) }
    val seconds = (session.remainingMillis + 999) / 1000
    Text("${session.mode} session", style = MaterialTheme.typography.headlineMedium)
    Panel {
        val largeText = LocalDensity.current.fontScale > 1.35f
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            if (!largeText) {
                CircularProgressIndicator(progress = { session.remainingMillis.toFloat() / session.durationMillis },
                    modifier = Modifier.size(220.dp).clearAndSetSemantics {},
                    color = MaterialTheme.colorScheme.primary, strokeWidth = 8.dp,
                    trackColor = MaterialTheme.colorScheme.outlineVariant)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.clearAndSetSemantics { contentDescription = "${spokenDuration(seconds)} remaining" }) {
                Text(stopwatch(seconds), fontSize = if (seconds >= 3600) 40.sp else 50.sp,
                    fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.displaySmall.copy(fontFeatureSettings = "tnum"))
                Text("Time remaining", style = MaterialTheme.typography.labelLarge)
            }
        }
        Text("Planned end · ${endTime(session.plannedEndMillis)}")
    }
    Text("Only the timer is running in StudyLock. Manage paused apps in Android’s Focus mode.",
        color = MaterialTheme.colorScheme.onSurfaceVariant)
    Button(onClick = { showHelp = true }, modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
        shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(
            containerColor = Emergency, contentColor = Color.White)) { Text("Emergency help") }
    OutlinedButton(onClick = { confirmEnd = true }, modifier = Modifier.fillMaxWidth()) { Text("End session") }
    if (showHelp) AlertDialog(onDismissRequest = { showHelp = false }, title = { Text("Emergency help") },
        text = { Text("Use the Phone app or the Emergency call option on your lock screen. You can leave StudyLock at any time.") },
        confirmButton = { TextButton(onClick = { showHelp = false; phone() }) { Text("Open dialer") } },
        dismissButton = { TextButton(onClick = { showHelp = false }) { Text("Close") } })
    if (confirmEnd) AlertDialog(onDismissRequest = { confirmEnd = false }, title = { Text("End this session?") },
        text = { Text("Your timer will stop. If you paused apps in Android’s Focus mode, turn it off there when you’re ready.") },
        confirmButton = { TextButton(onClick = end) { Text("End session") } },
        dismissButton = { TextButton(onClick = { confirmEnd = false }) { Text("Keep focusing") } })
}

@Composable
private fun SessionSummary(session: SessionView, done: () -> Unit) {
    val title = when (session.outcome) {
        Outcome.COMPLETED -> "Focus session complete"
        Outcome.RECOVERED -> "Timer stopped during recovery"
        else -> "Session ended early"
    }
    Text(title, style = MaterialTheme.typography.headlineMedium)
    Panel {
        Text("${session.mode} session", style = MaterialTheme.typography.titleMedium)
        if (session.outcome == Outcome.RECOVERED) Text("Elapsed time is unavailable.")
        else {
            Text(stopwatch(session.elapsedMillis / 1000), style = MaterialTheme.typography.displayMedium,
                modifier = Modifier.clearAndSetSemantics { contentDescription = spokenDuration(session.elapsedMillis / 1000) })
            Text("Time on the timer")
        }
        Text("Planned duration · ${stopwatch(session.durationMillis / 1000)}",
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
    Text("If you paused apps in Android’s Focus mode, you can turn it off in Settings.",
        color = MaterialTheme.colorScheme.onSurfaceVariant)
    PrimaryButton("Done", onClick = done)
}
