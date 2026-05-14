package com.jenugumpu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.jenugumpu.navigation.JenuGumpuNavHost
import com.jenugumpu.ui.theme.JenuGumpuTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JenuGumpuTheme {
                JenuGumpuNavHost()
            }
        }
    }
}
