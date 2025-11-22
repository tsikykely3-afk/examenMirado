package com.example.pharmapp.data.dao

import androidx.room.*
import com.example.pharmapp.data.model.Medicament
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicamentDao {
    @Query("SELECT * FROM medicaments ORDER BY nom ASC")
    fun getAllMedicaments(): Flow<List<Medicament>>

    @Query("SELECT * FROM medicaments WHERE id = :id")
    suspend fun getMedicamentById(id: Long): Medicament?

    @Query("SELECT * FROM medicaments WHERE nom LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%' OR categorie LIKE '%' || :query || '%' ORDER BY nom ASC")
    fun searchMedicaments(query: String): Flow<List<Medicament>>

    @Query("SELECT * FROM medicaments WHERE quantite <= :seuil ORDER BY quantite ASC")
    fun getMedicamentsFaibleStock(seuil: Int = 10): Flow<List<Medicament>>

    @Query("SELECT * FROM medicaments WHERE categorie = :categorie ORDER BY nom ASC")
    fun getMedicamentsByCategorie(categorie: String): Flow<List<Medicament>>

    @Query("SELECT * FROM medicaments WHERE pharmacieId = :pharmacieId ORDER BY nom ASC")
    fun getMedicamentsByPharmacie(pharmacieId: Long): Flow<List<Medicament>>

    @Query("SELECT * FROM medicaments WHERE pharmacieId = :pharmacieId AND (nom LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%' OR categorie LIKE '%' || :query || '%') ORDER BY nom ASC")
    fun searchMedicamentsByPharmacie(pharmacieId: Long, query: String): Flow<List<Medicament>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicament(medicament: Medicament): Long

    @Update
    suspend fun updateMedicament(medicament: Medicament)

    @Delete
    suspend fun deleteMedicament(medicament: Medicament)

    @Query("DELETE FROM medicaments WHERE id = :id")
    suspend fun deleteMedicamentById(id: Long)
}

