// data/remote/models/Medicament.kt
package com.pharmagest.app.data.remote.models

data class Medicament(
    val id: Int,
    val nom: String,
    val categorie: String?,
    val prix_achat: Double,
    val prix_vente: Double,
    val stock_actuel: Int,
    val stock_minimum: Int,
    val fournisseur: String?,
    val date_expiration: String?,
    val description: String?,
    val image: String?
)

data class MedicamentRequest(
    val nom: String,
    val categorie_id: Int,
    val prix_achat: Double,
    val prix_vente: Double,
    val stock_actuel: Int,
    val stock_minimum: Int,
    val fournisseur: String?,
    val date_expiration: String?,
    val description: String?
)