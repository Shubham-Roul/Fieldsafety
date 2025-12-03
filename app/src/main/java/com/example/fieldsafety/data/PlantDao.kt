package com.example.fieldsafety.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PlantDao {
    @Insert
    suspend fun insertAll(plants: List<Plant>)

    @Query("SELECT * FROM plants WHERE description LIKE :query")
    suspend fun findPlants(query: String): List<Plant>
}