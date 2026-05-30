package com.pharmagest.app.data.remote.models

data class DashboardStats(
    val total_produits: Int = 0,
    val total_categories: Int = 0,
    val stock_faible: Int = 0,
    val perimes: Int = 0,
    val ventes_aujourdhui: Double = 0.0,
    val benefice_aujourdhui: Double = 0.0,
    val activite_recente: List<ActiviteRecente> = emptyList()
)

data class ActiviteRecente(
    val id: Int = 0,
    val reference: String = "",
    val montant: Double = 0.0,
    val type: String = "vente",
    val temps: String = ""
)