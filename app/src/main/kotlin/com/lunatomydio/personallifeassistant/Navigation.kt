package com.lunatomydio.personallifeassistant
import com.lunatomydio.personallifeassistant.kitchen.ui.edit.EditKitchenItemScreen
import com.lunatomydio.personallifeassistant.kitchen.ui.edit.EditKitchenItemViewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.edit.EditKitchenItemViewModelFactory
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.lunatomydio.personallifeassistant.kitchen.ui.add.AddKitchenItemScreen
import com.lunatomydio.personallifeassistant.kitchen.ui.add.AddKitchenItemViewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.add.AddKitchenItemViewModelFactory
import com.lunatomydio.personallifeassistant.kitchen.ui.inventory.InventoryScreen
import com.lunatomydio.personallifeassistant.kitchen.ui.inventory.InventoryViewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.inventory.InventoryViewModelFactory
import com.lunatomydio.personallifeassistant.kitchen.ui.detail.KitchenItemDetailScreen
import com.lunatomydio.personallifeassistant.kitchen.ui.detail.KitchenItemDetailViewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.detail.KitchenItemDetailViewModelFactory
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator

@Composable
fun MainNavigation(
    app: PersonalLifeAssistantApp
) {
    val backStack =
        rememberNavBackStack(KitchenInventory)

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

            entry<KitchenInventory> {

                val viewModel: InventoryViewModel =
                    viewModel(
                        factory = InventoryViewModelFactory(
                            app.kitchenRepository
                        )
                    )

                val uiState by
                    viewModel.uiState.collectAsStateWithLifecycle()

                InventoryScreen(
                    uiState = uiState,

                    onAddItem = {
                        backStack.add(AddKitchenItem)
                    },

                    onItemClick = { itemId ->
                        backStack.add(
                            KitchenItemDetails(itemId)
                        )
                    }
                )
            }

            entry<AddKitchenItem> {

                val viewModel: AddKitchenItemViewModel =
                    viewModel(
                        factory = AddKitchenItemViewModelFactory(
                            app.kitchenRepository
                        )
                    )

                val uiState by
                    viewModel.uiState.collectAsStateWithLifecycle()

                LaunchedEffect(uiState.isSaved) {
                    if (uiState.isSaved) {
                        backStack.removeLastOrNull()
                    }
                }

                AddKitchenItemScreen(
                    uiState = uiState,
                    onNameChanged = viewModel::onNameChanged,
                    onQuantityChanged = viewModel::onQuantityChanged,
                    onUnitChanged = viewModel::onUnitChanged,
                    onLocationChanged = viewModel::onLocationChanged,
                    onExpiryDateChanged = viewModel::onExpiryDateChanged,
                    onSave = viewModel::save,
                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }
            entry<KitchenItemDetails> { key ->
                val viewModel: KitchenItemDetailViewModel =
                    viewModel(
                        factory = KitchenItemDetailViewModelFactory(
                            itemId = key.itemId,
                            repository = app.kitchenRepository
                        )
                    )

                val uiState by
                    viewModel.uiState.collectAsStateWithLifecycle()

                KitchenItemDetailScreen(
                    uiState = uiState,
                    onIncreaseQuantity = viewModel::increaseQuantity,
                    onDecreaseQuantity = viewModel::decreaseQuantity,

                    onEdit = {
                        backStack.add(
                            EditKitchenItem(key.itemId)
                        )
                    },

                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }
            entry<EditKitchenItem> { key ->

                val viewModel: EditKitchenItemViewModel =
                    viewModel(
                        factory = EditKitchenItemViewModelFactory(
                            itemId = key.itemId,
                            repository = app.kitchenRepository
                        )
                    )

                val uiState by
                    viewModel.uiState.collectAsStateWithLifecycle()

                LaunchedEffect(uiState.isSaved) {
                    if (uiState.isSaved) {
                        backStack.removeLastOrNull()
                    }
                }

                EditKitchenItemScreen(
                    uiState = uiState,
                    onNameChanged = viewModel::onNameChanged,
                    onQuantityChanged = viewModel::onQuantityChanged,
                    onUnitChanged = viewModel::onUnitChanged,
                    onLocationChanged = viewModel::onLocationChanged,
                    onExpiryDateChanged = viewModel::onExpiryDateChanged,
                    onSave = viewModel::save,
                    onBack = {
                        backStack.removeLastOrNull()
                    }
                )
            }
        }
    )
}