package com.example.pharmapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pharmapp.PharmappApplication
import com.example.pharmapp.data.model.Medicament
import com.example.pharmapp.ui.components.MedicamentCard
import com.example.pharmapp.ui.viewmodel.PharmacieViewModel
import com.example.pharmapp.ui.viewmodel.PharmacieViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PharmacieDetailScreen(
    pharmacieId: Long,
    onBackClick: () -> Unit,
    onMedicamentClick: (Long) -> Unit,
    viewModel: PharmacieViewModel = viewModel(
        factory = PharmacieViewModelFactory(
            (LocalContext.current.applicationContext as PharmappApplication).pharmacieRepository,
            (LocalContext.current.applicationContext as PharmappApplication).medicamentRepository
        )
    )
) {
    val selectedPharmacie by viewModel.selectedPharmacie.collectAsState()
    val medicaments by viewModel.medicamentsOfSelectedPharmacie.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    val pharmacieRepository = (LocalContext.current.applicationContext as PharmappApplication).pharmacieRepository

    LaunchedEffect(pharmacieId) {
        selectedPharmacie?.let {
            if (it.id != pharmacieId) {
                pharmacieRepository.getPharmacieById(pharmacieId)?.let { pharmacie ->
                    viewModel.selectPharmacie(pharmacie)
                }
            }
        } ?: run {
            pharmacieRepository.getPharmacieById(pharmacieId)?.let { pharmacie ->
                viewModel.selectPharmacie(pharmacie)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(selectedPharmacie?.nom ?: "Pharmacie") },
                navigationIcon = {
                    IconButton(onClick = {
                        viewModel.clearSelection()
                        onBackClick()
                    }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        if (selectedPharmacie == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                // Informations de la pharmacie
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = selectedPharmacie!!.nom,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Lieu",
                                tint = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = selectedPharmacie!!.lieu,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                Text(
                                    text = selectedPharmacie!!.adresse,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = "Téléphone",
                                tint = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = selectedPharmacie!!.telephone,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Text(
                            text = "Horaires: ${selectedPharmacie!!.horaireOuverture} - ${selectedPharmacie!!.horaireFermeture}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }

                // Barre de recherche pour les médicaments
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.searchMedicamentsInPharmacie(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    placeholder = { Text("Rechercher un médicament...") },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = "Rechercher")
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Liste des médicaments
                if (medicaments.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = if (searchQuery.isNotBlank())
                                "Aucun médicament trouvé"
                            else
                                "Aucun médicament disponible dans cette pharmacie",
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(medicaments) { medicament ->
                            MedicamentCard(
                                medicament = medicament,
                                onClick = { onMedicamentClick(medicament.id) },
                                onEditClick = null,
                                onDeleteClick = null
                            )
                        }
                    }
                }
            }
        }
    }
}
