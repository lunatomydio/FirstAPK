package com.lunatomydio.personallifeassistant.core.database

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenDao
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenItemEntity

@Database(
    entities = [KitchenItemEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun kitchenDao(): KitchenDao
}