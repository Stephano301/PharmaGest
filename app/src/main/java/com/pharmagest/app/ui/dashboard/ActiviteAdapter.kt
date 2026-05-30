package com.pharmagest.app.ui.dashboard

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.pharmagest.app.data.remote.models.ActiviteRecente
import com.pharmagest.app.databinding.ItemActiviteBinding

class ActiviteAdapter : ListAdapter<ActiviteRecente, ActiviteAdapter.ViewHolder>(DiffCallback()) {

    inner class ViewHolder(private val binding: ItemActiviteBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ActiviteRecente) {
            binding.tvReference.text = item.reference
            binding.tvMontant.text   = "${item.montant} FCFA"
            binding.tvTemps.text     = item.temps
            binding.tvType.text      = if (item.type == "vente") "V" else "A"

            val bgColor   = if (item.type == "vente") "#E8F5E9" else "#FFF3E0"
            val textColor = if (item.type == "vente") "#2E7D32" else "#F57C00"
            binding.tvType.setBackgroundColor(Color.parseColor(bgColor))
            binding.tvType.setTextColor(Color.parseColor(textColor))
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemActiviteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<ActiviteRecente>() {
        override fun areItemsTheSame(a: ActiviteRecente, b: ActiviteRecente) = a.reference == b.reference
        override fun areContentsTheSame(a: ActiviteRecente, b: ActiviteRecente) = a == b
    }
}