package com.xit.companion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import com.xit.companion.data.ConfigState
import com.xit.companion.ui.MainScreen
import com.xit.companion.ui.theme.XitCompanionTheme

// Ponto de entrada do app: o Android abre esta classe primeiro.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            XitCompanionTheme {
                val state = remember { ConfigState() }
                MainScreen(state)
            }
        }
    }
}
