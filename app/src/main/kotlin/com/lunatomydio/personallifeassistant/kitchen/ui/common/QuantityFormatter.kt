package com.lunatomydio.personallifeassistant.kitchen.ui.common

import com.lunatomydio.personallifeassistant.kitchen.domain.QuantityUnit
import java.math.BigDecimal
import java.math.RoundingMode

fun formatQuantity(
    quantity: Double
): String {
    return BigDecimal
        .valueOf(quantity)
        .setScale(2, RoundingMode.HALF_UP)
        .stripTrailingZeros()
        .toPlainString()
}

fun formatQuantityWithUnit(
    quantity: Double,
    unit: QuantityUnit
): String {
    val quantityText =
        formatQuantity(quantity)

    val unitText =
        when {
            unit == QuantityUnit.PIECE &&
                quantity != 1.0 -> "pieces"

            unit == QuantityUnit.BOTTLE &&
                quantity != 1.0 -> "bottles"

            unit == QuantityUnit.PACK &&
                quantity != 1.0 -> "packs"

            else -> unit.shortLabel
        }

    return "$quantityText $unitText"
}

fun formatAdjustmentStep(
    unit: QuantityUnit
): String {
    return formatQuantity(
        unit.adjustmentStep
    )
}