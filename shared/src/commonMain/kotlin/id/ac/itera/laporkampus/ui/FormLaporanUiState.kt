package id.ac.itera.laporkampus.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val galatJudul: String?
        get() = if (judul.length in 1..2) "Minimal 3 huruf" else null

    val bisaKirim: Boolean
        get() = !sedangMengirim &&
                judul.trim().length >= 3 &&
                lokasi.isNotBlank()
}