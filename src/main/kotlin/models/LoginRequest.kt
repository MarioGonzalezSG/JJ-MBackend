package com.example.models

// archivo nuevo: src/main/kotlin/models/LoginRequest.kt

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(val email: String, val password: String)