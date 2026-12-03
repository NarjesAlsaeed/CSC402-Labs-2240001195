package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

// P1.3 - the state of the home screen (all val, all with defaults)
// P2.4 - added the list of task titles
data class PlannerUiState(
    val greeting: String = "",
    val totalTasks: Int = 0,
    val doneTasks: Int = 0,
    val tasks: List<String> = emptyList()
)

// P1.4 - stateless home screen: state in, events out, modifier last
@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkDoneClick: () -> Unit,
    onTaskClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().safeDrawingPadding().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.greeting, style = MaterialTheme.typography.headlineMedium)
        Text("${uiState.doneTasks} of ${uiState.totalTasks} done")
        Button(
            onClick = onMarkDoneClick,
            enabled = uiState.doneTasks < uiState.totalTasks
        ) {
            Text("Mark one task done")
        }
        Text("My tasks", style = MaterialTheme.typography.titleMedium)
        uiState.tasks.forEach { title ->
            OutlinedButton(onClick = { onTaskClick(title) }) { Text(title) }
        }
    }
}

// P1.6 - the Route owns the state and makes a new state with copy
@Composable
fun PlannerHomeRoute(onTaskClick: (String) -> Unit) {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                greeting = "Hello, Narjes",
                totalTasks = 3,
                tasks = listOf("Lab 5 report", "Read Chapter 4", "Revise Kotlin basics")
            )
        )
    }
    PlannerHomeScreen(
        uiState = uiState,
        onMarkDoneClick = {
            uiState = uiState.copy(doneTasks = uiState.doneTasks + 1)
        },
        onTaskClick = onTaskClick
    )
}

// P1.5 - two previews with two different states
@Preview(showBackground = true, name = "Nothing done yet")
@Composable
private fun PlannerHomeNothingDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                "Hello, Narjes", totalTasks = 3, doneTasks = 0,
                tasks = listOf("Lab 5 report", "Read Chapter 4", "Revise Kotlin basics")
            ),
            onMarkDoneClick = {},
            onTaskClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Everything done")
@Composable
private fun PlannerHomeAllDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                "Hello, Narjes", totalTasks = 3, doneTasks = 3,
                tasks = listOf("Lab 5 report", "Read Chapter 4", "Revise Kotlin basics")
            ),
            onMarkDoneClick = {},
            onTaskClick = {}
        )
    }
}
