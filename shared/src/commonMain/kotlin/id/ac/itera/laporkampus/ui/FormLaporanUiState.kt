package id.ac.itera.laporkampus.ui

import id.ac.itera.laporkampus.model.Laporan

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val fotoBytes: ByteArray? = null,
    val izinKameraDitolak: Boolean = false,
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val bisaKirim: Boolean
        get() = judul.isNotBlank() &&
                lokasi.isNotBlank() && !sedangMengirim
}

fun FormLaporanUiState.keLaporan() =
    Laporan(0, judul, lokasi, null)