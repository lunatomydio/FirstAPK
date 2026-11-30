package com.lunatomydio.personallifeassistant

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object KitchenInventory : NavKey

@Serializable
data object AddKitchenItem : NavKey

@Serializable
data class KitchenItemDetails(
    val itemId: Long
) : NavKey

@Serializable
data class EditKitchenItem(
    val itemId: Long
) : NavKey

@Serializable
data object ShoppingList : NavKey

@Serializable
data object AddShoppingItem : NavKey

@Serializable
data object WardrobeInventory : NavKey

