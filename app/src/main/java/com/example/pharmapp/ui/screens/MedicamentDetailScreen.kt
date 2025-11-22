package com.example.pharmapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pharmapp.data.model.Medicament
import com.example.pharmapp.ui.viewmodel.MedicamentViewModel
import com.example.pharmapp.ui.viewmodel.MedicamentViewModelFactory
import com.example.pharmapp.PharmappApplication

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MedicamentDetailScreen(
    medicamentId: Long,
    onBackClick: () -> Unit,
    onEditClick: (Long) -> Unit,
    viewModel: MedicamentViewModel = viewModel(
        factory = MedicamentViewModelFactory(
            (LocalContext.current.applicationContext as PharmappApplication).repository
        )
    )
) {
    var medicament by remember { mutableStateOf<Medicament?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(medicamentId) {
        viewModel.getMedicamentById(medicamentId) { med ->
            medicament = med
            isLoading = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Détails du médicament") },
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
        } else if (medicament == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text("Médicament non trouvé")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        DetailItem("Nom", medicament!!.nom)
                        Spacer(modifier = Modifier.height(16.dp))
                        DetailItem("Catégorie", medicament!!.categorie)
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        DetailItem("Description", medicament!!.description)
                        Spacer(modifier = Modifier.height(16.dp))
                        DetailItem("Prix", "${medicament!!.prix} Ar")
                        Spacer(modifier = Modifier.height(16.dp))
                        DetailItem("Quantité", "${medicament!!.quantite} unités")
                        medicament!!.dateExpiration?.let {
                            Spacer(modifier = Modifier.height(16.dp))
                            DetailItem("Date d'expiration", it)
                        }
                        medicament!!.fabricant?.let {
                            Spacer(modifier = Modifier.height(16.dp))
                            DetailItem("Fabricant", it)
                        }
                        medicament!!.codeBarre?.let {
                            Spacer(modifier = Modifier.height(16.dp))
                            DetailItem("Code-barres", it)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
    }
}
