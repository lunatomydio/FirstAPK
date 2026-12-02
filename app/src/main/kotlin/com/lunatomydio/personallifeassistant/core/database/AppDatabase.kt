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

import com.lunatomydio.personallifeassistant.cleaning.data.CleaningDao
import com.lunatomydio.personallifeassistant.cleaning.data.CleaningTaskEntity

import com.lunatomydio.personallifeassistant.wardrobe.shopping.data.ClothesShoppingDao
import com.lunatomydio.personallifeassistant.wardrobe.shopping.data.ClothesShoppingItemEntity

@Database(
    entities = [
        KitchenItemEntity::class,
        ShoppingItemEntity::class,
        WardrobeItemEntity::class,
        CleaningTaskEntity::class,
        ClothesShoppingItemEntity::class
    ],
    version = 5,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun kitchenDao(): KitchenDao

    abstract fun shoppingDao(): ShoppingDao

    abstract fun cleaningDao(): CleaningDao

    abstract fun clothesShoppingDao(): ClothesShoppingDao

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
                                MIGRATION_2_3,
                                MIGRATION_3_4,
                                MIGRATION_4_5
                            )
                            .build()
                            .also {
                                INSTANCE = it
                            }
                }
        }
    }
}