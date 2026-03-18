package com.example.etemovie

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.etemovie.navigation.NavGraph
import com.example.etemovie.ui.theme.RetroFlixTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RetroFlixTheme {
                NavGraph()
            }
        }
    }
}