package com.example.pharmapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medicaments")
data class Medicament(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val pharmacieId: Long, // Référence à la pharmacie
    val nom: String,
    val description: String,
    val prix: Double,
    val quantite: Int,
    val categorie: String,
    val dateExpiration: String? = null,
    val codeBarre: String? = null,
    val fabricant: String? = null,
    val dateAjout: Long = System.currentTimeMillis()
)

