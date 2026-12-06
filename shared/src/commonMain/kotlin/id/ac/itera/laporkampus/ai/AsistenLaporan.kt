package id.ac.itera.laporkampus.ai

import kotlinx.coroutines.delay

interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}

class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> = runCatching {
        delay(1000)
        SaranLaporan(
            kategori = "AC",
            gedung = "GKU 1",
            urgensi = "Sedang",
            alasan = "data palsu"
        )
    }
}

class AsistenGagal(
    private val pesan: String = "Koneksi ke layanan AI terputus"
) : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> =
        Result.failure(IllegalStateException(pesan))
}