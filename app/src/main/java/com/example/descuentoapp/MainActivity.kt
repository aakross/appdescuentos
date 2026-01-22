package com.example.descuentoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.descuentoapp.ui.theme.DescuentoAppTheme
import com.example.descuentoapp.viewModels.CalcularViewModel1
import com.example.descuentoapp.viewModels.CalcularViewModel2
import com.example.descuentoapp.viewModels.CalcularViewModel3
import com.example.descuentoapp.views.HomeView
import com.example.descuentoapp.views.HomeView2
import com.example.descuentoapp.views.HomeView3

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel: CalcularViewModel3 by viewModels()
        enableEdgeToEdge()
        setContent {
            DescuentoAppTheme {
                HomeView3(viewModel)
            }
        }
    }
}

