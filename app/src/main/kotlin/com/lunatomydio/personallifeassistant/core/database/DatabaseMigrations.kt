package com.lunatomydio.personallifeassistant.core.database

import androidx.room3.migration.Migration
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL

val MIGRATION_1_2 =
    object : Migration(
        startVersion = 1,
        endVersion = 2
    ) {

        override suspend fun migrate(
            connection: SQLiteConnection
        ) {
            connection.execSQL(
                """
                CREATE TABLE IF NOT EXISTS shopping_items (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    name TEXT NOT NULL,
                    quantity REAL NOT NULL,
                    unit TEXT NOT NULL,
                    isPurchased INTEGER NOT NULL,
                    kitchenItemId INTEGER
                )
                """.trimIndent()
            )
        }
    }

val MIGRATION_2_3 =
    object : Migration(
        startVersion = 2,
        endVersion = 3
    ) {

        override suspend fun migrate(
            connection: SQLiteConnection
        ) {
            connection.execSQL(
                """
                CREATE TABLE IF NOT EXISTS wardrobe_items (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    name TEXT NOT NULL,
                    category TEXT NOT NULL,
                    color TEXT NOT NULL,
                    status TEXT NOT NULL,
                    notes TEXT NOT NULL
                )
                """.trimIndent()
            )
        }
    }

val MIGRATION_3_4 =
    object : Migration(
        startVersion = 3,
        endVersion = 4
    ) {

        override suspend fun migrate(
            connection: SQLiteConnection
        ) {
            connection.execSQL(
                """
                CREATE TABLE IF NOT EXISTS cleaning_tasks (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    name TEXT NOT NULL,
                    area TEXT NOT NULL,
                    lastCleanedDate TEXT
                )
                """.trimIndent()
            )
        }
    }

val MIGRATION_4_5 =
    object : Migration(
        startVersion = 4,
        endVersion = 5
    ) {
        override suspend fun migrate(
            connection: SQLiteConnection
        ) {
            connection.execSQL(
                """
                CREATE TABLE IF NOT EXISTS clothes_shopping_items (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    name TEXT NOT NULL,
                    category TEXT NOT NULL,
                    color TEXT NOT NULL,
                    isPurchased INTEGER NOT NULL
                )
                """.trimIndent()
            )
        }
    }

    