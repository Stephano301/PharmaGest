package com.pharmagest.app.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pharmagest.app.data.api.RetrofitClient
import com.pharmagest.app.data.remote.models.DashboardStats
import kotlinx.coroutines.launch

class DashboardViewModel : ViewModel() {

    private val _stats = MutableLiveData<DashboardStats>()
    val stats: LiveData<DashboardStats> = _stats

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun loadStats(token: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.instance.getDashboardStats("Bearer $token")
                if (response.isSuccessful && response.body() != null) {
                    // Je récupère le data dans le wrapper ApiResponse
                    _stats.value = response.body()?.data ?: return@launch
                } else {
                    _error.value = "Erreur chargement statistiques"
                }
            } catch (e: Exception) {
                _error.value = "Impossible de contacter le serveur"
            }
        }
    }
}