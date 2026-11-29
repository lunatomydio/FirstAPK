package com.lunatomydio.personallifeassistant.kitchen.data

import com.lunatomydio.personallifeassistant.kitchen.domain.KitchenItem
import com.lunatomydio.personallifeassistant.kitchen.domain.ShoppingItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class KitchenRepository(
    private val kitchenDao: KitchenDao,
    private val shoppingDao:
        ShoppingDao
) {

    fun observeInventory():
        Flow<List<KitchenItem>> =
        kitchenDao
            .observeAll()
            .map { entities ->
                entities.map {
                    it.toDomain()
                }
            }

    fun observeItem(
        id: Long
    ): Flow<KitchenItem?> =
        kitchenDao
            .observeById(id)
            .map {
                it?.toDomain()
            }

    suspend fun getItem(
        id: Long
    ): KitchenItem? =
        kitchenDao
            .getById(id)
            ?.toDomain()

    suspend fun addItem(
        item: KitchenItem
    ): Long {
        require(item.quantity > 0) {
            "New items must have a " +
                "quantity greater than 0"
        }

        return kitchenDao.insert(
            item.toEntity()
        )
    }

    suspend fun updateItem(
        item: KitchenItem
    ) {
        require(item.quantity >= 0) {
            "Quantity cannot be negative"
        }

        kitchenDao.update(
            item.toEntity()
        )
    }

    suspend fun deleteItem(
        item: KitchenItem
    ) {
        kitchenDao.delete(
            item.toEntity()
        )
    }

    fun observeShoppingList():
        Flow<List<ShoppingItem>> =
        shoppingDao
            .observeAll()
            .map { entities ->
                entities.map {
                    it.toDomain()
                }
            }

    suspend fun addShoppingItem(
        item: ShoppingItem
    ): Long {
        require(
            item.name.isNotBlank()
        ) {
            "Shopping item name is required"
        }

        require(item.quantity > 0) {
            "Shopping quantity must be " +
                "greater than 0"
        }

        return shoppingDao.insert(
            item.toEntity()
        )
    }

    suspend fun addKitchenItemToShoppingList(
        kitchenItemId: Long
    ) {
        val kitchenItem =
            kitchenDao
                .getById(kitchenItemId)
                ?.toDomain()
                ?: return

        val existing =
            shoppingDao
                .getByKitchenItemId(
                    kitchenItemId
                )

        if (existing != null) {
            return
        }

        shoppingDao.insert(
            ShoppingItem(
                name =
                    kitchenItem.name,

                quantity =
                    defaultRestockQuantity(
                        kitchenItem
                    ),

                unit =
                    kitchenItem.unit,

                kitchenItemId =
                    kitchenItem.id
            ).toEntity()
        )
    }

    suspend fun toggleShoppingItemPurchased(
        item: ShoppingItem
    ) {
        shoppingDao.update(
            item.copy(
                isPurchased =
                    !item.isPurchased
            ).toEntity()
        )
    }

    suspend fun restockKitchenFromShoppingItem(
        item: ShoppingItem
    ) {
        require(item.isPurchased) {
            "Only purchased items can " +
                "restock the kitchen"
        }

        val kitchenItemId =
            item.kitchenItemId
                ?: return

        val kitchenItem =
            kitchenDao
                .getById(kitchenItemId)
                ?.toDomain()
                ?: return

        val updatedQuantity =
            kitchenItem.quantity +
                item.quantity

        kitchenDao.update(
            kitchenItem.copy(
                quantity =
                    updatedQuantity
            ).toEntity()
        )

        shoppingDao.delete(
            item.toEntity()
        )
    }

    suspend fun deleteShoppingItem(
        item: ShoppingItem
    ) {
        shoppingDao.delete(
            item.toEntity()
        )
    }

    suspend fun clearPurchasedShoppingItems() {
        shoppingDao.deletePurchased()
    }

    private fun defaultRestockQuantity(
        kitchenItem: KitchenItem
    ): Double {
        return when (
            kitchenItem.unit
        ) {
            com.lunatomydio
                .personallifeassistant
                .kitchen.domain
                .QuantityUnit.PIECE -> 1.0

            com.lunatomydio
                .personallifeassistant
                .kitchen.domain
                .QuantityUnit.BOTTLE -> 1.0

            com.lunatomydio
                .personallifeassistant
                .kitchen.domain
                .QuantityUnit.PACK -> 1.0

            com.lunatomydio
                .personallifeassistant
                .kitchen.domain
                .QuantityUnit.GRAM -> 500.0

            com.lunatomydio
                .personallifeassistant
                .kitchen.domain
                .QuantityUnit.KILOGRAM -> 1.0

            com.lunatomydio
                .personallifeassistant
                .kitchen.domain
                .QuantityUnit.MILLILITER -> 1000.0

            com.lunatomydio
                .personallifeassistant
                .kitchen.domain
                .QuantityUnit.LITER -> 1.0
        }
    }
}