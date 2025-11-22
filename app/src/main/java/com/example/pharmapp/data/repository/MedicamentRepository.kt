package com.example.pharmapp.data.repository

import com.example.pharmapp.data.dao.MedicamentDao
import com.example.pharmapp.data.model.Medicament
import kotlinx.coroutines.flow.Flow

class MedicamentRepository(private val medicamentDao: MedicamentDao) {
    fun getAllMedicaments(): Flow<List<Medicament>> = medicamentDao.getAllMedicaments()

    suspend fun getMedicamentById(id: Long): Medicament? = medicamentDao.getMedicamentById(id)

    fun searchMedicaments(query: String): Flow<List<Medicament>> = medicamentDao.searchMedicaments(query)

    fun getMedicamentsFaibleStock(seuil: Int = 10): Flow<List<Medicament>> = medicamentDao.getMedicamentsFaibleStock(seuil)

    fun getMedicamentsByCategorie(categorie: String): Flow<List<Medicament>> = medicamentDao.getMedicamentsByCategorie(categorie)

    fun getMedicamentsByPharmacie(pharmacieId: Long): Flow<List<Medicament>> = medicamentDao.getMedicamentsByPharmacie(pharmacieId)

    fun searchMedicamentsByPharmacie(pharmacieId: Long, query: String): Flow<List<Medicament>> = medicamentDao.searchMedicamentsByPharmacie(pharmacieId, query)

    suspend fun insertMedicament(medicament: Medicament): Long = medicamentDao.insertMedicament(medicament)

    suspend fun updateMedicament(medicament: Medicament) = medicamentDao.updateMedicament(medicament)

    suspend fun deleteMedicament(medicament: Medicament) = medicamentDao.deleteMedicament(medicament)

    suspend fun deleteMedicamentById(id: Long) = medicamentDao.deleteMedicamentById(id)
}

