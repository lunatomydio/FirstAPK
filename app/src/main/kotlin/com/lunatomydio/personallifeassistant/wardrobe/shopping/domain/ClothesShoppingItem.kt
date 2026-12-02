package com.lunatomydio.personallifeassistant.wardrobe.shopping.domain

import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeCategory

data class ClothesShoppingItem(
    val id: Long = 0,
    val name: String,
    val category: WardrobeCategory,
    val color: String = "",
    val isPurchased: Boolean = false
)