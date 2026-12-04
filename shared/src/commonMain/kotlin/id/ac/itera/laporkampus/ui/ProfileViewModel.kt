package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ProfileViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun ubahNama(teks: String) = _uiState.update { it.copy(nama = teks) }
    fun ubahBio(teks: String) = _uiState.update { it.copy(bio = teks) }
    fun toggleDarkMode(aktif: Boolean) = _uiState.update { it.copy(isDarkMode = aktif) }
    fun mulaiEdit() = _uiState.update { it.copy(isEditing = true) }
    fun simpanProfil() {
        if (!_uiState.value.bisaSimpan) return
        _uiState.update { it.copy(isEditing = false) }
    }
}