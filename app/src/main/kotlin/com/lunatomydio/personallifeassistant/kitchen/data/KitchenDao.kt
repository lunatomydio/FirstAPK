package com.lunatomydio.personallifeassistant.kitchen.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface KitchenDao {

    @Query(
        "SELECT * FROM kitchen_items ORDER BY name ASC"
    )
    fun observeAll():
        Flow<List<KitchenItemEntity>>

    @Query(
        "SELECT * FROM kitchen_items " +
            "WHERE id = :id LIMIT 1"
    )
    fun observeById(
        id: Long
    ): Flow<KitchenItemEntity?>

    @Query(
        "SELECT * FROM kitchen_items " +
            "WHERE id = :id LIMIT 1"
    )
    suspend fun getById(
        id: Long
    ): KitchenItemEntity?

    @Insert(
        onConflict = OnConflictStrategy.ABORT
    )
    suspend fun insert(
        item: KitchenItemEntity
    ): Long

    @Update
    suspend fun update(
        item: KitchenItemEntity
    )

    @Delete
    suspend fun delete(
        item: KitchenItemEntity
    )
}