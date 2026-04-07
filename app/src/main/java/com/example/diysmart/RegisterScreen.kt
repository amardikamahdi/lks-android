package com.example.diysmart

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun RegisterScreen(
    onNavigateBackToLogin: () -> Unit // Navigasi kembali ke Login
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val scrollState = rememberScrollState() // Agar layar bisa di-scroll jika inputnya banyak

    // State untuk Input Form
    var namaLengkap by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    // State untuk memantau proses loading (opsional tapi disarankan)
    var isLoading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(scrollState), // Tambahkan scroll
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Logo (Placeholder)
        Surface(
            modifier = Modifier.size(80.dp),
            shape = MaterialTheme.shapes.extraLarge,
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("LOGO", fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "DIY SMART", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)

        Spacer(modifier = Modifier.height(32.dp))

        // Judul & Subjudul
        Text(text = "Daftar", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.align(Alignment.Start))
        Text(text = "Silahkan isi Data Pribadi Anda", color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.align(Alignment.Start))

        Spacer(modifier = Modifier.height(24.dp))

        // Input Fields
        OutlinedTextField(
            value = namaLengkap,
            onValueChange = { namaLengkap = it },
            label = { Text("Nama Lengkap") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = alamat,
            onValueChange = { alamat = it },
            label = { Text("Alamat") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username*") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password*") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = { Text("Konfirmasi Password*") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Button Daftar
        Button(
            onClick = {
                // Poin 1: Validasi form tidak boleh kosong
                if (namaLengkap.isBlank() || alamat.isBlank() || username.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
                    Toast.makeText(context, "Semua field harus diisi!", Toast.LENGTH_SHORT).show()
                    return@Button // Hentikan proses jika kosong
                }

                // Poin 2: Validasi konfirmasi password
                if (password != confirmPassword) {
                    Toast.makeText(context, "Password dan Konfirmasi Password tidak cocok!", Toast.LENGTH_SHORT).show()
                    return@Button // Hentikan proses jika tidak cocok
                }

                // Jika validasi lulus, eksekusi proses pendaftaran (Simulasi API)
                isLoading = true
                coroutineScope.launch {
                    try {
                        // Simulasi jeda jaringan
                        delay(1000)

                        /* --- UNCOMMENT KODE DI BAWAH JIKA MENGGUNAKAN API ASLI ---
                        val request = RegisterRequest(namaLengkap, alamat, username, password)
                        val response = ApiClient.apiService.register(request)

                        if (response.isSuccessful) {
                            Toast.makeText(context, "Pendaftaran Berhasil! Silakan Login.", Toast.LENGTH_LONG).show()
                            onNavigateBackToLogin() // Pindah ke halaman login
                        } else {
                            Toast.makeText(context, "Pendaftaran Gagal: ${response.message()}", Toast.LENGTH_SHORT).show()
                        }
                        */

                        // Poin 3: Pesan tersimpan atau gagal (Kondisi Simulasi Berhasil)
                        Toast.makeText(context, "Pendaftaran Berhasil Disimulasikan! Silakan Login.", Toast.LENGTH_LONG).show()
                        onNavigateBackToLogin()

                    } catch (e: Exception) {
                        Toast.makeText(context, "Terjadi kesalahan jaringan", Toast.LENGTH_SHORT).show()
                    } finally {
                        isLoading = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            enabled = !isLoading // Nonaktifkan tombol saat loading
        ) {
            Text(if (isLoading) "Memproses..." else "DAFTAR", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Poin 4: Teks untuk kembali ke Login Activity
        Row {
            Text("Sudah punya akun? ")
            Text(
                text = "Login disini",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onNavigateBackToLogin() }
            )
        }
    }
}