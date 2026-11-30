package com.lunatomydio.personallifeassistant

import android.app.Application
import com.lunatomydio.personallifeassistant.core.database.AppDatabase
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository
import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeRepository

class PersonalLifeAssistantApp : Application() {

    val database by lazy {
        AppDatabase.getInstance(this)
    }

    val kitchenRepository by lazy {
        KitchenRepository(
            kitchenDao = database.kitchenDao(),
            shoppingDao = database.shoppingDao()
        )
    }
    val wardrobeRepository by lazy {
        WardrobeRepository(
            wardrobeDao =
                database.wardrobeDao()
        )
    }


}