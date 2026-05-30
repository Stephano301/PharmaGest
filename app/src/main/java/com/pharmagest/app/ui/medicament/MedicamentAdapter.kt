package com.pharmagest.app.ui.medicament

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.pharmagest.app.R
import com.pharmagest.app.data.remote.models.Medicament
import com.pharmagest.app.databinding.ItemMedicamentBinding

class MedicamentAdapter(
    private var medicaments: List<Medicament>,
    private val onItemClick: (Medicament) -> Unit,
    private val onDeleteClick: (Medicament) -> Unit
) : RecyclerView.Adapter<MedicamentAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemMedicamentBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMedicamentBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val medicament = medicaments[position]
        with(holder.binding) {

            tvNom.text = medicament.nom
            tvCategorie.text = medicament.categorie ?: "Sans catégorie"
            tvPrix.text = "${medicament.prix_vente.toInt()} FCFA"
            tvStock.text = "Stock: ${medicament.stock_actuel}"

            // Je colore le stock en rouge si critique
            if (medicament.stock_actuel <= medicament.stock_minimum) {
                tvStock.setTextColor(
                    ContextCompat.getColor(holder.itemView.context, android.R.color.holo_red_dark)
                )
            } else {
                tvStock.setTextColor(
                    ContextCompat.getColor(holder.itemView.context, android.R.color.darker_gray)
                )
            }

            root.setOnClickListener { onItemClick(medicament) }
            btnDelete.setOnClickListener { onDeleteClick(medicament) }
        }
    }

    override fun getItemCount() = medicaments.size

    // Je mets à jour la liste (recherche ou rechargement)
    fun updateList(newList: List<Medicament>) {
        medicaments = newList
        notifyDataSetChanged()
    }
}