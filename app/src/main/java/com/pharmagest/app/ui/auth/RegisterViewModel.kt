package com.pharmagest.app.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pharmagest.app.data.api.RetrofitClient
import com.pharmagest.app.data.remote.models.RegisterRequest
import kotlinx.coroutines.launch

class RegisterViewModel : ViewModel() {

    private val _registerState = MutableLiveData<RegisterState>()
    val registerState: LiveData<RegisterState> = _registerState

    fun register(name: String, email: String, password: String, confirmPassword: String) {

        // Validation locale
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            _registerState.value = RegisterState.Error("Remplissez tous les champs")
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _registerState.value = RegisterState.Error("Email invalide")
            return
        }

        if (password.length < 6) {
            _registerState.value = RegisterState.Error("Mot de passe minimum 6 caractères")
            return
        }

        if (password != confirmPassword) {
            _registerState.value = RegisterState.Error("Les mots de passe ne correspondent pas")
            return
        }

        _registerState.value = RegisterState.Loading

        viewModelScope.launch {
            try {
                val response = RetrofitClient.instance.register(
                    RegisterRequest(
                        name = name,
                        email = email,
                        password = password,
                        password_confirmation = confirmPassword
                    )
                )

                val body = response.body()

                if (response.isSuccessful && body != null) {
                    _registerState.value = RegisterState.Success(
                        token = body.token ?: "",
                        name  = body.user?.name ?: "",
                        role  = body.user?.role ?: ""
                    )
                } else {
                    _registerState.value = RegisterState.Error(
                        body?.message ?: "Erreur lors de l'inscription"
                    )
                }
            } catch (e: Exception) {
                _registerState.value = RegisterState.Error(
                    "Impossible de contacter le serveur"
                )
            }
        }
    }
}

sealed class RegisterState {
    object Loading : RegisterState()
    data class Success(
        val token: String,
        val name: String,
        val role: String
    ) : RegisterState()
    data class Error(val message: String) : RegisterState()
}