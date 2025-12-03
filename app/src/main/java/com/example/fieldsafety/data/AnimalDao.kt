package com.example.fieldsafety.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface AnimalDao {
    @Insert
    suspend fun insertAll(animals: List<Animal>)

    @Query("SELECT * FROM animals WHERE description LIKE :query")
    suspend fun findAnimals(query: String): List<Animal>
}