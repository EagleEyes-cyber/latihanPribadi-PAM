package id.ac.itera.laporkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.db.LaporanEntity
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

fun LaporanEntity.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai("")
        "Ditolak" -> StatusLaporan.Ditolak("")
        else -> StatusLaporan.Baru
    }
)

class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: LaporanApi
) {
    fun pantauSemua(): Flow<List<Laporan>> =
        db.laporanQueries.semua()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { daftar -> daftar.map { it.keLaporan() } }

    fun pantau(id: Int): Flow<Laporan?> =
        db.laporanQueries.byId(id.toLong())
            .asFlow()
            .mapToOneOrNull(Dispatchers.IO)
            .map { it?.keLaporan() }

    suspend fun segarkan() {
        val dariServer = api.semua()
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEach {
                db.laporanQueries.simpan(
                    id = it.id.toLong(),
                    judul = it.judul,
                    lokasi = it.lokasi,
                    status = it.status,
                    petugas = it.petugas
                )
            }
        }
    }

    suspend fun kirim(baru: Laporan): Laporan {
        val hasil = api.kirim(LaporanBaruDto(baru.judul, baru.lokasi)).keLaporan()
        db.laporanQueries.simpan(
            id = hasil.id.toLong(),
            judul = hasil.judul,
            lokasi = hasil.lokasi,
            status = "Baru",
            petugas = null
        )
        return hasil
    }
}