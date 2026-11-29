package com.lunatomydio.personallifeassistant.kitchen.domain

enum class QuantityUnit(
    val adjustmentStep: Double,
    val shortLabel: String
) {
    PIECE(
        adjustmentStep = 1.0,
        shortLabel = "piece"
    ),

    GRAM(
        adjustmentStep = 50.0,
        shortLabel = "g"
    ),

    KILOGRAM(
        adjustmentStep = 0.1,
        shortLabel = "kg"
    ),

    MILLILITER(
        adjustmentStep = 100.0,
        shortLabel = "ml"
    ),

    LITER(
        adjustmentStep = 0.1,
        shortLabel = "L"
    ),

    BOTTLE(
        adjustmentStep = 1.0,
        shortLabel = "bottle"
    ),

    PACK(
        adjustmentStep = 1.0,
        shortLabel = "pack"
    )
}