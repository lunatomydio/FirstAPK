package com.lunatomydio.personallifeassistant.cleaning.data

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
    fun observeTask(
        id: Long
    ): Flow<CleaningTask?> =
        cleaningDao
            .observeById(id)
            .map { entity ->
                entity?.toDomain()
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
    
    suspend fun updateTask(
        task: CleaningTask
    ) {
        require(task.name.isNotBlank()) {
            "Cleaning task name is required"
        }

        require(task.area.isNotBlank()) {
            "Cleaning area is required"
        }

        cleaningDao.update(
            task.copy(
                name = task.name.trim(),
                area = normalizeArea(
                    task.area
                )
            ).toEntity()
        )
    }

    suspend fun setLastCleanedDate(
        task: CleaningTask,
        date: LocalDate?
    ) {
        require(
            date == null ||
                !date.isAfter(
                    LocalDate.now()
                )
        ) {
            "Last cleaned date cannot be in the future"
        }

        cleaningDao.update(
            task.copy(
                lastCleanedDate = date
            ).toEntity()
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
                area = "Bedroom"
            ),

            CleaningTask(
                name = "Hanging area",
                area = "Bedroom"
            ),

            CleaningTask(
                name = "Dressing table / Coiffeuse",
                area = "Bedroom"
            ),

            CleaningTask(
                name = "Drawers",
                area = "Bedroom"
            ),

            CleaningTask(
                name = "Bed / bedding",
                area = "Bedroom"
            ),

            CleaningTask(
                name = "TV stand",
                area = "Bedroom"
            ),

            CleaningTask(
                name = "Kitchen surfaces",
                area = "Kitchen"
            ),

            CleaningTask(
                name = "Dishes",
                area = "Kitchen"
            ),

            CleaningTask(
                name = "Floor mopping",
                area = "Kitchen"
            )
        )
    }

    private fun normalizeArea(
        value: String
    ): String {
        val trimmed =
            value.trim()

        if (trimmed.isBlank()) {
            return ""
        }

        return trimmed
            .lowercase()
            .replaceFirstChar {
                it.uppercase()
            }
    }
}