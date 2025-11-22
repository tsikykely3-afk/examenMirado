package com.example.pharmapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.pharmapp.data.dao.MedicamentDao
import com.example.pharmapp.data.dao.PharmacieDao
import com.example.pharmapp.data.model.Medicament
import com.example.pharmapp.data.model.Pharmacie

@Database(entities = [Pharmacie::class, Medicament::class], version = 2, exportSchema = false)
abstract class PharmappDatabase : RoomDatabase() {
    abstract fun medicamentDao(): MedicamentDao
    abstract fun pharmacieDao(): PharmacieDao

    companion object {
        @Volatile
        private var INSTANCE: PharmappDatabase? = null

        fun getDatabase(context: Context): PharmappDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PharmappDatabase::class.java,
                    "pharmapp_database"
                )
                    .fallbackToDestructiveMigration() // Permet de recréer la base en cas de changement de schéma
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

