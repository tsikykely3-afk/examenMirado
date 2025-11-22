package com.example.pharmapp

import android.app.Application
import com.example.pharmapp.data.database.DatabaseInitializer
import com.example.pharmapp.data.database.PharmappDatabase
import com.example.pharmapp.data.repository.MedicamentRepository
import com.example.pharmapp.data.repository.PharmacieRepository

class PharmappApplication : Application() {
    val database by lazy { PharmappDatabase.getDatabase(this) }
    val medicamentRepository by lazy { MedicamentRepository(database.medicamentDao()) }
    val pharmacieRepository by lazy { PharmacieRepository(database.pharmacieDao()) }
    
    // Pour la compatibilité avec l'ancien code
    val repository by lazy { medicamentRepository }

    override fun onCreate() {
        super.onCreate()
        // Initialiser la base de données avec des pharmacies malgaches
        DatabaseInitializer.initializeDatabase(this)
    }
}

