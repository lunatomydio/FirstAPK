package com.lunatomydio.personallifeassistant.kitchen.domain

data class ShoppingItem(
    val id: Long = 0,
    val name: String,
    val quantity: Double,
    val unit: QuantityUnit,
    val isPurchased: Boolean = false,
    val kitchenItemId: Long? = null
)