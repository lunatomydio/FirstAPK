package com.lunatomydio.personallifeassistant.wardrobe.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(
    tableName = "wardrobe_items"
)
data class WardrobeItemEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,

    val category: String,

    val color: String,

    val status: String,

    val notes: String
)