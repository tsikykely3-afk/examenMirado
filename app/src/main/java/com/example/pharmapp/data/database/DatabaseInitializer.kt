package com.example.pharmapp.data.database

import android.content.Context
import com.example.pharmapp.data.model.Medicament
import com.example.pharmapp.data.model.Pharmacie
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

object DatabaseInitializer {
    fun initializeDatabase(context: Context) {
        val database = PharmappDatabase.getDatabase(context)
        val pharmacieDao = database.pharmacieDao()
        val medicamentDao = database.medicamentDao()

        CoroutineScope(Dispatchers.IO).launch {
            // Vérifier si les données existent déjà
            val existingPharmacies = pharmacieDao.getAllPharmacies().first()
            
            if (existingPharmacies.isEmpty()) {
                // Créer des pharmacies malgaches
                val pharmacies = listOf(
                    Pharmacie(
                        nom = "Pharmacie Centrale",
                        adresse = "Avenue de l'Indépendance",
                        telephone = "+261 20 22 123 45",
                        lieu = "Antananarivo",
                        horaireOuverture = "08:00",
                        horaireFermeture = "18:00"
                    ),
                    Pharmacie(
                        nom = "Pharmacie du Nord",
                        adresse = "Rue de la République",
                        telephone = "+261 20 22 234 56",
                        lieu = "Antananarivo",
                        horaireOuverture = "07:30",
                        horaireFermeture = "19:00"
                    ),
                    Pharmacie(
                        nom = "Pharmacie Santé Plus",
                        adresse = "Boulevard de l'Europe",
                        telephone = "+261 20 47 345 67",
                        lieu = "Antsirabe",
                        horaireOuverture = "08:00",
                        horaireFermeture = "18:30"
                    ),
                    Pharmacie(
                        nom = "Pharmacie de la Côte",
                        adresse = "Avenue de la Mer",
                        telephone = "+261 20 53 456 78",
                        lieu = "Toamasina",
                        horaireOuverture = "07:00",
                        horaireFermeture = "19:30"
                    ),
                    Pharmacie(
                        nom = "Pharmacie Mahajanga",
                        adresse = "Rue du Port",
                        telephone = "+261 20 62 567 89",
                        lieu = "Mahajanga",
                        horaireOuverture = "08:00",
                        horaireFermeture = "18:00"
                    ),
                    Pharmacie(
                        nom = "Pharmacie du Sud",
                        adresse = "Avenue de la Paix",
                        telephone = "+261 20 75 678 90",
                        lieu = "Fianarantsoa",
                        horaireOuverture = "08:30",
                        horaireFermeture = "17:30"
                    ),
                    Pharmacie(
                        nom = "Pharmacie Toliara",
                        adresse = "Boulevard de l'Océan",
                        telephone = "+261 20 94 789 01",
                        lieu = "Toliara",
                        horaireOuverture = "08:00",
                        horaireFermeture = "18:00"
                    ),
                    Pharmacie(
                        nom = "Pharmacie Diego",
                        adresse = "Rue de la Baie",
                        telephone = "+261 20 82 890 12",
                        lieu = "Antsiranana",
                        horaireOuverture = "07:30",
                        horaireFermeture = "18:30"
                    )
                )

                val pharmacieIds = pharmacies.map { pharmacie ->
                    pharmacieDao.insertPharmacie(pharmacie)
                }

                // Créer des médicaments pour chaque pharmacie
                val medicaments = mutableListOf<Medicament>()

                // Médicaments pour la première pharmacie (Antananarivo - Pharmacie Centrale)
                medicaments.addAll(listOf(
                    Medicament(
                        pharmacieId = pharmacieIds[0],
                        nom = "Paracétamol 500mg",
                        description = "Antalgique et antipyrétique",
                        prix = 2500.0,
                        quantite = 50,
                        categorie = "Antalgique",
                        fabricant = "PharmaMad"
                    ),
                    Medicament(
                        pharmacieId = pharmacieIds[0],
                        nom = "Amoxicilline 500mg",
                        description = "Antibiotique à large spectre",
                        prix = 3500.0,
                        quantite = 30,
                        categorie = "Antibiotique",
                        fabricant = "MedLab"
                    ),
                    Medicament(
                        pharmacieId = pharmacieIds[0],
                        nom = "Vitamine C 1000mg",
                        description = "Complément vitaminique",
                        prix = 4500.0,
                        quantite = 25,
                        categorie = "Vitamine",
                        fabricant = "HealthPlus"
                    )
                ))

                // Médicaments pour la deuxième pharmacie (Antananarivo - Pharmacie du Nord)
                medicaments.addAll(listOf(
                    Medicament(
                        pharmacieId = pharmacieIds[1],
                        nom = "Ibuprofène 400mg",
                        description = "Anti-inflammatoire non stéroïdien",
                        prix = 3000.0,
                        quantite = 40,
                        categorie = "Antalgique",
                        fabricant = "PharmaMad"
                    ),
                    Medicament(
                        pharmacieId = pharmacieIds[1],
                        nom = "Aspirine 100mg",
                        description = "Anticoagulant et antalgique",
                        prix = 2000.0,
                        quantite = 60,
                        categorie = "Antalgique",
                        fabricant = "MedLab"
                    ),
                    Medicament(
                        pharmacieId = pharmacieIds[1],
                        nom = "Ciprofloxacine 500mg",
                        description = "Antibiotique fluoroquinolone",
                        prix = 5500.0,
                        quantite = 20,
                        categorie = "Antibiotique",
                        fabricant = "HealthPlus"
                    )
                ))

                // Médicaments pour Antsirabe
                medicaments.addAll(listOf(
                    Medicament(
                        pharmacieId = pharmacieIds[2],
                        nom = "Oméprazole 20mg",
                        description = "Inhibiteur de la pompe à protons",
                        prix = 4000.0,
                        quantite = 35,
                        categorie = "Digestif",
                        fabricant = "PharmaMad"
                    ),
                    Medicament(
                        pharmacieId = pharmacieIds[2],
                        nom = "Doliprane 1000mg",
                        description = "Paracétamol à forte dose",
                        prix = 2800.0,
                        quantite = 45,
                        categorie = "Antalgique",
                        fabricant = "MedLab"
                    )
                ))

                // Médicaments pour Toamasina
                medicaments.addAll(listOf(
                    Medicament(
                        pharmacieId = pharmacieIds[3],
                        nom = "Quinine 300mg",
                        description = "Antipaludique",
                        prix = 5000.0,
                        quantite = 30,
                        categorie = "Antibiotique",
                        fabricant = "HealthPlus"
                    ),
                    Medicament(
                        pharmacieId = pharmacieIds[3],
                        nom = "Multivitamines",
                        description = "Complexe vitaminique complet",
                        prix = 6000.0,
                        quantite = 25,
                        categorie = "Vitamine",
                        fabricant = "PharmaMad"
                    )
                ))

                // Médicaments pour Mahajanga
                medicaments.addAll(listOf(
                    Medicament(
                        pharmacieId = pharmacieIds[4],
                        nom = "Loratadine 10mg",
                        description = "Antihistaminique",
                        prix = 3200.0,
                        quantite = 40,
                        categorie = "Autre",
                        fabricant = "MedLab"
                    ),
                    Medicament(
                        pharmacieId = pharmacieIds[4],
                        nom = "Métronidazole 500mg",
                        description = "Antibiotique et antiparasitaire",
                        prix = 3800.0,
                        quantite = 30,
                        categorie = "Antibiotique",
                        fabricant = "HealthPlus"
                    )
                ))

                // Médicaments pour Fianarantsoa
                medicaments.addAll(listOf(
                    Medicament(
                        pharmacieId = pharmacieIds[5],
                        nom = "Amlodipine 5mg",
                        description = "Antihypertenseur",
                        prix = 4500.0,
                        quantite = 35,
                        categorie = "Cardiovasculaire",
                        fabricant = "PharmaMad"
                    ),
                    Medicament(
                        pharmacieId = pharmacieIds[5],
                        nom = "Atorvastatine 20mg",
                        description = "Hypolipémiant",
                        prix = 7000.0,
                        quantite = 20,
                        categorie = "Cardiovasculaire",
                        fabricant = "MedLab"
                    )
                ))

                // Médicaments pour Toliara
                medicaments.addAll(listOf(
                    Medicament(
                        pharmacieId = pharmacieIds[6],
                        nom = "Hydrocortisone 1%",
                        description = "Corticoïde topique",
                        prix = 3500.0,
                        quantite = 30,
                        categorie = "Dermatologique",
                        fabricant = "HealthPlus"
                    ),
                    Medicament(
                        pharmacieId = pharmacieIds[6],
                        nom = "Bétadine",
                        description = "Antiseptique",
                        prix = 2500.0,
                        quantite = 50,
                        categorie = "Autre",
                        fabricant = "PharmaMad"
                    )
                ))

                // Médicaments pour Antsiranana
                medicaments.addAll(listOf(
                    Medicament(
                        pharmacieId = pharmacieIds[7],
                        nom = "Doxycycline 100mg",
                        description = "Antibiotique tétracycline",
                        prix = 4200.0,
                        quantite = 28,
                        categorie = "Antibiotique",
                        fabricant = "MedLab"
                    ),
                    Medicament(
                        pharmacieId = pharmacieIds[7],
                        nom = "Fer + Acide folique",
                        description = "Complément pour anémie",
                        prix = 4800.0,
                        quantite = 32,
                        categorie = "Vitamine",
                        fabricant = "HealthPlus"
                    )
                ))

                // Insérer tous les médicaments
                medicaments.forEach { medicament ->
                    medicamentDao.insertMedicament(medicament)
                }
            }
        }
    }
}

