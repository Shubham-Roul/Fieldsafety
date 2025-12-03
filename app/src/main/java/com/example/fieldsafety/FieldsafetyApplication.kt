package com.example.fieldsafety

import android.app.Application
import com.example.fieldsafety.data.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FieldsafetyApplication : Application() {

    private val applicationScope = CoroutineScope(Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        // Initialize the database when the application starts
        applicationScope.launch {
            AppDatabase.getDatabase(this@FieldsafetyApplication)
        }
    }
}