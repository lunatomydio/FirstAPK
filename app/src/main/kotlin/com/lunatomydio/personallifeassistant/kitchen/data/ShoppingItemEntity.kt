package com.lunatomydio.personallifeassistant.kitchen.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(
    tableName = "shopping_items"
)
data class ShoppingItemEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,

    val quantity: Double,

    val unit: String,

    val isPurchased: Boolean,

    val kitchenItemId: Long?
)