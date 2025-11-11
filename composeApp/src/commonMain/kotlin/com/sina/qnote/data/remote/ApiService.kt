package com.sina.qnote.data.remote

import com.sina.qnote.model.AuthRequest
import com.sina.qnote.model.AuthResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode


expect val BASE_URL_EMULATOR: String
const val BASE_URL = "http://localhost:8080"

class ApiService(val client: HttpClient) {
    private val ACTIVE_URL = BASE_URL_EMULATOR
    private val LOGGIN_ENDPOINT = "$BASE_URL_EMULATOR/auth/login"
    private val SIGNUP_ENDPOINT = "$BASE_URL_EMULATOR/auth/signup"
    suspend fun login(request: AuthRequest): Result<AuthResponse> {
        return try {
            val response = client.post(urlString = LOGGIN_ENDPOINT) {
                setBody(request)
            }
            if (response.status == HttpStatusCode.OK) {
                Result.success(response.body() as AuthResponse)
            } else Result.failure(Exception("Failed"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signup(request: AuthRequest): Result<AuthResponse> {
        return try {
            val response = client.post(urlString = SIGNUP_ENDPOINT) {
                setBody(request)
            }
            if (response.status == HttpStatusCode.Created) {
                Result.success(response.body() as AuthResponse)
            } else Result.failure(Exception("Failed"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}


