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
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class KitchenRepositoryTest {

    private lateinit var database: AppDatabase

    private lateinit var repository:
        KitchenRepository

    @Before
    fun createDatabase() {

        val context =
            ApplicationProvider
                .getApplicationContext<Context>()

        database =
            Room
                .inMemoryDatabaseBuilder<AppDatabase>(
                    context
                )
                .build()

        repository =
            KitchenRepository(
                kitchenDao =
                    database.kitchenDao(),

                shoppingDao =
                    database.shoppingDao()
            )
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun addItem_thenObserveInventory_returnsSameItem() =
        runTest {

            val milk =
                KitchenItem(
                    name = "Milk",
                    quantity = 1.0,
                    unit =
                        QuantityUnit.LITER,
                    location =
                        StorageLocation.FRIDGE
                )

            repository.addItem(
                milk
            )

            val inventory =
                repository
                    .observeInventory()
                    .first()

            assertEquals(
                1,
                inventory.size
            )

            val savedMilk =
                inventory.first()

            assertEquals(
                "Milk",
                savedMilk.name
            )

            assertEquals(
                1.0,
                savedMilk.quantity,
                0.0
            )

            assertEquals(
                QuantityUnit.LITER,
                savedMilk.unit
            )

            assertEquals(
                StorageLocation.FRIDGE,
                savedMilk.location
            )

            assertNull(
                savedMilk.expiryDate
            )
        }

    @Test
    fun updateItem_changesStoredQuantity() =
        runTest {

            val id =
                repository.addItem(
                    KitchenItem(
                        name = "Milk",
                        quantity = 1.0,
                        unit =
                            QuantityUnit.LITER,
                        location =
                            StorageLocation.FRIDGE
                    )
                )

            val milk =
                repository.getItem(id)

            assertNotNull(
                milk
            )

            repository.updateItem(
                milk!!.copy(
                    quantity = 0.75
                )
            )

            val updatedMilk =
                repository.getItem(id)

            assertNotNull(
                updatedMilk
            )

            assertEquals(
                0.75,
                updatedMilk!!.quantity,
                0.0
            )
        }

    @Test
    fun updateItem_quantityZero_keepsItem() =
        runTest {

            val id =
                repository.addItem(
                    KitchenItem(
                        name = "Milk",
                        quantity = 1.0,
                        unit =
                            QuantityUnit.LITER,
                        location =
                            StorageLocation.FRIDGE
                    )
                )

            val milk =
                repository.getItem(id)

            assertNotNull(
                milk
            )

            repository.updateItem(
                milk!!.copy(
                    quantity = 0.0
                )
            )

            val updatedMilk =
                repository.getItem(id)

            assertNotNull(
                updatedMilk
            )

            assertEquals(
                0.0,
                updatedMilk!!.quantity,
                0.0
            )
        }

    @Test
    fun deleteItem_removesItemFromInventory() =
        runTest {

            val id =
                repository.addItem(
                    KitchenItem(
                        name = "Test Item",
                        quantity = 1.0,
                        unit =
                            QuantityUnit.PIECE,
                        location =
                            StorageLocation.PANTRY
                    )
                )

            val item =
                repository.getItem(id)

            assertNotNull(
                item
            )

            repository.deleteItem(
                item!!
            )

            val deletedItem =
                repository.getItem(id)

            assertNull(
                deletedItem
            )
        }

    @Test
    fun addOutOfStockKitchenItemToShoppingList_createsLinkedShoppingItem() =
        runTest {

            val kitchenItemId =
                repository.addItem(
                    KitchenItem(
                        name = "Milk",
                        quantity = 1.0,
                        unit =
                            QuantityUnit.LITER,
                        location =
                            StorageLocation.FRIDGE
                    )
                )

            val milk =
                repository.getItem(
                    kitchenItemId
                )

            assertNotNull(
                milk
            )

            repository.updateItem(
                milk!!.copy(
                    quantity = 0.0
                )
            )

            repository
                .addKitchenItemToShoppingList(
                    kitchenItemId
                )

            val shoppingItems =
                repository
                    .observeShoppingList()
                    .first()

            assertEquals(
                1,
                shoppingItems.size
            )

            val shoppingMilk =
                shoppingItems.first()

            assertEquals(
                "Milk",
                shoppingMilk.name
            )

            assertEquals(
                kitchenItemId,
                shoppingMilk.kitchenItemId
            )

            assertEquals(
                QuantityUnit.LITER,
                shoppingMilk.unit
            )
        }
}