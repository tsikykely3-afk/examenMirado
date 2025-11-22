package com.example.pharmapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pharmacies")
data class Pharmacie(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nom: String,
    val adresse: String,
    val telephone: String,
    val lieu: String, // Lieu malgache (Antananarivo, Antsirabe, Toamasina, etc.)
    val horaireOuverture: String = "08:00",
    val horaireFermeture: String = "18:00",
    val latitude: Double? = null,
    val longitude: Double? = null
)

