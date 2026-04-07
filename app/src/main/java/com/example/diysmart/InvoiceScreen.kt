package com.example.diysmart

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

@Composable
fun InvoiceScreen(
    cartDataJson: String, // Data pesanan yang dikirim dari MenuScreen
    onNavigateBackToMenu: () -> Unit
) {
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {

        Text("INVOICE", fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)
        Text("Tanggal: 14 Maret 2026") // Nanti bisa diganti dengan tanggal sistem saat ini

        Spacer(modifier = Modifier.height(24.dp))
        Divider()

        // Header Tabel
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Nama", modifier = Modifier.weight(2f), fontWeight = FontWeight.Bold)
            Text("Harga", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Text("Qty", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Text("Total", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
        }
        Divider()

        // Baris Item (Simulasi berdasarkan Dummy Data LKS)
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Fanta Orange", modifier = Modifier.weight(2f))
            Text("Rp 7.000", modifier = Modifier.weight(1f))
            Text("2", modifier = Modifier.weight(1f))
            Text("Rp 14.000", modifier = Modifier.weight(1f))
        }
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Oreo", modifier = Modifier.weight(2f))
            Text("Rp 5.000", modifier = Modifier.weight(1f))
            Text("1", modifier = Modifier.weight(1f))
            Text("Rp 5.000", modifier = Modifier.weight(1f))
        }

        Divider()

        // Total Keseluruhan
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp), horizontalArrangement = Arrangement.End) {
            Text("Total Bayar :  ", fontWeight = FontWeight.Bold)
            Text("Rp. 19.000,-", fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.primary)
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Tombol Save (Cetak PDF) [cite: 687]
        Button(
            onClick = { Toast.makeText(context, "Fitur Cetak PDF dieksekusi", Toast.LENGTH_SHORT).show() },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00A000))
        ) {
            Text("Save")
        }

        Spacer(modifier = Modifier.weight(1f)) // Dorong tombol Share & Selesai ke paling bawah

        // Tombol Share dan Selesai [cite: 688, 689]
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Button(
                onClick = { Toast.makeText(context, "Fitur Share Intent dieksekusi", Toast.LENGTH_SHORT).show() },
                modifier = Modifier.weight(1f).padding(end = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
            ) {
                Text("Share")
            }

            Button(
                onClick = onNavigateBackToMenu, //
                modifier = Modifier.weight(1f).padding(start = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
            ) {
                Text("Selesai")
            }
        }
    }
}