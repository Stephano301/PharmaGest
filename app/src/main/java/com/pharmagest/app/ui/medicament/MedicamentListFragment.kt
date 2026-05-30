package com.pharmagest.app.ui.medicament

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.pharmagest.app.MainActivity
import com.pharmagest.app.data.remote.models.Medicament
import com.pharmagest.app.databinding.FragmentMedicamentListBinding
import com.pharmagest.app.utils.SessionManager
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MedicamentListFragment : Fragment() {

    private var _binding: FragmentMedicamentListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MedicamentViewModel by viewModels()
    private lateinit var adapter: MedicamentAdapter
    private lateinit var sessionManager: SessionManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMedicamentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sessionManager = SessionManager(requireContext())

        setupRecyclerView()
        setupSearchView()
        observeViewModel()
        loadData()

        binding.fabAdd.setOnClickListener {
            (activity as? MainActivity)?.loadFragment(
                MedicamentDetailFragment.newInstance(null)
            )
        }
    }

    private fun setupRecyclerView() {
        adapter = MedicamentAdapter(
            medicaments = emptyList(),
            onItemClick = { medicament -> ouvrirDetail(medicament) },
            onDeleteClick = { medicament -> supprimerMedicament(medicament) }
        )
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun setupSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                rechercherMedicament(query)
                return true
            }
            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrEmpty()) loadData()
                return true
            }
        })
    }

    private fun observeViewModel() {
        viewModel.medicaments.observe(viewLifecycleOwner) { liste ->
            adapter.updateList(liste)
            binding.tvEmpty.visibility = if (liste.isEmpty()) View.VISIBLE else View.GONE
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { loading ->
            binding.progressBar.visibility = if (loading) View.VISIBLE else View.GONE
        }

        viewModel.error.observe(viewLifecycleOwner) { erreur ->
            erreur?.let {
                Toast.makeText(requireContext(), it, Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun loadData() {
        lifecycleScope.launch {
            val token = sessionManager.token.first() ?: ""
            viewModel.loadMedicaments(token)
        }
    }

    private fun rechercherMedicament(query: String?) {
        lifecycleScope.launch {
            val token = sessionManager.token.first() ?: ""
            viewModel.loadMedicaments(token, query)
        }
    }

    private fun ouvrirDetail(medicament: Medicament) {
        (activity as? MainActivity)?.loadFragment(
            MedicamentDetailFragment.newInstance(medicament)
        )
    }

    private fun supprimerMedicament(medicament: Medicament) {
        lifecycleScope.launch {
            val token = sessionManager.token.first() ?: ""
            viewModel.deleteMedicament(token, medicament.id)
            Toast.makeText(requireContext(),
                "${medicament.nom} supprimé", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}