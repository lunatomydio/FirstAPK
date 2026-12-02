package com.lunatomydio.personallifeassistant.wardrobe.shopping.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ClothesShoppingDao {

    @Query(
        """
        SELECT *
        FROM clothes_shopping_items
        ORDER BY isPurchased ASC, name ASC
        """
    )
    fun observeAll():
        Flow<List<ClothesShoppingItemEntity>>

    @Query(
        """
        SELECT *
        FROM clothes_shopping_items
        WHERE id = :id
        LIMIT 1
        """
    )
    fun observeById(
        id: Long
    ): Flow<ClothesShoppingItemEntity?>

    @Query(
        """
        SELECT *
        FROM clothes_shopping_items
        WHERE id = :id
        LIMIT 1
        """
    )
    suspend fun getById(
        id: Long
    ): ClothesShoppingItemEntity?

    @Insert(
        onConflict = OnConflictStrategy.ABORT
    )
    suspend fun insert(
        item: ClothesShoppingItemEntity
    ): Long

    @Update
    suspend fun update(
        item: ClothesShoppingItemEntity
    )

    @Delete
    suspend fun delete(
        item: ClothesShoppingItemEntity
    )

    @Query(
        """
        DELETE FROM clothes_shopping_items
        WHERE isPurchased = 1
        """
    )
    suspend fun deletePurchased()
}