package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.label
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
    data class TidakDitemukan(val id: Int) : DetailUiState
}

class DetailViewModel(id: Int, sumber: SumberLaporanOffline) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = sumber.pantau(id)
        .map { laporan ->
            if (laporan != null) DetailUiState.Ada(laporan)
            else DetailUiState.TidakDitemukan(id)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetailUiState.Memuat
        )
}


@Composable
fun LayarDetail(
    state: DetailUiState,
    kembali: () -> Unit,
    ubahStatusBerikutnya: ((Int) -> Unit)? = null
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = kembali) { Text("Kembali") }
        when (state) {
            DetailUiState.Memuat -> {
                CircularProgressIndicator()
                Text("Memuat...")
            }
            is DetailUiState.TidakDitemukan -> {
                Text(
                    "Laporan #${state.id} tidak ditemukan",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("Periksa kembali nomor laporan yang dipilih.", color = Color.Gray)
            }
            is DetailUiState.Ada -> {
                val laporan = state.laporan
                FotoLaporan(laporan)
                Text(laporan.judul, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Lokasi: ${laporan.lokasi}")
                Text("Nomor laporan: #${laporan.id}")
                Text("Status: ${laporan.status.label()}")
                if (ubahStatusBerikutnya != null) {
                    Button(onClick = { ubahStatusBerikutnya(laporan.id) }) {
                        Text("Ubah Status Laporan")
                    }
                }
            }
        }
    }
}