package com.pharmagest.app.data.remote.models

data class ApiResponse<T>(
    val success: Boolean,
    val data: T?,
    val message: String?
)