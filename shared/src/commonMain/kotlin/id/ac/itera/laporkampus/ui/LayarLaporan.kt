package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

// Bagian 2 no. 1: susunan bisa diganti untuk percobaan spacedBy / SpaceBetween / Center
@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    susunan: Arrangement.Vertical = Arrangement.spacedBy(12.dp)
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = susunan
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)
        semua.take(3).forEach { KartuLaporan(it) }
    }
}

// Daftar panjang: hanya kartu yang terlihat yang dikomposisi
@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { laporan ->
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}

// Bagian 3 no. 3: pembanding, semua kartu langsung digambar
@Composable
fun DaftarColumnForEach(semua: List<Laporan>) {
    Column(
        modifier = Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        semua.forEach { KartuLaporan(it) }
    }
}

// Bagian 3 no. 2: hanya yang belum Selesai, terbaru di atas
@Composable
fun LayarUtama(semua: List<Laporan>) {
    val tampil = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Pertemuan 5 */ }) {
                Icon(Icons.Default.Add, contentDescription = "Buat Laporan")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text(
                "LaporKampus",
                fontSize = 28.sp,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp)
            )
            Text(
                "${tampil.size} laporan aktif",
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            DaftarLaporan(tampil, onPilih = { })
        }
    }
}

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit
) {
    val terbaru = semua.sortedByDescending { it.id }
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text(
                "LaporKampus",
                fontSize = 28.sp,
                modifier = Modifier.padding(16.dp)
            )
            DaftarLaporan(terbaru, onPilih = { bukaDetail(it.id) })
        }
    }
}