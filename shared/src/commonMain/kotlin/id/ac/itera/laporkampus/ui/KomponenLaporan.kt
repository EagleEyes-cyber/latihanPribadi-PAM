package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

// ---------- Bagian 2 ----------

// no. 2: Row + weight. Ikon hiasan, jadi contentDescription = null.
@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Place, contentDescription = null)
        Text(lokasi, modifier = Modifier.weight(1f))
        Text(waktu, color = Color.Gray)
    }
}

// no. 2 (tugas): lokasi weight(2f), waktu weight(1f)
@Composable
fun BarisLokasiBerbobot(lokasi: String, waktu: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Place, contentDescription = null)
        Text(lokasi, modifier = Modifier.weight(2f))
        Text(waktu, color = Color.Gray, modifier = Modifier.weight(1f))
    }
}

// no. 3: label status berbentuk pil
@Composable
fun LabelStatus(status: StatusLaporan, modifier: Modifier = Modifier) {
    val (teks, warna) = when (status) {
        StatusLaporan.Baru -> "Baru" to Color(0xFFE6E2D6)
        is StatusLaporan.Diproses -> "Diproses" to Color(0xFFF6EDCF)
        is StatusLaporan.Selesai -> "Selesai" to Color(0xFFDCEFD6)
        is StatusLaporan.Ditolak -> "Ditolak" to Color(0xFFF2D4D4)
    }
    Text(
        text = teks,
        fontSize = 12.sp,
        color = Color(0xFF1C1B1F),
        modifier = modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}

@Composable
fun FotoAtauKosong(fotoUrl: String?) {
    Box(
        modifier = Modifier.fillMaxSize().background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (fotoUrl == null) "Belum ada foto" else "Foto tersedia",
            color = Color.DarkGray
        )
    }
}

// no. 3: Box menumpuk anak. tukarUrutan = true untuk percobaan menukar urutan anak Box.
@Composable
fun FotoLaporan(laporan: Laporan, tukarUrutan: Boolean = false) {
    Box(
        modifier = Modifier.fillMaxWidth().height(160.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        if (!tukarUrutan) {
            FotoAtauKosong(laporan.fotoUrl)
            LabelStatus(laporan.status, Modifier.padding(8.dp))
        } else {
            LabelStatus(laporan.status, Modifier.padding(8.dp))
            FotoAtauKosong(laporan.fotoUrl)
        }
    }
}

// no. 4: urutan modifier
@Composable
fun ContohModifier() {
    val kuning = Color(0xFFFFE082)
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            "A: padding(16) lalu background",
            modifier = Modifier.padding(16.dp).background(kuning)
        )
        Text(
            "B: background lalu padding(16)",
            modifier = Modifier.background(kuning).padding(16.dp)
        )
        Text(
            "C: padding(16).background.padding(8)",
            modifier = Modifier.padding(16.dp).background(kuning).padding(8.dp)
        )
    }
}

// ---------- Bagian 3 ----------

// no. 1: parameter laporan (wajib), ringkas (bawaan false), onKlik (bawaan kosong)
@Composable
fun KartuLaporan(
    laporan: Laporan,
    ringkas: Boolean = false,
    onKlik: () -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onKlik() },
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(laporan.judul, fontWeight = FontWeight.Bold)
                if (!ringkas) Text(laporan.lokasi, color = Color.Gray)
            }
            LabelStatus(laporan.status)
        }
    }
}

// no. 1: tiga cara memakai KartuLaporan
@Composable
fun PemakaianKartu(laporan: Laporan = daftarLaporanContoh.first()) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KartuLaporan(laporan)                                              // cara 1: lengkap
        KartuLaporan(laporan, ringkas = true)                              // cara 2: ringkas
        KartuLaporan(laporan, onKlik = { println("Dipilih #${laporan.id}") }) // cara 3: ada aksi klik
    }
}
