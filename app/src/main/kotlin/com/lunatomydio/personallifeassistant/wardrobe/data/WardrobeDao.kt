package com.lunatomydio.personallifeassistant.wardrobe.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface WardrobeDao {

    @Query(
        """
        SELECT *
        FROM wardrobe_items
        ORDER BY name ASC
        """
    )
    fun observeAll():
        Flow<List<WardrobeItemEntity>>

    @Query(
        """
        SELECT *
        FROM wardrobe_items
        WHERE id = :id
        LIMIT 1
        """
    )
    fun observeById(
        id: Long
    ): Flow<WardrobeItemEntity?>

    @Query(
        """
        SELECT *
        FROM wardrobe_items
        WHERE id = :id
        LIMIT 1
        """
    )
    suspend fun getById(
        id: Long
    ): WardrobeItemEntity?

    @Insert(
        onConflict = OnConflictStrategy.ABORT
    )
    suspend fun insert(
        item: WardrobeItemEntity
    ): Long

    @Update
    suspend fun update(
        item: WardrobeItemEntity
    )

    @Delete
    suspend fun delete(
        item: WardrobeItemEntity
    )
}