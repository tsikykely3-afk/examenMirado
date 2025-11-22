package com.example.pharmapp.data.repository

import com.example.pharmapp.data.dao.PharmacieDao
import com.example.pharmapp.data.model.Pharmacie
import kotlinx.coroutines.flow.Flow

class PharmacieRepository(private val pharmacieDao: PharmacieDao) {
    fun getAllPharmacies(): Flow<List<Pharmacie>> = pharmacieDao.getAllPharmacies()

    suspend fun getPharmacieById(id: Long): Pharmacie? = pharmacieDao.getPharmacieById(id)

    fun getPharmaciesByLieu(lieu: String): Flow<List<Pharmacie>> = pharmacieDao.getPharmaciesByLieu(lieu)

    fun searchPharmacies(query: String): Flow<List<Pharmacie>> = pharmacieDao.searchPharmacies(query)

    suspend fun insertPharmacie(pharmacie: Pharmacie): Long = pharmacieDao.insertPharmacie(pharmacie)

    suspend fun insertPharmacies(pharmacies: List<Pharmacie>) = pharmacieDao.insertPharmacies(pharmacies)

    suspend fun updatePharmacie(pharmacie: Pharmacie) = pharmacieDao.updatePharmacie(pharmacie)

    suspend fun deletePharmacie(pharmacie: Pharmacie) = pharmacieDao.deletePharmacie(pharmacie)
}

