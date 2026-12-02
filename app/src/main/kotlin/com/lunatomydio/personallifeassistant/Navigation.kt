package com.lunatomydio.personallifeassistant

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay

import com.lunatomydio.personallifeassistant.home.HomeScreen
import com.lunatomydio.personallifeassistant.home.HomeViewModel
import com.lunatomydio.personallifeassistant.home.HomeViewModelFactory

import com.lunatomydio.personallifeassistant.kitchen.ui.add.AddKitchenItemScreen
import com.lunatomydio.personallifeassistant.kitchen.ui.add.AddKitchenItemViewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.add.AddKitchenItemViewModelFactory

import com.lunatomydio.personallifeassistant.kitchen.ui.detail.KitchenItemDetailScreen
import com.lunatomydio.personallifeassistant.kitchen.ui.detail.KitchenItemDetailViewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.detail.KitchenItemDetailViewModelFactory

import com.lunatomydio.personallifeassistant.kitchen.ui.edit.EditKitchenItemScreen
import com.lunatomydio.personallifeassistant.kitchen.ui.edit.EditKitchenItemViewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.edit.EditKitchenItemViewModelFactory

import com.lunatomydio.personallifeassistant.kitchen.ui.inventory.InventoryScreen
import com.lunatomydio.personallifeassistant.kitchen.ui.inventory.InventoryViewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.inventory.InventoryViewModelFactory

import com.lunatomydio.personallifeassistant.kitchen.ui.shopping.ShoppingListScreen
import com.lunatomydio.personallifeassistant.kitchen.ui.shopping.ShoppingListViewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.shopping.ShoppingListViewModelFactory
import com.lunatomydio.personallifeassistant.kitchen.ui.shopping.add.AddShoppingItemScreen
import com.lunatomydio.personallifeassistant.kitchen.ui.shopping.add.AddShoppingItemViewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.shopping.add.AddShoppingItemViewModelFactory

import com.lunatomydio.personallifeassistant.wardrobe.ui.inventory.WardrobeInventoryScreen
import com.lunatomydio.personallifeassistant.wardrobe.ui.inventory.WardrobeInventoryViewModel
import com.lunatomydio.personallifeassistant.wardrobe.ui.inventory.WardrobeInventoryViewModelFactory

import com.lunatomydio.personallifeassistant.wardrobe.ui.add.AddWardrobeItemScreen
import com.lunatomydio.personallifeassistant.wardrobe.ui.add.AddWardrobeItemViewModel
import com.lunatomydio.personallifeassistant.wardrobe.ui.add.AddWardrobeItemViewModelFactory

import com.lunatomydio.personallifeassistant.wardrobe.ui.detail.WardrobeItemDetailScreen
import com.lunatomydio.personallifeassistant.wardrobe.ui.detail.WardrobeItemDetailViewModel
import com.lunatomydio.personallifeassistant.wardrobe.ui.detail.WardrobeItemDetailViewModelFactory

import com.lunatomydio.personallifeassistant.cleaning.ui.CleaningScreen
import com.lunatomydio.personallifeassistant.cleaning.ui.CleaningViewModel
import com.lunatomydio.personallifeassistant.cleaning.ui.CleaningViewModelFactory

import com.lunatomydio.personallifeassistant.cleaning.ui.add.AddCleaningTaskScreen
import com.lunatomydio.personallifeassistant.cleaning.ui.add.AddCleaningTaskViewModel
import com.lunatomydio.personallifeassistant.cleaning.ui.add.AddCleaningTaskViewModelFactory

import com.lunatomydio.personallifeassistant.cleaning.ui.detail.CleaningTaskDetailScreen
import com.lunatomydio.personallifeassistant.cleaning.ui.detail.CleaningTaskDetailViewModel
import com.lunatomydio.personallifeassistant.cleaning.ui.detail.CleaningTaskDetailViewModelFactory

import com.lunatomydio.personallifeassistant.wardrobe.shopping.ui.ClothesShoppingScreen
import com.lunatomydio.personallifeassistant.wardrobe.shopping.ui.ClothesShoppingViewModel
import com.lunatomydio.personallifeassistant.wardrobe.shopping.ui.ClothesShoppingViewModelFactory

