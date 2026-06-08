package com.jjm.frontend

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.jjm.frontend.ui.screens.LoginScreen
import com.jjm.frontend.ui.theme.JJMFrontendTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            JJMFrontendTheme {
                LoginScreen()
            }
        }
    }
}