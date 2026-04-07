package com.example.diysmart

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun ProfileScreen(
    onNavigateToMenu: () -> Unit,
    onNavigateToLogin: () -> Unit // Rute untuk Logout
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    // State untuk menyimpan data profil
    var userProfile by remember { mutableStateOf<UserProfile?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    // Simulasi Pengambilan Data dari API (Ganti dengan ApiService saat integrasi penuh)
    LaunchedEffect(Unit) {
        try {
            // Simulasi jeda jaringan
            delay(1000)

            // Dummy Data berdasarkan Wireframe LKS
            userProfile = UserProfile(
                id = 1,
                name = "John Smith",
                phone = "08565754765",
                address = "Jl HOS Cokroaminoto"
            )
            isLoading = false

            // CONTOH KODE ASLI JIKA MENGGUNAKAN API:
            /*
            val token = "Bearer TOKEN_DARI_SHARED_PREFERENCES"
            val response = ApiClient.apiService.getProfile(token)
            if (response.isSuccessful) {
                userProfile = response.body()
            } else {
                // Tampilkan pesan jika ada error sesuai instruksi LKS
                Toast.makeText(context, "Gagal memuat profil: ${response.message()}", Toast.LENGTH_SHORT).show()
            }
            */
        } catch (e: Exception) {
            // Tampilkan pesan jika ada error (Poin 2)
            Toast.makeText(context, "Terjadi kesalahan jaringan", Toast.LENGTH_SHORT).show()
            isLoading = false
        }
    }

    Scaffold(
        bottomBar = {
            // Bottom Navigation Bar
            BottomAppBar {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    TextButton(onClick = onNavigateToMenu) { Text("Produk") }
                    TextButton(onClick = { /* Stay here */ }) { Text("Profile", fontWeight = FontWeight.Bold) }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Judul Halaman
            Text(
                text = "Profile",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            )

            // Kartu Profil
            if (isLoading) {
                CircularProgressIndicator(modifier = Modifier.padding(32.dp))
            } else {
                userProfile?.let { profile ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFE3EAF5)) // Warna biru pudar mirip wireframe
                            .padding(24.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Avatar (Placeholder Icon)
                        Surface(
                            modifier = Modifier.size(80.dp),
                            shape = MaterialTheme.shapes.extraLarge, // Rounded Square
                            color = Color.LightGray
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Avatar",
                                modifier = Modifier.padding(16.dp),
                                tint = Color.DarkGray
                            )
                        }

                        Spacer(modifier = Modifier.width(24.dp))

                        // Teks Informasi Profil
                        Column {
                            Text(text = profile.name, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E3A8A))
                            Text(text = profile.phone, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                            Text(text = profile.address, fontSize = 14.sp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Tombol Logout (Poin 3)
            Button(
                onClick = {
                    // IMPLEMENTASI PENGHAPUSAN SESI:
                    // 1. Hapus token dari SharedPreferences/DataStore di sini
                    /*
                    val sharedPref = context.getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
                    sharedPref.edit().clear().apply()
                    */

                    Toast.makeText(context, "Berhasil Logout", Toast.LENGTH_SHORT).show()

                    // 2. Navigasi ke Login
                    onNavigateToLogin()
                },
                modifier = Modifier
                    .fillMaxWidth(0.6f) // Lebar tombol 60% dari layar
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFA00000)) // Merah gelap
            ) {
                Text("Logout", fontSize = 18.sp, color = Color.White)
            }
        }
    }
}