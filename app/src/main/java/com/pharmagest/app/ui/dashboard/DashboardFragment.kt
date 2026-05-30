package com.pharmagest.app.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.pharmagest.app.data.remote.models.DashboardStats
import com.pharmagest.app.databinding.FragmentDashboardBinding
import com.pharmagest.app.utils.SessionManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardViewModel by viewModels()
    private lateinit var sessionManager: SessionManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = SessionManager(requireContext())

        // Charger nom utilisateur
        lifecycleScope.launch {
            sessionManager.userName.collect { name ->
                binding.tvBonjour.text = "Bonjour, ${name ?: "Pharmacien"} 👋"
            }
        }

        // Charger les stats
        lifecycleScope.launch {
            val token = sessionManager.token.first() ?: return@launch
            viewModel.loadStats(token)
        }

        // Observer stats
        viewModel.stats.observe(viewLifecycleOwner) { stats ->
            updateUI(stats)
        }

        // Observer erreurs
        viewModel.error.observe(viewLifecycleOwner) { error ->
            Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateUI(stats: DashboardStats) {
        val formatter = NumberFormat.getNumberInstance(Locale.FRANCE)

        binding.tvTotalProduits.text    = stats.total_produits.toString()
        binding.tvTotalCategories.text  = stats.total_categories.toString()
        binding.tvStockFaible.text      = stats.stock_faible.toString()
        binding.tvPerimes.text          = stats.perimes.toString()
        binding.tvVentesAujourdhui.text = "${formatter.format(stats.ventes_aujourdhui)} FCFA"
        binding.tvBenefice.text         = "${formatter.format(stats.benefice_aujourdhui)} FCFA"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}