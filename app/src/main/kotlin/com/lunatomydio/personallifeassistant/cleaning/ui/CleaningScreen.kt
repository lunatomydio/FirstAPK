package com.lunatomydio.personallifeassistant.cleaning.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.FloatingActionButton

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.lunatomydio.personallifeassistant.cleaning.domain.CleaningTask
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CleaningScreen(
    uiState: CleaningUiState,
    onAddTask: () -> Unit,
    onTaskClick: (Long) -> Unit,
    onMarkCleanedToday: (CleaningTask) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Cleaning")
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddTask
            ) {
                Text("+")
            }
        }
    ) { padding ->

        when {
            uiState.isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    verticalArrangement =
                        Arrangement.Center,
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.tasks.isEmpty() -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(24.dp),
                    verticalArrangement =
                        Arrangement.Center,
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {
                    Text(
                        "No cleaning tasks yet"
                    )
                }
            }

            else -> {
                CleaningTaskList(
                    tasks = uiState.tasks,
                    onMarkCleanedToday =
                        onMarkCleanedToday,
                    onTaskClick = onTaskClick,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                )
            }
        }
    }
}

@Composable
private fun CleaningTaskList(
    tasks: List<CleaningTask>,
    onMarkCleanedToday: (CleaningTask) -> Unit,
    onTaskClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val groupedTasks =
        tasks
            .groupBy { task ->
                task.area
            }
            .toSortedMap(
                String.CASE_INSENSITIVE_ORDER
            )

    LazyColumn(
        modifier = modifier,
        contentPadding =
            PaddingValues(16.dp),
        verticalArrangement =
            Arrangement.spacedBy(12.dp)
    ) {
        groupedTasks.forEach {
                (area, areaTasks) ->

            item(
                key = "header_$area"
            ) {
                Text(
                    text = area,
                    style =
                        MaterialTheme.typography
                            .headlineSmall,
                    modifier =
                        Modifier.padding(
                            top = 8.dp,
                            bottom = 4.dp
                        )
                )
            }

            items(
                items = areaTasks,
                key = {
                    it.id
                }
            ) { task ->

                CleaningTaskCard(
                    task = task,

                    onClick = {
                        onTaskClick(
                            task.id
                        )
                    },

                    onMarkCleanedToday = {
                        onMarkCleanedToday(
                            task
                        )
                    }
                )
            }
        }
    }
}

@Composable
private fun CleaningTaskCard(
    onClick: () -> Unit,
    task: CleaningTask,
    onMarkCleanedToday: () -> Unit
) {
    val today =
        LocalDate.now()

    val daysSince =
        task.daysSinceLastCleaned(
            today = today
        )

    Card(
        onClick = onClick,
        modifier =
            Modifier.fillMaxWidth()
    ) {
        Column(
            modifier =
                Modifier.padding(16.dp),
            verticalArrangement =
                Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = task.name,
                style =
                    MaterialTheme.typography
                        .titleMedium
            )

            Text(
                text =
                    formatLastCleaned(
                        task = task,
                        today = today
                    ),
                style =
                    MaterialTheme.typography
                        .bodyMedium
            )

            Text(
                text =
                    formatElapsedTime(
                        daysSince
                    ),
                style =
                    MaterialTheme.typography
                        .labelLarge,
                color =
                    elapsedTimeColor(
                        daysSince
                    )
            )

            Row(
                modifier =
                    Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.End
            ) {
                Button(
                    onClick =
                        onMarkCleanedToday,
                    enabled =
                        daysSince != 0L
                ) {
                    Text(
                        if (daysSince == 0L) {
                            "Cleaned today"
                        } else {
                            "Mark cleaned today"
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun elapsedTimeColor(
    daysSince: Long?
) =
    when {
        daysSince == null ->
            MaterialTheme.colorScheme
                .onSurfaceVariant

        daysSince == 0L ->
            MaterialTheme.colorScheme
                .primary

        daysSince >= 7L ->
            MaterialTheme.colorScheme
                .error

        else ->
            MaterialTheme.colorScheme
                .onSurface
    }

private fun formatLastCleaned(
    task: CleaningTask,
    today: LocalDate
): String {
    val date =
        task.lastCleanedDate
            ?: return "Last cleaned: Never"

    return if (date == today) {
        "Last cleaned: Today"
    } else {
        "Last cleaned: $date"
    }
}

private fun formatElapsedTime(
    daysSince: Long?
): String {
    return when (daysSince) {
        null ->
            "Never cleaned"

        0L ->
            "Cleaned today"

        1L ->
            "1 day ago"

        else ->
            "$daysSince days ago"
    }
}


