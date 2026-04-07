package com.example.diysmart

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MenuScreen(
    onNavigateToInvoice: (String) -> Unit, // Menerima JSON string dari keranjang
    onNavigateToProfile: () -> Unit // Untuk Bottom Navigation
) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    // State Daftar Produk dari API
    var products by remember { mutableStateOf<List<Product>>(emptyList()) }

    // State Pencarian
    var searchQuery by remember { mutableStateOf("") }

    // State Keranjang Belanja (Map untuk menyimpan ID Produk -> Kuantitas)
    val cart = remember { mutableStateMapOf<Int, Int>() }

    // Dummy Load Data (Simulasi pengganti API untuk latihan)
    LaunchedEffect(Unit) {
        products = listOf(
            Product(1, "Fan01", "Fanta Orange", 7000.0, null),
            Product(2, "Fan02", "Fanta Strawberry", 7000.0, null),
            Product(3, "Oreo01", "Oreo", 5000.0, null),
            Product(4, "Spr01", "Sprite", 7000.0, null),
            Product(5, "Cc01", "Coca-cola", 7000.0, null)
        )
    }

    // Filter produk berdasarkan pencarian
    val filteredProducts = products.filter {
        it.namaBarang.contains(searchQuery, ignoreCase = true)
    }

    // Hitung Total Belanja secara otomatis (Reactive State)
    val totalBelanja = cart.entries.sumOf { (productId, qty) ->
        val product = products.find { it.id == productId }
        (product?.hargaSatuan ?: 0.0) * qty
    }

    Scaffold(
        bottomBar = {
            // Simulasi Bottom Navigation Bar untuk Produk dan Profile
            BottomAppBar {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    TextButton(onClick = { /* Stay here */ }) { Text("Produk", fontWeight = FontWeight.Bold) }
                    TextButton(onClick = onNavigateToProfile) { Text("Profile") }
                }
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp)) {

            // Kolom Pencarian
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Cari Item...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Daftar Produk
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(filteredProducts) { product ->
                    val currentQty = cart[product.id] ?: 0

                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                        Row(
                            modifier = Modifier.padding(16.dp).fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Info Produk
                            Column {
                                Text(product.namaBarang, fontWeight = FontWeight.Bold)
                                Text("Rp. ${product.hargaSatuan.toInt()},-")
                            }

                            // Kontrol Kuantitas (+ / -)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(onClick = {
                                    if (currentQty > 0) cart[product.id] = currentQty - 1
                                }) { Text("-", fontSize = 20.sp, fontWeight = FontWeight.Bold) }

                                Text(currentQty.toString(), modifier = Modifier.padding(horizontal = 8.dp))

                                IconButton(onClick = {
                                    cart[product.id] = currentQty + 1
                                }) { Text("+", fontSize = 20.sp, fontWeight = FontWeight.Bold) }
                            }
                        }
                    }
                }
            }

            // Bagian Bawah: Total & Tombol Bayar
            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Total Belanja : Rp. ${totalBelanja.toInt()},-",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(vertical = 16.dp)
                )

                Button(
                    onClick = {
                        // Validasi Checkout
                        if (totalBelanja == 0.0) {
                            Toast.makeText(context, "Pilih terlebih dahulu item", Toast.LENGTH_SHORT).show()
                        } else {
                            // Konversi Cart Map menjadi JSON string untuk dikirim ke halaman Invoice
                            // Catatan: Pada LKS, disarankan menggunakan Gson untuk serialize data
                            Toast.makeText(context, "Memproses pesanan...", Toast.LENGTH_SHORT).show()
                            onNavigateToInvoice("DUMMY_JSON_DATA")
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00A000)) // Hijau
                ) {
                    Text("Bayar Sekarang", fontSize = 16.sp)
                }
            }
        }
    }
}