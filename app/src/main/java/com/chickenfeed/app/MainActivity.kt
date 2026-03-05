package com.chickenfeed.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.chickenfeed.app.data.database.AppDatabase
import com.chickenfeed.app.data.repository.DishRepository
import com.chickenfeed.app.ui.screens.MainScreen
import com.chickenfeed.app.ui.theme.ChickenFeedTheme
import com.chickenfeed.app.ui.viewmodel.DishViewModel
import com.chickenfeed.app.ui.viewmodel.DishViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = DishRepository(database.dishDao())
        val viewModelFactory = DishViewModelFactory(repository)
        
        setContent {
            ChickenFeedTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: DishViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
                        factory = viewModelFactory
                    )
                    MainScreen(viewModel = viewModel)
                }
            }
        }
    }
}
