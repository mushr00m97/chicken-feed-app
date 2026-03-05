package com.chickenfeed.app.data.repository

import com.chickenfeed.app.data.dao.DishDao
import com.chickenfeed.app.data.model.Dish
import kotlinx.coroutines.flow.Flow

class DishRepository(private val dishDao: DishDao) {
    val allDishes: Flow<List<Dish>> = dishDao.getAllDishes()
    val dishCount: Flow<Int> = dishDao.getDishCount()
    
    suspend fun getDishById(id: Long): Dish? = dishDao.getDishById(id)
    
    suspend fun insertDish(dish: Dish): Long = dishDao.insertDish(dish)
    
    suspend fun updateDish(dish: Dish) = dishDao.updateDish(dish)
    
    suspend fun deleteDish(dish: Dish) = dishDao.deleteDish(dish)
    
    suspend fun getRandomDish(): Dish? = dishDao.getRandomDish()
}
