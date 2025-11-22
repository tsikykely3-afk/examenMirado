package com.example.pharmapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pharmapp.data.model.Medicament
import com.example.pharmapp.ui.viewmodel.MedicamentViewModel
import com.example.pharmapp.ui.viewmodel.MedicamentViewModelFactory
import com.example.pharmapp.PharmappApplication

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditMedicamentScreen(
    medicamentId: Long? = null,
    pharmacieId: Long? = null,
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit,
    viewModel: MedicamentViewModel = viewModel(
        factory = MedicamentViewModelFactory(
            (LocalContext.current.applicationContext as PharmappApplication).repository
        )
    )
) {
    var nom by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var prix by remember { mutableStateOf("") }
    var quantite by remember { mutableStateOf("") }
    var categorie by remember { mutableStateOf("") }
    var dateExpiration by remember { mutableStateOf("") }
    var fabricant by remember { mutableStateOf("") }
    var codeBarre by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var currentPharmacieId by remember { mutableStateOf<Long?>(pharmacieId) }

    val isEditMode = medicamentId != null

    LaunchedEffect(medicamentId) {
        if (isEditMode && medicamentId != null) {
            isLoading = true
            viewModel.getMedicamentById(medicamentId) { medicament ->
                medicament?.let {
                    currentPharmacieId = it.pharmacieId
                    nom = it.nom
                    description = it.description
                    prix = it.prix.toString()
                    quantite = it.quantite.toString()
                    categorie = it.categorie
                    dateExpiration = it.dateExpiration ?: ""
                    fabricant = it.fabricant ?: ""
                    codeBarre = it.codeBarre ?: ""
                }
                isLoading = false
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditMode) "Modifier le médicament" else "Nouveau médicament") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            BottomAppBar {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onBackClick) {
                        Text("Annuler")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val prixValue = prix.toDoubleOrNull() ?: 0.0
                            val quantiteValue = quantite.toIntOrNull() ?: 0
                            
                            val finalPharmacieId = currentPharmacieId ?: pharmacieId
                            
                            if (nom.isNotBlank() && prixValue > 0 && quantiteValue >= 0 && categorie.isNotBlank() && finalPharmacieId != null) {
                                val medicament = Medicament(
                                    id = medicamentId ?: 0L,
                                    pharmacieId = finalPharmacieId,
                                    nom = nom,
                                    description = description,
                                    prix = prixValue,
                                    quantite = quantiteValue,
                                    categorie = categorie,
                                    dateExpiration = dateExpiration.ifBlank { null },
                                    fabricant = fabricant.ifBlank { null },
                                    codeBarre = codeBarre.ifBlank { null }
                                )
                                
                                if (isEditMode) {
                                    viewModel.updateMedicament(medicament)
                                } else {
                                    viewModel.insertMedicament(medicament)
                                }
                                onSaveClick()
                            }
                        }
                    ) {
                        Text("Enregistrer")
                    }
                }
            }
        }
    ) { paddingValues ->
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                OutlinedTextField(
                    value = nom,
                    onValueChange = { nom = it },
                    label = { Text("Nom *") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = prix,
                        onValueChange = { prix = it },
                        label = { Text("Prix (Ar) *") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = quantite,
                        onValueChange = { quantite = it },
                        label = { Text("Quantité *") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                
                var expanded by remember { mutableStateOf(false) }
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    OutlinedTextField(
                        value = categorie,
                        onValueChange = { },
                        readOnly = true,
                        label = { Text("Catégorie *") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) }
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        viewModel.categories.forEach { cat ->
                            DropdownMenuItem(
                                text = { Text(cat) },
                                onClick = {
                                    categorie = cat
                                    expanded = false
                                }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                
                OutlinedTextField(
                    value = dateExpiration,
                    onValueChange = { dateExpiration = it },
                    label = { Text("Date d'expiration (JJ/MM/AAAA)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    placeholder = { Text("JJ/MM/AAAA") }
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                OutlinedTextField(
                    value = fabricant,
                    onValueChange = { fabricant = it },
                    label = { Text("Fabricant") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                OutlinedTextField(
                    value = codeBarre,
                    onValueChange = { codeBarre = it },
                    label = { Text("Code-barres") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
        }
    }
}

