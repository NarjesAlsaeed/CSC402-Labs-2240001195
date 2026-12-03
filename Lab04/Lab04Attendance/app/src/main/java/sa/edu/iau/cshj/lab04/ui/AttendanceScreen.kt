package sa.edu.iau.cshj.lab04.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.lab04.ui.theme.Lab04AttendanceTheme

// Task 2 - the state of the screen
data class AttendanceUiState(
    val sessionTitle: String = "",
    val checkedInCount: Int = 0,
    val isCheckedIn: Boolean = false
)

// Task 3 - a stateless screen: state in, event out
@Composable
fun AttendanceScreen(
    uiState: AttendanceUiState,
    onCheckIn: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().safeDrawingPadding().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.sessionTitle)
        // TODO 1: show the count
        Text("Checked in: ${uiState.checkedInCount}")
        // TODO 2: a Button that reports the tap, and that switches off
        // once this student has checked in
        Button(
            onClick = onCheckIn,
            enabled = !uiState.isCheckedIn
        ) {
            Text("Check in")
        }
    }
}

// Task 4 - the Route owns the state
@Composable
fun AttendanceRoute() {
    var uiState by remember { // Week 6 topic
        mutableStateOf(AttendanceUiState("CSC 402 - Week 4", 12))
    }
    AttendanceScreen(
        uiState = uiState, // state flows DOWN
        onCheckIn = { // events flow UP
            uiState = uiState.copy(
                checkedInCount = uiState.checkedInCount + 1,
                isCheckedIn = true
            )
        }
    )
}

@Preview(showBackground = true, name = "Not checked in yet")
@Composable
private fun AttendanceScreenPreview() {
    Lab04AttendanceTheme {
        AttendanceScreen(
            uiState = AttendanceUiState("CSC 402 - Week 4", 12, false),
            onCheckIn = {}
        )
    }
}

@Preview(showBackground = true, name = "Already checked in")
@Composable
private fun AttendanceScreenCheckedInPreview() {
    Lab04AttendanceTheme {
        AttendanceScreen(
            uiState = AttendanceUiState("CSC 402 - Week 4", 12, true),
            onCheckIn = {}
        )
    }
}
