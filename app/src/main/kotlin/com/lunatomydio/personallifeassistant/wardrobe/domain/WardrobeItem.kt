package com.lunatomydio.personallifeassistant.wardrobe.domain

data class WardrobeItem(
    val id: Long = 0,
    val name: String,
    val category: WardrobeCategory,
    val color: String = "",
    val status: WardrobeStatus =
        WardrobeStatus.AVAILABLE,
    val notes: String = ""
)