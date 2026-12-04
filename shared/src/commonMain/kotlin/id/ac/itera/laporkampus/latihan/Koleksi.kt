package id.ac.itera.laporkampus.latihan

import id.ac.itera.laporkampus.model.StatusLaporan
import id.ac.itera.laporkampus.ui.Produk
import id.ac.itera.laporkampus.ui.daftarLaporanContoh
import id.ac.itera.laporkampus.ui.daftarProdukContoh

// Bagian 3 no. 4: fungsi yang menerima lambda (Int) -> Unit
fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 1..kali) aksi(i)
}

// Bagian 4 no. 2 (Kotlin Dasar P4 Collections, handson1):
// nama produk di atas harga tertentu, termurah dulu
fun namaProdukDiAtas(produk: List<Produk>, batas: Int): List<String> =
    produk
        .filter { it.harga > batas }
        .sortedBy { it.harga }
        .map { it.nama }

fun demoUlangi() {
    ulangi(3) { println("Laporan ke-$it") }
    ulangi(5) { if (it % 2 == 1) println("Ganjil: $it") }
}

fun demoKoleksi() {
    // Bagian 3 no. 2
    val belumSelesai = daftarLaporanContoh
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }
    println("Belum selesai, terbaru di atas: ${belumSelesai.map { it.judul }}")

    // Bagian 4 no. 2
    println("Produk di atas Rp 80.000, termurah dulu: ${namaProdukDiAtas(daftarProdukContoh, 80_000)}")
}
