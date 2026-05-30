package com.pharmagest.app.ui.medicament

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.pharmagest.app.MainActivity
import com.pharmagest.app.data.api.RetrofitClient
import com.pharmagest.app.data.remote.models.Medicament
import com.pharmagest.app.data.remote.models.MedicamentRequest
import com.pharmagest.app.databinding.FragmentMedicamentDetailBinding
import com.pharmagest.app.utils.SessionManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MedicamentDetailFragment : Fragment() {

    private var _binding: FragmentMedicamentDetailBinding? = null
    private val binding get() = _binding!!
    private var medicament: Medicament? = null
    private lateinit var sessionManager: SessionManager

    companion object {
        fun newInstance(medicament: Medicament?): MedicamentDetailFragment {
            return MedicamentDetailFragment().apply {
                this.medicament = medicament
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMedicamentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sessionManager = SessionManager(requireContext())

        // Si médicament existant → remplir les champs
        medicament?.let {
            binding.etNom.setText(it.nom)
            binding.etPrixVente.setText(it.prix_vente.toString())
            binding.etPrixAchat.setText(it.prix_achat.toString())
            binding.etStock.setText(it.stock_actuel.toString())
            binding.etStockMin.setText(it.stock_minimum.toString())
            binding.etDescription.setText(it.description)
            binding.etDateExpiration.setText(it.date_expiration)
            binding.btnDelete.visibility = View.VISIBLE
        } ?: run {
            binding.btnDelete.visibility = View.GONE
        }

        binding.btnSave.setOnClickListener { sauvegarder() }
        binding.btnDelete.setOnClickListener { supprimer() }
        binding.btnBack.setOnClickListener {
            (activity as? MainActivity)?.loadFragment(MedicamentListFragment())
        }
    }

    private fun sauvegarder() {
        val nom = binding.etNom.text.toString().trim()
        val prixVente = binding.etPrixVente.text.toString().toDoubleOrNull()
        val prixAchat = binding.etPrixAchat.text.toString().toDoubleOrNull()
        val stock = binding.etStock.text.toString().toIntOrNull()
        val stockMin = binding.etStockMin.text.toString().toIntOrNull()

        if (nom.isEmpty() || prixVente == null || stock == null || stockMin == null) {
            Toast.makeText(requireContext(),
                "Remplissez les champs obligatoires", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            try {
                val token = "Bearer ${sessionManager.token.first() ?: ""}"
                val request = MedicamentRequest(
                    nom = nom,
                    categorie_id = 1,
                    prix_achat = prixAchat ?: 0.0,
                    prix_vente = prixVente,
                    stock_actuel = stock,
                    stock_minimum = stockMin,
                    fournisseur = null,
                    date_expiration = binding.etDateExpiration.text.toString().ifEmpty { null },
                    description = binding.etDescription.text.toString().ifEmpty { null }
                )

                val response = if (medicament == null) {
                    RetrofitClient.instance.createMedicament(token, request)
                } else {
                    RetrofitClient.instance.updateMedicament(token, medicament!!.id, request)
                }

                // Je vérifie success dans le body JSON
                if (response.isSuccessful && response.body()?.success == true) {
                    Toast.makeText(requireContext(), "Enregistré !", Toast.LENGTH_SHORT).show()
                    (activity as? MainActivity)?.loadFragment(MedicamentListFragment())
                } else {
                    Toast.makeText(requireContext(),
                        "Erreur ${response.code()}", Toast.LENGTH_SHORT).show()
                }

            } catch (e: Exception) {
                Toast.makeText(requireContext(),
                    "Erreur : ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun supprimer() {
        lifecycleScope.launch {
            try {
                val token = "Bearer ${sessionManager.token.first() ?: ""}"
                val response = RetrofitClient.instance.deleteMedicament(token, medicament!!.id)
                if (response.isSuccessful) {
                    Toast.makeText(requireContext(), "Supprimé !", Toast.LENGTH_SHORT).show()
                    (activity as? MainActivity)?.loadFragment(MedicamentListFragment())
                } else {
                    Toast.makeText(requireContext(),
                        "Erreur ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(),
                    "Erreur : ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}