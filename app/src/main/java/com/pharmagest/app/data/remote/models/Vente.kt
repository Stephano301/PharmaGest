// data/remote/models/Vente.kt
package com.pharmagest.app.data.remote.models

data class Vente(
    val id: Int,
    val reference: String,
    val client: String?,
    val total: Double,
    val remise: Double,
    val statut: String,
    val created_at: String,
    val produits: List<VenteProduit>?
)

data class VenteProduit(
    val medicament_id: Int,
    val nom: String,
    val quantite: Int,
    val prix_unitaire: Double,
    val sous_total: Double
)