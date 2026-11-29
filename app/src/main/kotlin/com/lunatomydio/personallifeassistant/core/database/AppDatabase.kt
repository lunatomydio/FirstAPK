package com.lunatomydio.personallifeassistant.core.database

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenDao
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenItemEntity
import com.lunatomydio.personallifeassistant.kitchen.data.ShoppingDao
import com.lunatomydio.personallifeassistant.kitchen.data.ShoppingItemEntity

@Database(
    entities = [
        KitchenItemEntity::class,
        ShoppingItemEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun kitchenDao(): KitchenDao

    abstract fun shoppingDao(): ShoppingDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(
            context: Context
        ): AppDatabase {

            return INSTANCE
                ?: synchronized(this) {

                    INSTANCE
                        ?: Room.databaseBuilder(
                            context.applicationContext,
                            AppDatabase::class.java,
                            "personal_life_assistant.db"
                        )
                            .addMigrations(
                                MIGRATION_1_2
                            )
                            .build()
                            .also {
                                INSTANCE = it
                            }
                }
        }
    }
}