package com.sina.qnote.model

import kotlinx.serialization.Serializable

@Serializable
data class AuthResponse(
    val userId: String,
    val accessToken: String,
    val refreshToken: String,
    val email: String
)