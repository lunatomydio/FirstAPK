package com.lunatomydio.personallifeassistant.cleaning.data

import com.lunatomydio.personallifeassistant.cleaning.domain.CleaningTask
import java.time.LocalDate

fun CleaningTask.toEntity(): CleaningTaskEntity {
    return CleaningTaskEntity(
        id = id,
        name = name,
        area = area,
        lastCleanedDate =
            lastCleanedDate?.toString()
    )
}

fun CleaningTaskEntity.toDomain(): CleaningTask {
    return CleaningTask(
        id = id,
        name = name,
        area = area,
        lastCleanedDate =
            lastCleanedDate?.let {
                LocalDate.parse(it)
            }
    )
}