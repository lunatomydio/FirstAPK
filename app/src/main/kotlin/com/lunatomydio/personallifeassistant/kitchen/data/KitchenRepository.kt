package com.lunatomydio.personallifeassistant.kitchen.data

import com.lunatomydio.personallifeassistant.kitchen.domain.KitchenItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class KitchenRepository(
    private val kitchenDao: KitchenDao
) {

    fun observeItem(id: Long): Flow<KitchenItem?> =
    kitchenDao.observeById(id)
        .map { entity ->
            entity?.toDomain()
        }
        
    fun observeInventory(): Flow<List<KitchenItem>> =
        kitchenDao.observeAll()
            .map { entities ->
                entities.map { it.toDomain() }
            }

    suspend fun getItem(id: Long): KitchenItem? =
        kitchenDao.getById(id)?.toDomain()

    suspend fun addItem(item: KitchenItem): Long =
        kitchenDao.insert(item.toEntity())
    suspend fun updateItem(item: KitchenItem) {
        require(item.quantity >= 0) {
            "Quantity cannot be negative"
        }

        kitchenDao.update(item.toEntity())
    }

    suspend fun deleteItem(item: KitchenItem) {
        kitchenDao.delete(item.toEntity())
    }
}