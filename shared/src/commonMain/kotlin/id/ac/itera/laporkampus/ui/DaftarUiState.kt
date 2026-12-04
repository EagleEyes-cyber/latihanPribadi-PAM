package id.ac.itera.laporkampus.ui

import id.ac.itera.laporkampus.model.Laporan

data class DaftarUiState(
    val laporan: List<Laporan> = emptyList(),
    val sedangMenyegarkan: Boolean = false,
    val pesan: String? = null
)