import com.lunatomydio.personallifeassistant.wardrobe.shopping.ui.add.AddClothesShoppingItemScreen
import com.lunatomydio.personallifeassistant.wardrobe.shopping.ui.add.AddClothesShoppingItemViewModel
import com.lunatomydio.personallifeassistant.wardrobe.shopping.ui.add.AddClothesShoppingItemViewModelFactory

@Composable
fun MainNavigation(
    app: PersonalLifeAssistantApp
) {
    val backStack =
        rememberNavBackStack(
            Home
        )

    NavDisplay(
        backStack = backStack,

        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },

        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),

        entryProvider = entryProvider {

            entry<ClothesShopping> {

                val viewModel:
                    ClothesShoppingViewModel =
                    viewModel(
                        factory =
                            ClothesShoppingViewModelFactory(
                                app.clothesShoppingRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                ClothesShoppingScreen(
                    uiState = uiState,

                    onAddItem = {
                        backStack.add(
                            AddClothesShoppingItem
                        )
                    },

                    onTogglePurchased =
                        viewModel::togglePurchased,

                    onAddToWardrobe =
                        viewModel::addToWardrobe,

                    onDelete =
                        viewModel::deleteItem,

                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<AddClothesShoppingItem> {

                val viewModel:
                    AddClothesShoppingItemViewModel =
                    viewModel(
                        factory =
                            AddClothesShoppingItemViewModelFactory(
                                app.clothesShoppingRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                LaunchedEffect(
                    uiState.isSaved
                ) {
                    if (uiState.isSaved) {
                        backStack.removeLastOrNull()
                    }
                }

                AddClothesShoppingItemScreen(
                    uiState = uiState,

                    onNameChanged =
                        viewModel::onNameChanged,

                    onCategoryChanged =
                        viewModel::onCategoryChanged,

                    onColorChanged =
                        viewModel::onColorChanged,

                    onSave =
                        viewModel::save,

                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<Home> {

                val viewModel:
                    HomeViewModel =
                    viewModel(
                        factory =
                            HomeViewModelFactory(
                                kitchenRepository =
                                    app.kitchenRepository,
                                wardrobeRepository =
                                    app.wardrobeRepository,
                                cleaningRepository =
                                    app.cleaningRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                HomeScreen(
                    uiState = uiState,

                    onKitchen = {
                        backStack.add(
                            KitchenInventory
                        )
                    },

                    onShopping = {
                        backStack.add(
                            ShoppingList
                        )
                    },

                    onWardrobe = {
                        backStack.add(
                            WardrobeInventory
                        )
                    },
                    onClothesShopping = {
                        backStack.add(
                            ClothesShopping
                        )
                    },

                    onCleaning = {
                        backStack.add(
                            Cleaning
                        )
                    }
                )
            }

                        
            entry<WardrobeInventory> {

                val viewModel:
                    WardrobeInventoryViewModel =
                    viewModel(
                        factory =
                            WardrobeInventoryViewModelFactory(
                                app.wardrobeRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                WardrobeInventoryScreen(
                    uiState = uiState,

                    onAddItem = {
                        backStack.add(
                            AddWardrobeItem
                        )
                    },

                    onItemClick = { itemId ->
                        backStack.add(
                            WardrobeItemDetails(
                                itemId = itemId
                            )
                        )
                    }
                )
            }

            entry<AddWardrobeItem> {

                val viewModel:
                    AddWardrobeItemViewModel =
                    viewModel(
                        factory =
                            AddWardrobeItemViewModelFactory(
                                app.wardrobeRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                LaunchedEffect(
                    uiState.isSaved
                ) {
                    if (uiState.isSaved) {
                        backStack.removeLastOrNull()
                    }
                }

                AddWardrobeItemScreen(
                    uiState = uiState,

                    onNameChanged =
                        viewModel::onNameChanged,

                    onCategoryChanged =
                        viewModel::onCategoryChanged,

                    onColorChanged =
                        viewModel::onColorChanged,

                    onStatusChanged =
                        viewModel::onStatusChanged,

                    onNotesChanged =
                        viewModel::onNotesChanged,

                    onSave =
                        viewModel::save,

                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }            

            entry<WardrobeItemDetails> { key ->

                val viewModel:
                    WardrobeItemDetailViewModel =
                    viewModel(
                        factory =
                            WardrobeItemDetailViewModelFactory(
                                itemId = key.itemId,
                                repository =
                                    app.wardrobeRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                WardrobeItemDetailScreen(
                    uiState = uiState,

                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<CleaningTaskDetails> { key ->

                val viewModel:
                    CleaningTaskDetailViewModel =
                    viewModel(
                        factory =
                            CleaningTaskDetailViewModelFactory(
                                taskId = key.taskId,
                                repository =
                                    app.cleaningRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                LaunchedEffect(
                    uiState.isDeleted
                ) {
                    if (uiState.isDeleted) {
                        backStack.removeLastOrNull()
                    }
                }

                CleaningTaskDetailScreen(
                    uiState = uiState,

                    onMarkCleanedToday =
                        viewModel::markCleanedToday,

                    onStartEdit =
                        viewModel::startEdit,

                    onCancelEdit =
                        viewModel::cancelEdit,

                    onEditNameChanged =
                        viewModel::onEditNameChanged,

                    onEditAreaChanged =
                        viewModel::onEditAreaChanged,

                    onSaveEdit =
                        viewModel::saveEdit,

                    onStartDateEdit =
                        viewModel::startDateEdit,

                    onCancelDateEdit =
                        viewModel::cancelDateEdit,

                    onDateChanged =
                        viewModel::onDateChanged,

                    onSaveDate =
                        viewModel::saveDate,

                    onResetDate =
                        viewModel::resetLastCleanedDate,

                    onDelete =
                        viewModel::deleteTask,

                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }


            entry<Cleaning> {

                val viewModel:
                    CleaningViewModel =
                    viewModel(
                        factory =
                            CleaningViewModelFactory(
                                app.cleaningRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                CleaningScreen(
                    uiState = uiState,
                    onAddTask = {
                        backStack.add(
                            AddCleaningTask
                        )
                    },
                    onTaskClick = { taskId ->
                        backStack.add(
                            CleaningTaskDetails(
                                taskId = taskId
                            )
                        )
                    },
                    onMarkCleanedToday =
                        viewModel::markCleanedToday
                )
            }

            entry<AddCleaningTask> {

                val viewModel:
                    AddCleaningTaskViewModel =
                    viewModel(
                        factory =
                            AddCleaningTaskViewModelFactory(
                                app.cleaningRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                LaunchedEffect(
                    uiState.isSaved
                ) {
                    if (uiState.isSaved) {
                        backStack.removeLastOrNull()
                    }
                }

                AddCleaningTaskScreen(
                    uiState = uiState,

                    onAreaChanged =
                        viewModel::onAreaChanged,

                    onNameChanged =
                        viewModel::onNameChanged,

                    onSave =
                        viewModel::save,

                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }



            entry<KitchenInventory> {
                val viewModel:
                    InventoryViewModel =
                    viewModel(
                        factory =
                            InventoryViewModelFactory(
                                app.kitchenRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                InventoryScreen(
                    uiState = uiState,

                    onAddItem = {
                        backStack.add(
                            AddKitchenItem
                        )
                    },

                    onItemClick = { itemId ->
                        backStack.add(
                            KitchenItemDetails(
                                itemId = itemId
                            )
                        )
                    }
                )
            }

            entry<AddKitchenItem> {
                val viewModel:
                    AddKitchenItemViewModel =
                    viewModel(
                        factory =
                            AddKitchenItemViewModelFactory(
                                app.kitchenRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                LaunchedEffect(
                    uiState.isSaved
                ) {
                    if (uiState.isSaved) {
                        backStack.removeLastOrNull()
                    }
                }

                AddKitchenItemScreen(
                    uiState = uiState,
                    onNameChanged =
                        viewModel::onNameChanged,
                    onQuantityChanged =
                        viewModel::onQuantityChanged,
                    onUnitChanged =
                        viewModel::onUnitChanged,
                    onLocationChanged =
                        viewModel::onLocationChanged,
                    onExpiryDateChanged =
                        viewModel::onExpiryDateChanged,
                    onSave =
                        viewModel::save,
                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<KitchenItemDetails> {
                key ->

                val viewModel:
                    KitchenItemDetailViewModel =
                    viewModel(
                        factory =
                            KitchenItemDetailViewModelFactory(
                                itemId =
                                    key.itemId,
                                repository =
                                    app.kitchenRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                val isDeleted by
                    viewModel.isDeleted
                        .collectAsStateWithLifecycle()

                LaunchedEffect(
                    isDeleted
                ) {
                    if (isDeleted) {
                        backStack.removeLastOrNull()
                    }
                }

                KitchenItemDetailScreen(
                    uiState = uiState,
                    onIncreaseQuantity =
                        viewModel::increaseQuantity,
                    onDecreaseQuantity =
                        viewModel::decreaseQuantity,

                    onEdit = {
                        backStack.add(
                            EditKitchenItem(
                                key.itemId
                            )
                        )
                    },

                    onAddToShoppingList =
                        viewModel::addToShoppingList,

                    onDelete =
                        viewModel::deleteItem,

                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<EditKitchenItem> {
                key ->

                val viewModel:
                    EditKitchenItemViewModel =
                    viewModel(
                        factory =
                            EditKitchenItemViewModelFactory(
                                itemId =
                                    key.itemId,
                                repository =
                                    app.kitchenRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                LaunchedEffect(
                    uiState.isSaved
                ) {
                    if (uiState.isSaved) {
                        backStack.removeLastOrNull()
                    }
                }

                EditKitchenItemScreen(
                    uiState = uiState,
                    onNameChanged =
                        viewModel::onNameChanged,
                    onQuantityChanged =
                        viewModel::onQuantityChanged,
                    onUnitChanged =
                        viewModel::onUnitChanged,
                    onLocationChanged =
                        viewModel::onLocationChanged,
                    onExpiryDateChanged =
                        viewModel::onExpiryDateChanged,
                    onSave =
                        viewModel::save,
                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<ShoppingList> {
                val viewModel:
                    ShoppingListViewModel =
                    viewModel(
                        factory =
                            ShoppingListViewModelFactory(
                                app.kitchenRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                ShoppingListScreen(
                    uiState = uiState,
                    onSearchQueryChanged =
                        viewModel::onSearchQueryChanged,

                    onFilterChanged =
                        viewModel::onFilterChanged,

                    onAddItem = {
                        backStack.add(
                            AddShoppingItem
                        )
                    },

                    onTogglePurchased =
                        viewModel::togglePurchased,
                    
                    onSetQuantity =
                        viewModel::setQuantity,

                    onIncreaseQuantity =
                        viewModel::increaseQuantity,

                    onDecreaseQuantity =
                        viewModel::decreaseQuantity,

                    onAddManualItemToKitchen =
                        viewModel::addManualItemToKitchen,

                    onDelete =
                        viewModel::deleteItem,

                    onClearPurchased =
                        viewModel::clearPurchased,

                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }

            entry<AddShoppingItem> {
                val viewModel:
                    AddShoppingItemViewModel =
                    viewModel(
                        factory =
                            AddShoppingItemViewModelFactory(
                                app.kitchenRepository
                            )
                    )

                val uiState by
                    viewModel.uiState
                        .collectAsStateWithLifecycle()

                LaunchedEffect(
                    uiState.isSaved
                ) {
                    if (uiState.isSaved) {
                        backStack.removeLastOrNull()
                    }
                }

                AddShoppingItemScreen(
                    uiState = uiState,
                    onNameChanged =
                        viewModel::onNameChanged,
                    onQuantityChanged =
                        viewModel::onQuantityChanged,
                    onUnitChanged =
                        viewModel::onUnitChanged,
                    onSave =
                        viewModel::save,
                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }
        }
    )
}

