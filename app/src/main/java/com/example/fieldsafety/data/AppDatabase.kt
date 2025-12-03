package com.example.fieldsafety.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Animal::class, Plant::class], version = 2)
abstract class AppDatabase : RoomDatabase() {

    abstract fun animalDao(): AnimalDao
    abstract fun plantDao(): PlantDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                )
                .fallbackToDestructiveMigration()
                .addCallback(AppDatabaseCallback(context))
                .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class AppDatabaseCallback(private val context: Context) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let {
                val scope = CoroutineScope(Dispatchers.IO)
                scope.launch {
                    populateDatabase(it.animalDao(), it.plantDao())
                }
            }
        }

        suspend fun populateDatabase(animalDao: AnimalDao, plantDao: PlantDao) {
            animalDao.insertAll(
                listOf(
                    Animal(name = "Tiger", description = "large cat with orange and black stripes", isDangerous = true),
                    Animal(name = "Elephant", description = "large grey animal with a trunk", isDangerous = false),
                    Animal(name = "Cobra", description = "snake with a hood that hisses", isDangerous = true),
                    Animal(name = "Bear", description = "large brown or black furry mammal that growls", isDangerous = true),
                    Animal(name = "Wolf", description = "grey or white dog-like animal that howls", isDangerous = true),
                    Animal(name = "Fox", description = "small reddish-brown mammal with a bushy tail", isDangerous = false)
                )
            )
            plantDao.insertAll(
                listOf(
                    Plant(name = "Poison Ivy", description = "plant with three shiny leaves", isPoisonous = true),
                    Plant(name = "Oak Tree", description = "large tree with acorns", isPoisonous = false),
                    Plant(name = "Dandelion", description = "yellow flower that turns into a white puffball", isPoisonous = false)
                )
            )
        }
    }
}