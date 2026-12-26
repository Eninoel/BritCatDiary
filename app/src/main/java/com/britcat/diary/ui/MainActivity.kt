package com.britcat.diary.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.britcat.diary.ui.navigation.BritCatNavHost
import com.britcat.diary.ui.theme.BritCatTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main entry point activity.
 * Uses edge-to-edge display and sets up the navigation host.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BritCatTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    BritCatNavHost()
                }
            }
        }
    }
}
