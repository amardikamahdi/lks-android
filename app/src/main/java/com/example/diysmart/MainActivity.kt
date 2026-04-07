package com.example.diysmart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DiySmartApp()
                }
            }
        }
    }
}

@Composable
fun DiySmartApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onNavigateToMenu = { navController.navigate("menu") },
                onNavigateToRegister = { navController.navigate("register") }
            )
        }
        composable("register") {
            RegisterScreen(
                // Tombol "Login disini" akan mengembalikan pengguna ke halaman Login
                // popUpTo("login") memastikan kita tidak menumpuk halaman login berulang kali
                onNavigateBackToLogin = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("menu") {
            MenuScreen(
                onNavigateToInvoice = { data -> navController.navigate("invoice/$data") },
                onNavigateToProfile = { navController.navigate("profile") } // Rute ke Profile
            )
        }
        composable("profile") {
            ProfileScreen(
                onNavigateToMenu = {
                    // PopUpTo mencegah penumpukan layar menu secara terus menerus
                    navController.navigate("menu") {
                        popUpTo("menu") { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    // PENGATURAN PENTING: Saat logout, bersihkan seluruh riwayat tumpukan halaman
                    navController.navigate("login") {
                        popUpTo(0) // Menghapus semua backstack navigasi
                    }
                }
            )
        }
    }
}