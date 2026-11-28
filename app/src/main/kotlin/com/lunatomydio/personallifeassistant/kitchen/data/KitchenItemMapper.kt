package com.lunatomydio.personallifeassistant.kitchen.data

import com.lunatomydio.personallifeassistant.kitchen.domain.KitchenItem
import com.lunatomydio.personallifeassistant.kitchen.domain.QuantityUnit
import com.lunatomydio.personallifeassistant.kitchen.domain.StorageLocation
import java.time.LocalDate

fun KitchenItem.toEntity(): KitchenItemEntity =
    KitchenItemEntity(
        id = id,
        name = name,
        quantity = quantity,
        unit = unit.name,
        location = location.name,
        expiryDate = expiryDate?.toString()
    )

fun KitchenItemEntity.toDomain(): KitchenItem =
    KitchenItem(
        id = id,
        name = name,
        quantity = quantity,
        unit = QuantityUnit.valueOf(unit),
        location = StorageLocation.valueOf(location),
        expiryDate = expiryDate?.let(LocalDate::parse)
    )