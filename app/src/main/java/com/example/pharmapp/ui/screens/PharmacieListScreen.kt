package com.example.pharmapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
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
import com.example.pharmapp.ui.components.PharmacieCard
import com.example.pharmapp.ui.viewmodel.PharmacieViewModel
import com.example.pharmapp.ui.viewmodel.PharmacieViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PharmacieListScreen(
    onPharmacieClick: (Long) -> Unit,
    viewModel: PharmacieViewModel = viewModel(
        factory = PharmacieViewModelFactory(
            (LocalContext.current.applicationContext as PharmappApplication).pharmacieRepository,
            (LocalContext.current.applicationContext as PharmappApplication).medicamentRepository
        )
    )
) {
    val pharmacies by viewModel.pharmacies.collectAsState()
    val pharmaciesWithMedicaments by viewModel.pharmaciesWithMedicaments.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedLieu by viewModel.selectedLieu.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pharmacies à Madagascar") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Barre de recherche
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.searchPharmacies(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Rechercher une pharmacie...") },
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

            // Filtre par lieu
            Text(
                text = "Filtrer par lieu:",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 10.dp)
            )
            
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedLieu == null,
                        onClick = { viewModel.filterByLieu(null) },
                        label = { Text("Tous") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
                items(viewModel.lieuxMalagasy.take(6)) { lieu ->
                    FilterChip(
                        selected = selectedLieu == lieu,
                        onClick = { viewModel.filterByLieu(lieu) },
                        label = { Text(lieu) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (pharmacies.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (searchQuery.isNotBlank() || selectedLieu != null)
                            "Aucune pharmacie trouvée"
                        else
                            "Aucune pharmacie disponible",
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(pharmacies) { pharmacie ->
                        val medicamentCount = pharmaciesWithMedicaments
                            .find { it.pharmacie.id == pharmacie.id }
                            ?.medicaments?.size ?: 0
                        
                        PharmacieCard(
                            pharmacie = pharmacie,
                            medicamentCount = medicamentCount,
                            onClick = { onPharmacieClick(pharmacie.id) }
                        )
                    }
                }
            }
        }
    }
}
