package com.lunatomydio.personallifeassistant.cleaning.data

import com.lunatomydio.personallifeassistant.cleaning.domain.CleaningArea
import com.lunatomydio.personallifeassistant.cleaning.domain.CleaningTask
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CleaningRepository(
    private val cleaningDao: CleaningDao
) {

    fun observeTasks():
        Flow<List<CleaningTask>> =
        cleaningDao
            .observeAll()
            .map { entities ->
                entities.map { entity ->
                    entity.toDomain()
                }
            }

    suspend fun addTask(
        task: CleaningTask
    ): Long {
        require(task.name.isNotBlank()) {
            "Cleaning task name is required"
        }

        return cleaningDao.insert(
            task.toEntity()
        )
    }

    suspend fun markCleanedToday(
        task: CleaningTask,
        today: LocalDate = LocalDate.now()
    ) {
        cleaningDao.update(
            task.copy(
                lastCleanedDate = today
            ).toEntity()
        )
    }

    suspend fun deleteTask(
        task: CleaningTask
    ) {
        cleaningDao.delete(
            task.toEntity()
        )
    }

    suspend fun seedDefaultTasksIfNeeded() {
        if (cleaningDao.countTasks() > 0) {
            return
        }

        cleaningDao.insertAll(
            defaultTasks()
                .map { task ->
                    task.toEntity()
                }
        )
    }

    private fun defaultTasks():
        List<CleaningTask> {

        return listOf(
            CleaningTask(
                name = "Wardrobe",
                area = CleaningArea.BEDROOM
            ),

            CleaningTask(
                name = "Hanging area",
                area = CleaningArea.BEDROOM
            ),

            CleaningTask(
                name = "Dressing table / Coiffeuse",
                area = CleaningArea.BEDROOM
            ),

            CleaningTask(
                name = "Drawers",
                area = CleaningArea.BEDROOM
            ),

            CleaningTask(
                name = "Bed / bedding",
                area = CleaningArea.BEDROOM
            ),

            CleaningTask(
                name = "TV stand",
                area = CleaningArea.BEDROOM
            ),

            CleaningTask(
                name = "Kitchen surfaces",
                area = CleaningArea.KITCHEN
            ),

            CleaningTask(
                name = "Dishes",
                area = CleaningArea.KITCHEN
            ),

            CleaningTask(
                name = "Floor mopping",
                area = CleaningArea.KITCHEN
            )
        )
    }
}