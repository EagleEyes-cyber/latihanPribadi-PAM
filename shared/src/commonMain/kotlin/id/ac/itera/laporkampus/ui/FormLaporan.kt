package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FormLaporan() {
    var judul by rememberSaveable { mutableStateOf("") }
    var lokasi by rememberSaveable { mutableStateOf("") }
    var deskripsi by rememberSaveable { mutableStateOf("") }

    val galatJudul = if (judul.length in 1..2) "Minimal 3 huruf" else null

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KolomTeks("Judul", judul, { judul = it }, pesanGalat = galatJudul)
        KolomTeks("Lokasi", lokasi, { lokasi = it })
        KolomTeks("Deskripsi", deskripsi, { deskripsi = it })
        Text("Pratinjau: $judul di $lokasi ($deskripsi)")
        Button(onClick = {
            judul = ""
            lokasi = ""
            deskripsi = ""
        }) {
            Text("Kosongkan")
        }
    }
}