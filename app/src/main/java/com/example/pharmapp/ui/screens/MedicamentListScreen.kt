package com.example.pharmapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pharmapp.data.model.Medicament
import com.example.pharmapp.ui.components.MedicamentCard
import com.example.pharmapp.ui.components.SearchBar
import com.example.pharmapp.ui.viewmodel.MedicamentViewModel
import com.example.pharmapp.ui.viewmodel.MedicamentViewModelFactory
import com.example.pharmapp.PharmappApplication

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MedicamentListScreen(
    onMedicamentClick: (Long) -> Unit,
    onAddClick: () -> Unit,
    onEditClick: (Long) -> Unit,
    viewModel: MedicamentViewModel = viewModel(
        factory = MedicamentViewModelFactory(
            (LocalContext.current.applicationContext as PharmappApplication).repository
        )
    )
) {
    val medicaments by viewModel.medicaments.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategorie by viewModel.selectedCategorie.collectAsState()
    
    var showDeleteDialog by remember { mutableStateOf<Medicament?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pharmacie") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Ajouter")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            SearchBar(
                query = searchQuery,
                onQueryChange = { viewModel.searchMedicaments(it) },
                categories = viewModel.categories,
                selectedCategorie = selectedCategorie,
                onCategorieSelected = { viewModel.filterByCategorie(it) }
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (medicaments.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (searchQuery.isNotBlank()) 
                            "Aucun médicament trouvé" 
                        else 
                            "Aucun médicament enregistré\nAppuyez sur + pour ajouter",
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(medicaments) { medicament ->
                        MedicamentCard(
                            medicament = medicament,
                            onClick = { onMedicamentClick(medicament.id) },
                            onEditClick = { onEditClick(medicament.id) },
                            onDeleteClick = { showDeleteDialog = medicament }
                        )
                    }
                }
            }
        }
        
        // Dialog de confirmation de suppression
        showDeleteDialog?.let { medicament ->
            AlertDialog(
                onDismissRequest = { showDeleteDialog = null },
                title = { Text("Supprimer le médicament") },
                text = { Text("Êtes-vous sûr de vouloir supprimer \"${medicament.nom}\" ?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            viewModel.deleteMedicament(medicament)
                            showDeleteDialog = null
                        }
                    ) {
                        Text("Supprimer", color = MaterialTheme.colorScheme.error)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDeleteDialog = null }) {
                        Text("Annuler")
                    }
                }
            )
        }
    }
}

