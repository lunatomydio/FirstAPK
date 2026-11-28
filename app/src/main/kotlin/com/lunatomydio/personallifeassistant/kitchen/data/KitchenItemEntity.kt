package com.lunatomydio.personallifeassistant.kitchen.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "kitchen_items")
data class KitchenItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,

    val quantity: Double,

    val unit: String,

    val location: String,

    val expiryDate: String?
)