package id.ac.itera.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import id.ac.itera.laporkampus.ui.LayarUtama
import id.ac.itera.laporkampus.ui.daftarLaporanContoh

@Composable
fun App() {
    MaterialTheme {
        LayarUtama(daftarLaporanContoh)
    }
}