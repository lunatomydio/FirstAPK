package com.lunatomydio.personallifeassistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.inventory.InventoryScreen
import com.lunatomydio.personallifeassistant.kitchen.ui.inventory.InventoryViewModel
import com.lunatomydio.personallifeassistant.kitchen.ui.inventory.InventoryViewModelFactory
import com.lunatomydio.personallifeassistant.ui.theme.PersonalLifeAssistantTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val app =
            application as PersonalLifeAssistantApp

        setContent {
    PersonalLifeAssistantTheme {

        val inventoryViewModel: InventoryViewModel =
            viewModel(
                factory = InventoryViewModelFactory(
                    app.kitchenRepository
                )
            )

        val uiState by
            inventoryViewModel.uiState.collectAsState()

        InventoryScreen(
            uiState = uiState,
            onAddItem = {}
        )
    }
    }
    }
}
