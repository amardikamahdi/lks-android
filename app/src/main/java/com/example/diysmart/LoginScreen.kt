package com.example.diysmart

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    onNavigateToMenu: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    // State untuk Input User
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var keepMeLoggedIn by remember { mutableStateOf(false) } // Poin 3: Checkbox state [cite: 597]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Logo (Placeholder)
        Surface(
            modifier = Modifier.size(100.dp),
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

        // Judul & Subjudul [cite: 582, 583]
        Text(text = "Log In", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.align(Alignment.Start))
        Text(text = "Enter your email and password to Log In!", color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.align(Alignment.Start))

        Spacer(modifier = Modifier.height(24.dp))

        // Input Email [cite: 584, 585]
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email*") },
            placeholder = { Text("Input your email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Input Password [cite: 586, 587]
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password*") },
            placeholder = { Text("Min. 8 characters") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        // Poin 3: Checkbox Simpan Email dan Password [cite: 597]
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(
                checked = keepMeLoggedIn,
                onCheckedChange = { keepMeLoggedIn = it }
            )
            Text("Keep me logged in")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Button Login [cite: 589]
        Button(
            onClick = {
                // Poin 1: Pastikan field email dan password tidak kosong
                if (email.isBlank() || password.isBlank()) {
                    Toast.makeText(context, "Email dan Password tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                } else if (password.length < 8) {
                    Toast.makeText(context, "Password minimal 8 karakter", Toast.LENGTH_SHORT).show()
                } else {
                    // Poin 4: Navigasi jika berhasil
                    // Simulasi API Call:
                    coroutineScope.launch {
                        try {
                            // val response = ApiClient.apiService.login(LoginRequest(email, password))
                            // if (response.isSuccessful) {

                            // Jika keepMeLoggedIn == true, simpan token ke SharedPreferences di sini

                            Toast.makeText(context, "Login Berhasil", Toast.LENGTH_SHORT).show()
                            onNavigateToMenu()

                            // } else {
                            //    Toast.makeText(context, "Login Gagal: ${response.message()}", Toast.LENGTH_SHORT).show()
                            // }
                        } catch (e: Exception) {
                            // Poin 2: Tampilkan pesan jika terjadi error [cite: 596]
                            Toast.makeText(context, "Terjadi kesalahan jaringan", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp)
        ) {
            Text("LOGIN", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Poin 5: Button Daftar [cite: 590, 599]
        Row {
            Text("Belum punya akun? ")
            Text(
                text = "Daftar disini",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onNavigateToRegister() }
            )
        }
    }
}