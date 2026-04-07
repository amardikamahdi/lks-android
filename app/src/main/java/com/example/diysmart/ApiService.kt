package com.example.diysmart

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {
    @POST("api/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("api/register")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    // GET: Mengambil daftar produk
    @GET("api/produk")
    suspend fun getProducts(): Response<List<Product>>

    // GET: Mengambil data profil (membutuhkan token yang disimpan saat login)
    @GET("api/profile")
    suspend fun getProfile(@Header("Authorization") token: String): Response<UserProfile>
}