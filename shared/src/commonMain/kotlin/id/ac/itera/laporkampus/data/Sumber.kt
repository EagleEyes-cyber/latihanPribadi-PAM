package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart

interface Sumber<T> {
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
}

class SumberLaporanPalsu : Sumber<Laporan?> {
    override suspend fun ambil(id: Int): Laporan? {
        delay(500)
        return PenyimpananLaporan.daftar.value.find { it.id == id }
    }

    override fun pantau(id: Int): Flow<Laporan?> =
        PenyimpananLaporan.daftar
            .map { daftar -> daftar.find { it.id == id } }
            .distinctUntilChanged()
            .onStart { delay(400) }
}