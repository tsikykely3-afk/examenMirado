package com.example.pharmapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.pharmapp.data.model.Medicament
import com.example.pharmapp.data.model.Pharmacie
import com.example.pharmapp.data.repository.MedicamentRepository
import com.example.pharmapp.data.repository.PharmacieRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

data class PharmacieWithMedicaments(
    val pharmacie: Pharmacie,
    val medicaments: List<Medicament>
)

class PharmacieViewModel(
    private val pharmacieRepository: PharmacieRepository,
    private val medicamentRepository: MedicamentRepository
) : ViewModel() {
    private val _pharmacies = MutableStateFlow<List<Pharmacie>>(emptyList())
    val pharmacies: StateFlow<List<Pharmacie>> = _pharmacies.asStateFlow()

    private val _pharmaciesWithMedicaments = MutableStateFlow<List<PharmacieWithMedicaments>>(emptyList())
    val pharmaciesWithMedicaments: StateFlow<List<PharmacieWithMedicaments>> = _pharmaciesWithMedicaments.asStateFlow()

    private val _selectedPharmacie = MutableStateFlow<Pharmacie?>(null)
    val selectedPharmacie: StateFlow<Pharmacie?> = _selectedPharmacie.asStateFlow()

    private val _medicamentsOfSelectedPharmacie = MutableStateFlow<List<Medicament>>(emptyList())
    val medicamentsOfSelectedPharmacie: StateFlow<List<Medicament>> = _medicamentsOfSelectedPharmacie.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedLieu = MutableStateFlow<String?>(null)
    val selectedLieu: StateFlow<String?> = _selectedLieu.asStateFlow()

    val lieuxMalagasy = listOf(
        "Antananarivo",
        "Antsirabe",
        "Toamasina",
        "Mahajanga",
        "Fianarantsoa",
        "Toliara",
        "Antsiranana",
        "Ambovombe",
        "Morondava",
        "Sambava"
    )

    private var pharmaciesJob: Job? = null
    private var medicamentsJob: Job? = null

    init {
        loadPharmacies()
        loadPharmaciesWithMedicaments()
    }

    private fun loadPharmacies() {
        pharmaciesJob?.cancel()
        pharmaciesJob = viewModelScope.launch {
            if (_selectedLieu.value == null && _searchQuery.value.isBlank()) {
                pharmacieRepository.getAllPharmacies().collect { pharmaciesList ->
                    _pharmacies.value = pharmaciesList
                }
            } else if (_selectedLieu.value != null && _searchQuery.value.isBlank()) {
                pharmacieRepository.getPharmaciesByLieu(_selectedLieu.value!!).collect { pharmaciesList ->
                    _pharmacies.value = pharmaciesList
                }
            } else if (_selectedLieu.value == null && _searchQuery.value.isNotBlank()) {
                pharmacieRepository.searchPharmacies(_searchQuery.value).collect { pharmaciesList ->
                    _pharmacies.value = pharmaciesList
                }
            } else {
                pharmacieRepository.searchPharmacies(_searchQuery.value).collect { pharmaciesList ->
                    _pharmacies.value = pharmaciesList.filter { it.lieu == _selectedLieu.value }
                }
            }
        }
    }

    private fun loadPharmaciesWithMedicaments() {
        viewModelScope.launch {
            pharmacieRepository.getAllPharmacies().collect { pharmaciesList ->
                val updatedList = pharmaciesList.map { pharmacie ->
                    async {
                        val medicaments = medicamentRepository.getMedicamentsByPharmacie(pharmacie.id).first()
                        PharmacieWithMedicaments(pharmacie, medicaments)
                    }
                }.awaitAll()
                _pharmaciesWithMedicaments.value = updatedList
            }
        }
    }

    fun searchPharmacies(query: String) {
        _searchQuery.value = query
        loadPharmacies()
    }

    fun filterByLieu(lieu: String?) {
        _selectedLieu.value = lieu
        loadPharmacies()
    }

    fun selectPharmacie(pharmacie: Pharmacie) {
        _selectedPharmacie.value = pharmacie
        loadMedicamentsOfPharmacie(pharmacie.id)
    }

    private fun loadMedicamentsOfPharmacie(pharmacieId: Long) {
        medicamentsJob?.cancel()
        medicamentsJob = viewModelScope.launch {
            if (_searchQuery.value.isBlank()) {
                medicamentRepository.getMedicamentsByPharmacie(pharmacieId).collect { medicamentsList ->
                    _medicamentsOfSelectedPharmacie.value = medicamentsList
                }
            } else {
                medicamentRepository.searchMedicamentsByPharmacie(pharmacieId, _searchQuery.value).collect { medicamentsList ->
                    _medicamentsOfSelectedPharmacie.value = medicamentsList
                }
            }
        }
    }

    fun searchMedicamentsInPharmacie(query: String) {
        _searchQuery.value = query
        _selectedPharmacie.value?.let { pharmacie ->
            loadMedicamentsOfPharmacie(pharmacie.id)
        }
    }

    fun clearSelection() {
        _selectedPharmacie.value = null
        _medicamentsOfSelectedPharmacie.value = emptyList()
        _searchQuery.value = ""
    }
}

class PharmacieViewModelFactory(
    private val pharmacieRepository: PharmacieRepository,
    private val medicamentRepository: MedicamentRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PharmacieViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PharmacieViewModel(pharmacieRepository, medicamentRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

