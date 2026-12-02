package com.lunatomydio.personallifeassistant.wardrobe.shopping.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(
    tableName = "clothes_shopping_items"
)
data class ClothesShoppingItemEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,

    val category: String,

    val color: String,

    val isPurchased: Boolean = false
)