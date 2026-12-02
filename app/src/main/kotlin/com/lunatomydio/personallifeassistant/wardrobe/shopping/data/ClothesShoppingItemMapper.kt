package com.lunatomydio.personallifeassistant.wardrobe.shopping.data

import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeCategory
import com.lunatomydio.personallifeassistant.wardrobe.shopping.domain.ClothesShoppingItem

fun ClothesShoppingItem.toEntity():
    ClothesShoppingItemEntity {

    return ClothesShoppingItemEntity(
        id = id,
        name = name,
        category = category.name,
        color = color,
        isPurchased = isPurchased
    )
}

fun ClothesShoppingItemEntity.toDomain():
    ClothesShoppingItem {

    return ClothesShoppingItem(
        id = id,
        name = name,
        category =
            WardrobeCategory.valueOf(
                category
            ),
        color = color,
        isPurchased = isPurchased
    )
}