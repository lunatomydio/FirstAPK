package com.lunatomydio.personallifeassistant.cleaning.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CleaningDao {

    @Query(
        """
        SELECT *
        FROM cleaning_tasks
        ORDER BY area ASC, name ASC
        """
    )
    fun observeAll():
        Flow<List<CleaningTaskEntity>>

    @Query(
        """
        SELECT *
        FROM cleaning_tasks
        WHERE id = :id
        LIMIT 1
        """
    )
    suspend fun getById(
        id: Long
    ): CleaningTaskEntity?

    @Query(
        """
        SELECT *
        FROM cleaning_tasks
        WHERE id = :id
        LIMIT 1
        """
    )
    fun observeById(
        id: Long
    ): Flow<CleaningTaskEntity?>

    @Query(
        """
        SELECT COUNT(*)
        FROM cleaning_tasks
        """
    )
    suspend fun countTasks(): Int

    @Insert(
        onConflict = OnConflictStrategy.ABORT
    )
    suspend fun insert(
        task: CleaningTaskEntity
    ): Long

    @Insert(
        onConflict = OnConflictStrategy.ABORT
    )
    suspend fun insertAll(
        tasks: List<CleaningTaskEntity>
    )

    @Update
    suspend fun update(
        task: CleaningTaskEntity
    )

    @Delete
    suspend fun delete(
        task: CleaningTaskEntity
    )
}