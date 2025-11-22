package com.example.pharmapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    categories: List<String>,
    selectedCategorie: String?,
    onCategorieSelected: (String?) -> Unit
) {
    Column {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Rechercher un médicament...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Rechercher") },
            singleLine = true
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedCategorie == null,
                onClick = { onCategorieSelected(null) },
                label = { Text("Tous") }
            )
            categories.forEach { categorie ->
                FilterChip(
                    selected = selectedCategorie == categorie,
                    onClick = { 
                        onCategorieSelected(if (selectedCategorie == categorie) null else categorie)
                    },
                    label = { Text(categorie) }
                )
            }
        }
    }
}

