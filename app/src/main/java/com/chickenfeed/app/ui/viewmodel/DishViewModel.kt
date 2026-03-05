package com.chickenfeed.app.ui.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.chickenfeed.app.data.model.Dish
import com.chickenfeed.app.data.repository.DishRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DishViewModel(private val repository: DishRepository) : ViewModel() {
    val dishes: StateFlow<List<Dish>> = repository.allDishes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    
    val dishCount: StateFlow<Int> = repository.dishCount
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
    
    private val _randomDish = MutableStateFlow<Dish?>(null)
    val randomDish: StateFlow<Dish?> = _randomDish.asStateFlow()
    
    private val _isRandomDialogVisible = MutableStateFlow(false)
    val isRandomDialogVisible: StateFlow<Boolean> = _isRandomDialogVisible.asStateFlow()
    
    fun addDish(name: String, photoUri: Uri?, recipe: String) {
        viewModelScope.launch {
            val dish = Dish(
                name = name,
                photoUri = photoUri?.toString(),
                recipe = recipe
            )
            repository.insertDish(dish)
        }
    }
    
    fun updateDish(dish: Dish) {
        viewModelScope.launch {
            repository.updateDish(dish)
        }
    }
    
    fun deleteDish(dish: Dish) {
        viewModelScope.launch {
            repository.deleteDish(dish)
        }
    }
    
    fun pickRandomDish() {
        viewModelScope.launch {
            val dish = repository.getRandomDish()
            _randomDish.value = dish
            _isRandomDialogVisible.value = true
        }
    }
    
    fun hideRandomDialog() {
        _isRandomDialogVisible.value = false
    }
    
    fun getDishById(id: Long, onResult: (Dish?) -> Unit) {
        viewModelScope.launch {
            onResult(repository.getDishById(id))
        }
    }
}

class DishViewModelFactory(private val repository: DishRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DishViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return DishViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
