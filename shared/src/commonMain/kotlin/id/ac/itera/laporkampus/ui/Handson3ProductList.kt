package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class Produk(val nama: String, val harga: Int, val warna: Color)

// 100000 -> "Rp 100.000"
fun Int.rupiah(): String = "Rp " + toString().reversed().chunked(3).joinToString(".").reversed()

val daftarProdukContoh = listOf(
    Produk("Produk 1", 100_000, Color(0xFF90CAF9)),
    Produk("Produk 2", 250_000, Color(0xFFA5D6A7)),
    Produk("Produk 3", 75_000, Color(0xFFFFCC80))
)

// Hands-on 3: kartu berisi kotak warna, nama, dan harga
@Composable
fun ProdukItem(produk: Produk) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Row(modifier = Modifier.padding(8.dp)) {
            Box(modifier = Modifier.size(80.dp).background(produk.warna))
            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text(produk.nama)
                Text(produk.harga.rupiah(), color = Color.Gray)
            }
        }
    }
}

@Composable
fun Handson3Screen() {
    LazyColumn {
        items(daftarProdukContoh) { produk -> ProdukItem(produk) }
    }
}
