package com.example.pharmapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.pharmapp.data.model.Medicament
import com.example.pharmapp.data.repository.MedicamentRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MedicamentViewModel(private val repository: MedicamentRepository) : ViewModel() {
    private val _medicaments = MutableStateFlow<List<Medicament>>(emptyList())
    val medicaments: StateFlow<List<Medicament>> = _medicaments.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategorie = MutableStateFlow<String?>(null)
    val selectedCategorie: StateFlow<String?> = _selectedCategorie.asStateFlow()

    val categories = listOf("Antibiotique", "Antalgique", "Vitamine", "Cardiovasculaire", "Digestif", "Dermatologique", "Autre")

    init {
        loadMedicaments()
    }

    private var currentJob: Job? = null

    private fun loadMedicaments() {
        currentJob?.cancel()
        currentJob = viewModelScope.launch {
            repository.getAllMedicaments().collect { medicamentsList ->
                _medicaments.value = medicamentsList
            }
        }
    }

    fun searchMedicaments(query: String) {
        _searchQuery.value = query
        currentJob?.cancel()
        currentJob = viewModelScope.launch {
            if (query.isBlank() && _selectedCategorie.value == null) {
                repository.getAllMedicaments().collect { medicamentsList ->
                    _medicaments.value = medicamentsList
                }
            } else if (query.isBlank() && _selectedCategorie.value != null) {
                repository.getMedicamentsByCategorie(_selectedCategorie.value!!).collect { medicamentsList ->
                    _medicaments.value = medicamentsList
                }
            } else if (query.isNotBlank() && _selectedCategorie.value == null) {
                repository.searchMedicaments(query).collect { medicamentsList ->
                    _medicaments.value = medicamentsList
                }
            } else {
                // Recherche avec filtre de catégorie
                repository.searchMedicaments(query).collect { medicamentsList ->
                    _medicaments.value = medicamentsList.filter { it.categorie == _selectedCategorie.value }
                }
            }
        }
    }

    fun filterByCategorie(categorie: String?) {
        _selectedCategorie.value = categorie
        currentJob?.cancel()
        currentJob = viewModelScope.launch {
            val query = _searchQuery.value
            if (categorie == null && query.isBlank()) {
                repository.getAllMedicaments().collect { medicamentsList ->
                    _medicaments.value = medicamentsList
                }
            } else if (categorie == null && query.isNotBlank()) {
                repository.searchMedicaments(query).collect { medicamentsList ->
                    _medicaments.value = medicamentsList
                }
            } else if (categorie != null && query.isBlank()) {
                repository.getMedicamentsByCategorie(categorie).collect { medicamentsList ->
                    _medicaments.value = medicamentsList
                }
            } else {
                repository.searchMedicaments(query).collect { medicamentsList ->
                    _medicaments.value = medicamentsList.filter { it.categorie == categorie }
                }
            }
        }
    }

    fun insertMedicament(medicament: Medicament) {
        viewModelScope.launch {
            repository.insertMedicament(medicament)
        }
    }

    fun updateMedicament(medicament: Medicament) {
        viewModelScope.launch {
            repository.updateMedicament(medicament)
        }
    }

    fun deleteMedicament(medicament: Medicament) {
        viewModelScope.launch {
            repository.deleteMedicament(medicament)
        }
    }

    fun getMedicamentById(id: Long, onResult: (Medicament?) -> Unit) {
        viewModelScope.launch {
            val medicament = repository.getMedicamentById(id)
            onResult(medicament)
        }
    }
}

class MedicamentViewModelFactory(private val repository: MedicamentRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MedicamentViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MedicamentViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

