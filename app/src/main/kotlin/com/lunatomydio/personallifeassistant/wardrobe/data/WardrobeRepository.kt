package com.lunatomydio.personallifeassistant.wardrobe.data

import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeItem
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WardrobeRepository(
    private val wardrobeDao: WardrobeDao
) {

    fun observeWardrobe():
        Flow<List<WardrobeItem>> =
        wardrobeDao
            .observeAll()
            .map { entities ->
                entities.map { entity ->
                    entity.toDomain()
                }
            }

    fun observeItem(
        id: Long
    ): Flow<WardrobeItem?> =
        wardrobeDao
            .observeById(id)
            .map { entity ->
                entity?.toDomain()
            }

    suspend fun getItem(
        id: Long
    ): WardrobeItem? =
        wardrobeDao
            .getById(id)
            ?.toDomain()

    suspend fun addItem(
        item: WardrobeItem
    ): Long {
        require(
            item.name.isNotBlank()
        ) {
            "Wardrobe item name is required"
        }

        return wardrobeDao.insert(
            item.toEntity()
        )
    }

    suspend fun updateItem(
        item: WardrobeItem
    ) {
        require(
            item.name.isNotBlank()
        ) {
            "Wardrobe item name is required"
        }

        wardrobeDao.update(
            item.toEntity()
        )
    }

    suspend fun updateStatus(
        item: WardrobeItem,
        status: WardrobeStatus
    ) {
        wardrobeDao.update(
            item.copy(
                status = status
            ).toEntity()
        )
    }

    suspend fun deleteItem(
        item: WardrobeItem
    ) {
        wardrobeDao.delete(
            item.toEntity()
        )
    }
}