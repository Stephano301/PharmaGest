package com.pharmagest.app.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "pharmagest_prefs")

class SessionManager(private val context: Context) {

    companion object {
        val TOKEN_KEY    = stringPreferencesKey("auth_token")
        val USER_NAME_KEY  = stringPreferencesKey("user_name")
        val USER_EMAIL_KEY = stringPreferencesKey("user_email")
        val USER_ROLE_KEY  = stringPreferencesKey("user_role")
    }

    // Sauvegarder le token après login
    suspend fun saveToken(token: String) {
        context.dataStore.edit { prefs ->
            prefs[TOKEN_KEY] = token
        }
    }

    // Sauvegarder les infos utilisateur — name + role
    suspend fun saveUser(name: String, role: String) {
        context.dataStore.edit { prefs ->
            prefs[USER_NAME_KEY] = name
            prefs[USER_ROLE_KEY] = role
        }
    }

    // Lire le token (Flow réactif)
    val token: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[TOKEN_KEY]
    }

    // Lire le nom utilisateur
    val userName: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[USER_NAME_KEY]
    }

    // Lire le rôle
    val userRole: Flow<String?> = context.dataStore.data.map { prefs ->
        prefs[USER_ROLE_KEY]
    }

    // Lire le token une seule fois
    suspend fun getToken(): String? {
        return context.dataStore.data.map { prefs ->
            prefs[TOKEN_KEY]
        }.first()
    }

    // Vérifier si connecté — one-shot correct
    suspend fun isLoggedIn(): Boolean {
        return !getToken().isNullOrEmpty()
    }

    // Déconnexion — effacer tout
    suspend fun clearSession() {
        context.dataStore.edit { prefs ->
            prefs.clear()
        }
    }
}