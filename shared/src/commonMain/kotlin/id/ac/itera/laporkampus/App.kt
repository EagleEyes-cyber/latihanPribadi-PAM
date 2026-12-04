package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.data.PenyimpananLaporan
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.LayarUtama

@Composable
fun App() = MaterialTheme {
    var diForm by remember { mutableStateOf(false) }
    val daftar by PenyimpananLaporan.daftar.collectAsState()

    Column {
        Button(
            onClick = { diForm = !diForm },
            modifier = Modifier.padding(16.dp)
        ) {
            Text(if (diForm) "Lihat daftar" else "Lapor")
        }
        if (diForm) {
            FormLaporanScreen()
        } else {
            LayarUtama(daftar)
        }
    }
}