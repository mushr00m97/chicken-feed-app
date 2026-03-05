package com.chickenfeed.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dishes")
data class Dish(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val photoUri: String?,
    val recipe: String,
    val createdAt: Long = System.currentTimeMillis()
)
