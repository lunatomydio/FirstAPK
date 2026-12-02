package com.lunatomydio.personallifeassistant.cleaning.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(
    tableName = "cleaning_tasks"
)
data class CleaningTaskEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,

    val area: String,

    val lastCleanedDate: String?
)
