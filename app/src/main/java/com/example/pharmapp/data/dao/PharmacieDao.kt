package com.example.pharmapp.data.dao

import androidx.room.*
import com.example.pharmapp.data.model.Pharmacie
import kotlinx.coroutines.flow.Flow

@Dao
interface PharmacieDao {
    @Query("SELECT * FROM pharmacies ORDER BY nom ASC")
    fun getAllPharmacies(): Flow<List<Pharmacie>>

    @Query("SELECT * FROM pharmacies WHERE id = :id")
    suspend fun getPharmacieById(id: Long): Pharmacie?

    @Query("SELECT * FROM pharmacies WHERE lieu LIKE '%' || :lieu || '%' ORDER BY nom ASC")
    fun getPharmaciesByLieu(lieu: String): Flow<List<Pharmacie>>

    @Query("SELECT * FROM pharmacies WHERE nom LIKE '%' || :query || '%' OR adresse LIKE '%' || :query || '%' OR lieu LIKE '%' || :query || '%' ORDER BY nom ASC")
    fun searchPharmacies(query: String): Flow<List<Pharmacie>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPharmacie(pharmacie: Pharmacie): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPharmacies(pharmacies: List<Pharmacie>)

    @Update
    suspend fun updatePharmacie(pharmacie: Pharmacie)

    @Delete
    suspend fun deletePharmacie(pharmacie: Pharmacie)
}

