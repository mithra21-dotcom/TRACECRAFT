package com.tracecraft.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.tracecraft.app.di.TraceCraftApplication
import com.tracecraft.app.presentation.navigation.TraceCraftApp
import com.tracecraft.app.ui.theme.TraceCraftTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as TraceCraftApplication).container
        setContent {
            TraceCraftTheme {
                TraceCraftApp(container)
            }
        }
    }
}
