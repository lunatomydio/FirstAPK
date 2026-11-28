package com.lunatomydio.personallifeassistant.kitchen.data

import android.content.Context
import androidx.room3.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.lunatomydio.personallifeassistant.core.database.AppDatabase
import com.lunatomydio.personallifeassistant.kitchen.domain.KitchenItem
import com.lunatomydio.personallifeassistant.kitchen.domain.QuantityUnit
import com.lunatomydio.personallifeassistant.kitchen.domain.StorageLocation
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class KitchenRepositoryTest {

    private lateinit var database: AppDatabase
    private lateinit var repository: KitchenRepository

    @Before
    fun createDatabase() {
        val context =
            ApplicationProvider.getApplicationContext<Context>()

        database = Room.inMemoryDatabaseBuilder<AppDatabase>(
            context
        ).build()

        repository = KitchenRepository(
            database.kitchenDao()
        )
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun addItem_thenObserveInventory_returnsSameItem() = runTest {
        val milk = KitchenItem(
            name = "Milk",
            quantity = 1.0,
            unit = QuantityUnit.BOTTLE,
            location = StorageLocation.FRIDGE
        )

        repository.addItem(milk)

        val inventory = repository
            .observeInventory()
            .first()

        assertEquals(1, inventory.size)

        val savedMilk = inventory.first()

        assertEquals("Milk", savedMilk.name)
        assertEquals(1.0, savedMilk.quantity, 0.0)
        assertEquals(QuantityUnit.BOTTLE, savedMilk.unit)
        assertEquals(StorageLocation.FRIDGE, savedMilk.location)
        assertEquals(null, savedMilk.expiryDate)
    }
}