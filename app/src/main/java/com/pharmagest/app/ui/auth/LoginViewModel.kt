package com.pharmagest.app.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pharmagest.app.data.api.RetrofitClient
import com.pharmagest.app.data.remote.models.LoginRequest
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val _loginState = MutableLiveData<LoginState>()
    val loginState: LiveData<LoginState> = _loginState

    fun login(email: String, password: String) {

        if (email.isEmpty() || password.isEmpty()) {
            _loginState.value = LoginState.Error("Remplissez tous les champs")
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            _loginState.value = LoginState.Error("Email invalide")
            return
        }

        _loginState.value = LoginState.Loading

        viewModelScope.launch {
            try {
                val response = RetrofitClient.instance.login(
                    LoginRequest(email, password)
                )

                val body = response.body()

                if (response.isSuccessful && body != null) {
                    _loginState.value = LoginState.Success(
                        token = body.token ?: "",
                        name  = body.user?.name ?: "",
                        role  = body.user?.role ?: ""
                    )
                } else {
                    _loginState.value = LoginState.Error(
                        body?.message ?: "Email ou mot de passe incorrect"
                    )
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error(
                    "Impossible de contacter le serveur."
                )
            }
        }
    }
}

sealed class LoginState {
    object Loading : LoginState()
    data class Success(
        val token: String,
        val name: String,
        val role: String
    ) : LoginState()
    data class Error(val message: String) : LoginState()
}