package com.pharmagest.app.data.api

import com.pharmagest.app.data.remote.models.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // ── AUTH ──────────────────────────────────────────
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>

    @POST("auth/logout")
    suspend fun logout(@Header("Authorization") token: String): Response<Unit>

    // ── MEDICAMENTS ───────────────────────────────────
    @GET("medicaments")
    suspend fun getMedicaments(
        @Header("Authorization") token: String,
        @Query("search") search: String? = null
    ): Response<ApiResponse<List<Medicament>>>

    @GET("medicaments/{id}")
    suspend fun getMedicament(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiResponse<Medicament>>

    @POST("medicaments")
    suspend fun createMedicament(
        @Header("Authorization") token: String,
        @Body request: MedicamentRequest
    ): Response<ApiResponse<Medicament>>

    @PUT("medicaments/{id}")
    suspend fun updateMedicament(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: MedicamentRequest
    ): Response<ApiResponse<Medicament>>

    @DELETE("medicaments/{id}")
    suspend fun deleteMedicament(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<Unit>

    // ── CATEGORIES ────────────────────────────────────
    @GET("categories")
    suspend fun getCategories(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<Categorie>>>

    // ── VENTES ────────────────────────────────────────
    @GET("ventes")
    suspend fun getVentes(
        @Header("Authorization") token: String
    ): Response<ApiResponse<List<Vente>>>

    @GET("ventes/{id}")
    suspend fun getVente(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<ApiResponse<Vente>>

    @POST("ventes")
    suspend fun createVente(
        @Header("Authorization") token: String,
        @Body request: Map<String, Any>
    ): Response<ApiResponse<Vente>>

    // ── DASHBOARD ─────────────────────────────────────
    @GET("dashboard/stats")
    suspend fun getDashboardStats(
        @Header("Authorization") token: String
    ): Response<ApiResponse<DashboardStats>>
}