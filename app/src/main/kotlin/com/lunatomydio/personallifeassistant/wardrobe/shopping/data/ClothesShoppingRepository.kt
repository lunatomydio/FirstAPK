package com.lunatomydio.personallifeassistant.wardrobe.shopping.data

import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeRepository
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeItem
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeStatus
import com.lunatomydio.personallifeassistant.wardrobe.shopping.domain.ClothesShoppingItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ClothesShoppingRepository(
    private val clothesShoppingDao: ClothesShoppingDao,
    private val wardrobeRepository: WardrobeRepository
) {

    fun observeItems():
        Flow<List<ClothesShoppingItem>> =
        clothesShoppingDao
            .observeAll()
            .map { entities ->
                entities.map { entity ->
                    entity.toDomain()
                }
            }

    fun observeItem(
        id: Long
    ): Flow<ClothesShoppingItem?> =
        clothesShoppingDao
            .observeById(id)
            .map { entity ->
                entity?.toDomain()
            }

    suspend fun getItem(
        id: Long
    ): ClothesShoppingItem? =
        clothesShoppingDao
            .getById(id)
            ?.toDomain()

    suspend fun addItem(
        item: ClothesShoppingItem
    ): Long {
        require(item.name.isNotBlank()) {
            "Clothes shopping item name is required"
        }

        return clothesShoppingDao.insert(
            item.copy(
                name = item.name.trim(),
                color = item.color.trim()
            ).toEntity()
        )
    }

    suspend fun updateItem(
        item: ClothesShoppingItem
    ) {
        require(item.name.isNotBlank()) {
            "Clothes shopping item name is required"
        }

        clothesShoppingDao.update(
            item.copy(
                name = item.name.trim(),
                color = item.color.trim()
            ).toEntity()
        )
    }

    suspend fun togglePurchased(
        item: ClothesShoppingItem
    ) {
        clothesShoppingDao.update(
            item.copy(
                isPurchased =
                    !item.isPurchased
            ).toEntity()
        )
    }

    suspend fun addPurchasedItemToWardrobe(
        item: ClothesShoppingItem
    ): Long {
        require(item.isPurchased) {
            "Only purchased clothes can be added to the wardrobe"
        }

        require(item.name.isNotBlank()) {
            "Clothes shopping item name is required"
        }

        val wardrobeItemId =
            wardrobeRepository.addItem(
                WardrobeItem(
                    name = item.name.trim(),
                    category = item.category,
                    color = item.color.trim(),
                    status =
                        WardrobeStatus.AVAILABLE,
                    notes = ""
                )
            )

        clothesShoppingDao.delete(
            item.toEntity()
        )

        return wardrobeItemId
    }

    suspend fun deleteItem(
        item: ClothesShoppingItem
    ) {
        clothesShoppingDao.delete(
            item.toEntity()
        )
    }

    suspend fun clearPurchased() {
        clothesShoppingDao
            .deletePurchased()
    }
}