package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.platform.rememberAmbilFoto

@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel,
    selesai: () -> Unit = {},
    terkirim: () -> Unit = selesai
) {
    val state by vm.uiState.collectAsState()
    val ambilFoto = rememberAmbilFoto { vm.lampirkanFoto(it) }

    LaunchedEffect(state.pesan) {
        if (state.pesan == "Laporan terkirim") {
            terkirim()
        }
    }

    Column(Modifier.padding(16.dp)) {
        TextButton(onClick = selesai) { Text("Kembali") }
        KolomTeks("Judul", state.judul, vm::ubahJudul)
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)

        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = ambilFoto) {
            Text(
                if (state.fotoBytes != null) "Ganti foto bukti (${state.fotoBytes!!.size / 1024} KB)"
                else "Ambil foto bukti"
            )
        }
        if (state.izinKameraDitolak) {
            Text(
                text = "Izin kamera tidak diberikan atau dibatalkan. Foto membantu petugas melihat kerusakan, namun laporan tetap dapat dikirim tanpa foto.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Spacer(Modifier.height(12.dp))
        Button(onClick = vm::kirim, enabled = state.bisaKirim) {
            Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
        }
        state.pesan?.let { Text(it) }
    }
}