package com.lunatomydio.personallifeassistant.wardrobe.data

import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeCategory
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeItem
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeStatus

fun WardrobeItem.toEntity(): WardrobeItemEntity {
    return WardrobeItemEntity(
        id = id,
        name = name,
        category = category.name,
        color = color,
        status = status.name,
        notes = notes
    )
}

fun WardrobeItemEntity.toDomain(): WardrobeItem {
    return WardrobeItem(
        id = id,
        name = name,
        category =
            WardrobeCategory.valueOf(
                category
            ),
        color = color,
        status =
            WardrobeStatus.valueOf(
                status
            ),
        notes = notes
    )
}