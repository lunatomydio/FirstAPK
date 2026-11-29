package com.lunatomydio.personallifeassistant.kitchen.data

import com.lunatomydio.personallifeassistant.kitchen.domain.KitchenItem
import com.lunatomydio.personallifeassistant.kitchen.domain.QuantityUnit
import com.lunatomydio.personallifeassistant.kitchen.domain.ShoppingItem
import com.lunatomydio.personallifeassistant.kitchen.domain.StorageLocation
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class KitchenRepository(
    private val kitchenDao: KitchenDao,
    private val shoppingDao: ShoppingDao
) {

    // =================================================
    // Kitchen inventory
    // =================================================

    fun observeInventory():
        Flow<List<KitchenItem>> =
        kitchenDao
            .observeAll()
            .map { entities ->
                entities.map { entity ->
                    entity.toDomain()
                }
            }

    fun observeItem(
        id: Long
    ): Flow<KitchenItem?> =
        kitchenDao
            .observeById(id)
            .map { entity ->
                entity?.toDomain()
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

        require(item.name.isNotBlank()) {
            "Item name is required"
        }

        require(item.quantity > 0) {
            "New items must have a quantity greater than 0"
        }

        return kitchenDao.insert(
            item.toEntity()
        )
    }

    suspend fun updateItem(
        item: KitchenItem
    ) {

        require(item.name.isNotBlank()) {
            "Item name is required"
        }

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


    // =================================================
    // Shopping list
    // =================================================

    fun observeShoppingList():
        Flow<List<ShoppingItem>> =
        shoppingDao
            .observeAll()
            .map { entities ->
                entities.map { entity ->
                    entity.toDomain()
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

        require(
            item.quantity > 0
        ) {
            "Shopping quantity must be greater than 0"
        }

        return shoppingDao.insert(
            item.toEntity()
        )
    }


    // =================================================
    // Kitchen -> Shopping
    // =================================================

    suspend fun addKitchenItemToShoppingList(
        kitchenItemId: Long
    ) {

        val kitchenItem =
            kitchenDao
                .getById(
                    kitchenItemId
                )
                ?.toDomain()
                ?: return

        /*
         * Prevent the same Kitchen item from being
         * added to Shopping more than once.
         */
        val existingShoppingItem =
            shoppingDao
                .getByKitchenItemId(
                    kitchenItemId
                )

        if (
            existingShoppingItem != null
        ) {
            return
        }

        val shoppingItem =
            ShoppingItem(
                name =
                    kitchenItem.name,

                quantity =
                    defaultRestockQuantity(
                        kitchenItem.unit
                    ),

                unit =
                    kitchenItem.unit,

                isPurchased =
                    false,

                kitchenItemId =
                    kitchenItem.id
            )

        shoppingDao.insert(
            shoppingItem.toEntity()
        )
    }


    // =================================================
    // Shopping purchase state
    // =================================================

    
    suspend fun updateShoppingItem(
        item: ShoppingItem
    ) {
        require(
            item.name.isNotBlank()
        ) {
            "Shopping item name is required"
        }

        require(
            item.quantity > 0
        ) {
            "Shopping quantity must be greater than 0"
        }

        shoppingDao.update(
            item.toEntity()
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


    // =================================================
    // Linked Shopping item -> existing Kitchen item
    // =================================================

    suspend fun restockKitchenFromShoppingItem(
        item: ShoppingItem
    ) {

        require(
            item.isPurchased
        ) {
            "Only purchased items can restock the kitchen"
        }

        val kitchenItemId =
            item.kitchenItemId
                ?: return

        val kitchenItem =
            kitchenDao
                .getById(
                    kitchenItemId
                )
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

        /*
         * The purchased quantity has now entered
         * Kitchen inventory, so remove the Shopping
         * entry.
         */
        shoppingDao.delete(
            item.toEntity()
        )
    }


    // =================================================
    // Manual Shopping item -> Kitchen
    // =================================================

    suspend fun addManualShoppingItemToKitchen(
        item: ShoppingItem,
        location: StorageLocation
    ): Long {

        require(
            item.isPurchased
        ) {
            "Only purchased items can be added to the kitchen"
        }

        require(
            item.kitchenItemId == null
        ) {
            "This shopping item is already linked to a kitchen item"
        }

        require(
            item.name.isNotBlank()
        ) {
            "Item name is required"
        }

        require(
            item.quantity > 0
        ) {
            "Quantity must be greater than 0"
        }

        /*
         * Look for a compatible Kitchen item first.
         *
         * We only merge when:
         *
         * - name matches, case-insensitive
         * - unit matches
         * - storage location matches
         *
         * Example:
         *
         * Coffee
         * 1 pack
         * Pantry
         *
         * +
         *
         * Coffee
         * 2 packs
         * Pantry
         *
         * =
         *
         * Coffee
         * 3 packs
         * Pantry
         */
        val existingEntity =
            kitchenDao.findMatchingItem(
                name =
                    item.name.trim(),

                unit =
                    item.unit.name,

                location =
                    location.name
            )

        val kitchenItemId =
            if (
                existingEntity != null
            ) {

                val existingItem =
                    existingEntity
                        .toDomain()

                val mergedQuantity =
                    existingItem.quantity +
                        item.quantity

                val mergedItem =
                    existingItem.copy(
                        quantity =
                            mergedQuantity
                    )

                kitchenDao.update(
                    mergedItem.toEntity()
                )

                existingItem.id

            } else {

                /*
                 * No compatible Kitchen item exists.
                 * Create a new one.
                 */
                kitchenDao.insert(
                    KitchenItem(
                        name =
                            item.name.trim(),

                        quantity =
                            item.quantity,

                        unit =
                            item.unit,

                        location =
                            location,

                        expiryDate =
                            null
                    ).toEntity()
                )
            }

        /*
         * Only delete the Shopping entry after the
         * Kitchen insert/update has completed.
         */
        shoppingDao.delete(
            item.toEntity()
        )

        return kitchenItemId
    }


    // =================================================
    // Shopping removal / cleanup
    // =================================================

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


    // =================================================
    // Helpers
    // =================================================

    private fun defaultRestockQuantity(
        unit: QuantityUnit
    ): Double {

        return when (unit) {

            QuantityUnit.PIECE ->
                1.0

            QuantityUnit.BOTTLE ->
                1.0

            QuantityUnit.PACK ->
                1.0

            QuantityUnit.GRAM ->
                500.0

            QuantityUnit.KILOGRAM ->
                1.0

            QuantityUnit.MILLILITER ->
                1000.0

            QuantityUnit.LITER ->
                1.0
        }
    }
}