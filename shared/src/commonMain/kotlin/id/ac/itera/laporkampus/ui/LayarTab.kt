package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.ai.SaranLaporan

@Composable
fun LayarAsisten(
    vm: AsistenViewModel,
    onPakaiSaran: (SaranLaporan) -> Unit = {}
) {
    val state by vm.ui.collectAsState()
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Asisten laporan", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Deskripsi kerusakan akan dikirim ke layanan AI untuk menyarankan kategori, gedung, dan urgensi. Jangan masukkan NIM, nomor HP, atau nama orang.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi keluhan fasilitas") },
            placeholder = { Text("Contoh: AC di GKU 1 R201 netes ke meja dosen") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = deskripsi.isNotBlank() && state !is AsistenUiState.Memuat,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state is AsistenUiState.Memuat) "Meminta saran..." else "Minta saran AI")
        }

        when (val s = state) {
            is AsistenUiState.Kosong -> {
                Text(
                    "Isi deskripsi kerusakan di atas, lalu tekan Minta saran AI.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            is AsistenUiState.Memuat -> {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                    Text("Sedang meminta saran AI...")
                }
            }

            is AsistenUiState.Saran -> {
                KartuSaranAi(
                    saranAwal = s.isi,
                    onPakai = { saranTerkoreksi ->
                        onPakaiSaran(saranTerkoreksi)
                        vm.abaikan()
                    },
                    onAbaikan = { vm.abaikan() }
                )
            }

            is AsistenUiState.Gagal -> {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = s.pesan,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                        OutlinedButton(onClick = { vm.minta(deskripsi) }) {
                            Text("Coba lagi")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun KartuSaranAi(
    saranAwal: SaranLaporan,
    onPakai: (SaranLaporan) -> Unit,
    onAbaikan: () -> Unit
) {
    var kategori by remember(saranAwal) { mutableStateOf(saranAwal.kategori) }
    var gedung by remember(saranAwal) { mutableStateOf(saranAwal.gedung) }
    var urgensi by remember(saranAwal) { mutableStateOf(saranAwal.urgensi) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "Saran AI",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            OutlinedTextField(
                value = kategori,
                onValueChange = { kategori = it },
                label = { Text("Kategori") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = gedung,
                onValueChange = { gedung = it },
                label = { Text("Gedung") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = urgensi,
                onValueChange = { urgensi = it },
                label = { Text("Urgensi") },
                modifier = Modifier.fillMaxWidth()
            )

            if (saranAwal.alasan.isNotBlank()) {
                Text(
                    text = "Alasan: ${saranAwal.alasan}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End)
            ) {
                OutlinedButton(onClick = onAbaikan) {
                    Text("Abaikan")
                }
                Button(
                    onClick = {
                        onPakai(
                            saranAwal.copy(
                                kategori = kategori,
                                gedung = gedung,
                                urgensi = urgensi
                            )
                        )
                    }
                ) {
                    Text("Pakai")
                }
            }
        }
    }
}

@Composable
fun LayarProfil() {
    Column(Modifier.fillMaxSize()) {
        Text("Profil dan pengaturan", modifier = Modifier.padding(start = 16.dp, top = 16.dp))
        ProfileScreen()
    }
}