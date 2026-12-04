package id.ac.itera.laporkampus.data

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.ui.daftarLaporanContoh
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(daftarLaporanContoh)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) = _daftar.update { lama ->
        val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
        lama + Laporan(
            id = idBaru,
            judul = judul,
            lokasi = lokasi,
            fotoUrl = null
        )
    }

    fun ubahStatus(id: Int, statusBaru: StatusLaporan) = _daftar.update { lama ->
        lama.map { item ->
            if (item.id == id) item.copy(status = statusBaru) else item
        }
    }

    fun siklusStatus(id: Int) = _daftar.update { lama ->
        lama.map { item ->
            if (item.id != id) item
            else {
                val berikutnya = when (item.status) {
                    StatusLaporan.Baru -> StatusLaporan.Diproses("Pak Joko")
                    is StatusLaporan.Diproses -> StatusLaporan.Selesai("Lampu proyektor diganti")
                    is StatusLaporan.Selesai -> StatusLaporan.Ditolak("Laporan duplikat")
                    is StatusLaporan.Ditolak -> StatusLaporan.Baru
                }
                item.copy(status = berikutnya)
            }
        }
    }
}