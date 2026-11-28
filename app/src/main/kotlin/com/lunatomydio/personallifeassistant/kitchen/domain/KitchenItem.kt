package com.lunatomydio.personallifeassistant.kitchen.domain

import java.time.LocalDate

data class KitchenItem(
    val id: Long = 0,
    val name: String,
    val quantity: Double,
    val unit: QuantityUnit,
    val location: StorageLocation,
    val expiryDate: LocalDate? = null
)