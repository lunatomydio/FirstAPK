package com.lunatomydio.personallifeassistant.cleaning.domain

import java.time.LocalDate
import java.time.temporal.ChronoUnit

data class CleaningTask(
    val id: Long = 0,
    val name: String,
    val area: CleaningArea,
    val lastCleanedDate: LocalDate? = null
) {

    fun daysSinceLastCleaned(
        today: LocalDate = LocalDate.now()
    ): Long? {
        val lastCleaned =
            lastCleanedDate ?: return null

        return ChronoUnit.DAYS.between(
            lastCleaned,
            today
        ).coerceAtLeast(0)
    }
}