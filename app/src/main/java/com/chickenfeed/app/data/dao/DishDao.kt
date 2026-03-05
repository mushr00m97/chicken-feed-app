package com.chickenfeed.app.data.dao

import androidx.room.*
import com.chickenfeed.app.data.model.Dish
import kotlinx.coroutines.flow.Flow

@Dao
interface DishDao {
    @Query("SELECT * FROM dishes ORDER BY createdAt DESC")
    fun getAllDishes(): Flow<List<Dish>>
    
    @Query("SELECT * FROM dishes WHERE id = :id")
    suspend fun getDishById(id: Long): Dish?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDish(dish: Dish): Long
    
    @Update
    suspend fun updateDish(dish: Dish)
    
    @Delete
    suspend fun deleteDish(dish: Dish)
    
    @Query("SELECT * FROM dishes ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomDish(): Dish?
    
    @Query("SELECT COUNT(*) FROM dishes")
    fun getDishCount(): Flow<Int>
}
