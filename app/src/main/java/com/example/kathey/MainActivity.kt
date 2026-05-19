package com.example.kathey

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.kathey.ui.NammaKatheyApp
import com.example.kathey.ui.theme.KatheyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KatheyTheme {
                NammaKatheyApp()
            }
        }
    }
}
