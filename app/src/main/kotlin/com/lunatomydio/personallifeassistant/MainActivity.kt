package com.lunatomydio.personallifeassistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.lunatomydio.personallifeassistant.ui.theme.PersonalLifeAssistantTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val app =
            application as PersonalLifeAssistantApp

        setContent {
            PersonalLifeAssistantTheme {
                MainNavigation(app)
            }
        }
    }
}