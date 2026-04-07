package com.example.diysmart

data class LoginRequest(val email: String, val password: String)
data class LoginResponse(val token: String, val userId: Int) // Sesuaikan dengan response API Juri nantinya

// Data yang akan dikirim saat mendaftar
data class RegisterRequest(
    val namaLengkap: String,
    val alamat: String,
    val username: String, // Menggunakan username sesuai wireframe LKS
    val password: String
)

// Respons dari server setelah daftar berhasil
data class RegisterResponse(
    val message: String,
    val userId: Int // Contoh data kembalian
)

// Model Produk dari API
data class Product(
    val id: Int,
    val kodeBarang: String,
    val namaBarang: String,
    val hargaSatuan: Double,
    val image: String? // Opsional, karena di LKS menggunakan gambar
)

// Model Keranjang (Cart) untuk menyimpan status pesanan di memori
data class CartItem(
    val product: Product,
    var quantity: Int
)

// Model data Profil Pengguna
data class UserProfile(
    val id: Int,
    val name: String,
    val phone: String,
    val address: String
)