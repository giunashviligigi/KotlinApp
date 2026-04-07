package com.example.myapplication_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.fragment.app.Fragment

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FigmaShopApp()
        }
    }

    @Suppress("UNUSED_PARAMETER")
    fun navigateToFragment(fragment: Fragment) {
    }
}