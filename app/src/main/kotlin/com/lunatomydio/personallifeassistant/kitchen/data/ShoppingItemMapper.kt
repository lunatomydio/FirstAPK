package com.lunatomydio.personallifeassistant.kitchen.data

import com.lunatomydio.personallifeassistant.kitchen.domain.QuantityUnit
import com.lunatomydio.personallifeassistant.kitchen.domain.ShoppingItem

fun ShoppingItem.toEntity(): ShoppingItemEntity {
    return ShoppingItemEntity(
        id = id,
        name = name,
        quantity = quantity,
        unit = unit.name,
        isPurchased = isPurchased,
        kitchenItemId = kitchenItemId
    )
}

fun ShoppingItemEntity.toDomain(): ShoppingItem {
    return ShoppingItem(
        id = id,
        name = name,
        quantity = quantity,
        unit = QuantityUnit.valueOf(unit),
        isPurchased = isPurchased,
        kitchenItemId = kitchenItemId
    )
}