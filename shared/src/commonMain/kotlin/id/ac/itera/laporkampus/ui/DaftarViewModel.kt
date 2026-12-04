package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.pesanUntuk
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.ui.DaftarUiState.Berhasil
import id.ac.itera.laporkampus.ui.DaftarUiState.Gagal
import id.ac.itera.laporkampus.ui.DaftarUiState.Kosong
import id.ac.itera.laporkampus.ui.DaftarUiState.Memuat
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class DaftarViewModel(
    private val sumber: Sumber<Laporan>
) : ViewModel() {
    private val _uiState = MutableStateFlow<DaftarUiState>(Memuat)
    val uiState = _uiState.asStateFlow()

    init { muat() }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = Memuat
            _uiState.value = try {
                val daftar = sumber.semua()
                if (daftar.isEmpty()) Kosong else Berhasil(daftar)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Gagal(pesanUntuk(e))
            }
        }
    }
}
