package id.ac.itera.laporkampus.latihan

import id.ac.itera.laporkampus.data.SumberLaporanPalsu
import id.ac.itera.laporkampus.data.ambilLaporan
import id.ac.itera.laporkampus.data.ambilRiwayat
import id.ac.itera.laporkampus.data.muatDetail
import id.ac.itera.laporkampus.data.pantauStatus
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.model.adaFoto
import id.ac.itera.laporkampus.model.label
import id.ac.itera.laporkampus.model.ringkas
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlin.time.measureTime

/** Bagian 1: model data (tebak dulu, lalu bandingkan dengan keluaran). */
fun demoBagian1() {
    val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
    val b = a.copy(status = StatusLaporan.Diproses("Pak Joko"))
    println(a == b)
    println(a.status.label())
    println(b.status.label())
    println(a.fotoUrl?.length ?: 0)

    println(a.ringkas())
    println("adaFoto a: ${a.adaFoto()}")
    println("adaFoto c: ${a.copy(fotoUrl = "https://contoh/foto.jpg").adaFoto()}")
    println(StatusLaporan.Ditolak("Bukan wewenang kampus").label())
}

/** Bagian 2: coroutines. ambilLaporan 1000 ms, ambilRiwayat 1500 ms. */
suspend fun demoBagian2() = coroutineScope {
    launch { println("Notifikasi terkirim") }

    val bersamaan = measureTime {
        val laporan = async { ambilLaporan(7) }
        val riwayat = async { ambilRiwayat(7) }
        println(laporan.await().judul)
        println(riwayat.await())
    }
    val berurutan = measureTime {
        ambilLaporan(7)
        ambilRiwayat(7)
    }
    println("Bersamaan: ${bersamaan.inWholeMilliseconds} ms")
    println("Berurutan: ${berurutan.inWholeMilliseconds} ms")

    val satuBaris = measureTime {
        async { ambilLaporan(7) }.await()
        async { ambilRiwayat(7) }.await()
    }
    println("async{}.await() satu baris: ${satuBaris.inWholeMilliseconds} ms")

    println(muatDetail(7).ringkas())
}

/** Bagian 3: Flow. */
suspend fun demoBagian3() {
    val aliran = pantauStatus(7)

    val lama = measureTime {
        println("-- collect pertama")
        aliran.collect { println(it.label()) }
        println("-- collect kedua")
        aliran.collect { println(it.label()) }
    }
    println("Total collect dua kali: ${lama.inWholeMilliseconds} ms")

    pantauStatus(7)
        .filter { it !is StatusLaporan.Baru }
        .map { it.label() }
        .onEach { println("Log: $it") }
        .collect { println("Notifikasi: $it") }

    SumberLaporanPalsu().pantau(7).collect {
        println("${it?.ringkas()} -> ${it?.status?.label()}")
    }
}