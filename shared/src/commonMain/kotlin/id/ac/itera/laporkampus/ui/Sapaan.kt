package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp

// Bagian 1 no. 1
@Composable
fun SapaanPelapor(nama: String) {
    Text(
        text = "Halo, $nama",
        fontSize = 24.sp
    )
}

// Bagian 1 no. 3: satu Button, satu OutlinedButton, satu TextButton
@Composable
fun TombolAksi(
    onKirim: () -> Unit = {},
    onSimpan: () -> Unit = {},
    onBatal: () -> Unit = {}
) {
    Column {
        Button(onClick = onKirim) { Text("Kirim laporan") }
        OutlinedButton(onClick = onSimpan) { Text("Simpan draf") }
        TextButton(onClick = onBatal) { Text("Batal") }
    }
}
