package com.pharmagest.app.ui.medicament

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pharmagest.app.data.api.RetrofitClient
import com.pharmagest.app.data.remote.models.Medicament
import kotlinx.coroutines.launch

class MedicamentViewModel : ViewModel() {

    private val _medicaments = MutableLiveData<List<Medicament>>()
    val medicaments: LiveData<List<Medicament>> = _medicaments

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    // Je charge la liste des médicaments depuis l'API
    fun loadMedicaments(token: String, search: String? = null) {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val response = RetrofitClient.instance.getMedicaments(
                    token = "Bearer $token",
                    search = search
                )
                if (response.isSuccessful) {
                    _medicaments.value = response.body()?.data ?: emptyList()
                } else {
                    _error.value = "Erreur ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = "Erreur réseau : ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    // Je supprime un médicament par son id
    fun deleteMedicament(token: String, id: Int) {
        viewModelScope.launch {
            try {
                RetrofitClient.instance.deleteMedicament("Bearer $token", id)
                // Recharger la liste après suppression
                loadMedicaments(token)
            } catch (e: Exception) {
                _error.value = "Erreur suppression : ${e.message}"
            }
        }
    }
}