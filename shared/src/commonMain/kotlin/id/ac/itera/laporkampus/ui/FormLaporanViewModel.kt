package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.PenyimpananLaporan
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>? = null
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    fun kirim() {
        if (!_uiState.value.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }
            try {
                if (sumber != null) {
                    sumber.kirim(Laporan(0, _uiState.value.judul, _uiState.value.lokasi, null))
                } else {
                    delay(800)
                    PenyimpananLaporan.tambah(_uiState.value.judul, _uiState.value.lokasi)
                }
                _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (_: Exception) {
                _uiState.update { it.copy(sedangMengirim = false) }
            }
        }
    }
}