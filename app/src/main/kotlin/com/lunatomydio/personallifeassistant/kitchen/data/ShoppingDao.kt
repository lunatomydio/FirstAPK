package com.lunatomydio.personallifeassistant.kitchen.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ShoppingDao {

    @Query(
        """
        SELECT *
        FROM shopping_items
        ORDER BY isPurchased ASC, name ASC
        """
    )
    fun observeAll():
        Flow<List<ShoppingItemEntity>>

    @Query(
        """
        SELECT *
        FROM shopping_items
        WHERE kitchenItemId = :kitchenItemId
        LIMIT 1
        """
    )
    suspend fun getByKitchenItemId(
        kitchenItemId: Long
    ): ShoppingItemEntity?

    @Insert(
        onConflict = OnConflictStrategy.ABORT
    )
    suspend fun insert(
        item: ShoppingItemEntity
    ): Long

    @Update
    suspend fun update(
        item: ShoppingItemEntity
    )

    @Delete
    suspend fun delete(
        item: ShoppingItemEntity
    )

    @Query(
        """
        DELETE FROM shopping_items
        WHERE isPurchased = 1
        """
    )
    suspend fun deletePurchased()
}