package com.example.models

// archivo nuevo: src/main/kotlin/models/LoginResponse.kt

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val success: Boolean,
    val message: String,
    val role: String? = null,
    val name: String? = null
)