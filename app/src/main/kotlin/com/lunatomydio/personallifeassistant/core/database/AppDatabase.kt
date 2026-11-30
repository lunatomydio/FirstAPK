package com.lunatomydio.personallifeassistant.core.database

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenDao
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenItemEntity
import com.lunatomydio.personallifeassistant.kitchen.data.ShoppingDao
import com.lunatomydio.personallifeassistant.kitchen.data.ShoppingItemEntity
import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeDao
import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeItemEntity

@Database(
    entities = [
        KitchenItemEntity::class,
        ShoppingItemEntity::class,
        WardrobeItemEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun kitchenDao(): KitchenDao

    abstract fun shoppingDao(): ShoppingDao

    abstract fun wardrobeDao(): WardrobeDao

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
                                MIGRATION_1_2,
                                MIGRATION_2_3
                            )
                            .build()
                            .also {
                                INSTANCE = it
                            }
                }
        }
    }
}