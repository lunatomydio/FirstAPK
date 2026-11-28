package com.lunatomydio.personallifeassistant.core.database

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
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

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "personal_life_assistant.db"
                ).build().also {
                    INSTANCE = it
                }
            }
        }
    }
}