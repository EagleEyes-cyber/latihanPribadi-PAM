package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: SumberLaporanOffline,
    private val db: LaporKampusDb
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    init {
        val q = db.drafQueries
        q.ambilDraf().executeAsOneOrNull()?.let { d ->
            _uiState.update { it.copy(judul = d.judul, lokasi = d.lokasi) }
        }
        viewModelScope.launch {
            _uiState.debounce(500).collect { state ->
                if (state.pesan == null) {
                    q.simpanDraf(state.judul, state.lokasi)
                }
            }
        }
    }

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    fun lampirkanFoto(bytes: ByteArray?) {
        if (bytes != null) {
            _uiState.update { it.copy(fotoBytes = bytes, izinKameraDitolak = false) }
        } else {
            _uiState.update { it.copy(izinKameraDitolak = true) }
        }
    }
    fun kirim() {
        if (!_uiState.value.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }
            try {
                sumber.kirim(Laporan(0, _uiState.value.judul, _uiState.value.lokasi, null))
                db.drafQueries.hapusDraf()
                _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (_: Exception) {
                _uiState.update { it.copy(sedangMengirim = false) }
            }
        }
    }
}