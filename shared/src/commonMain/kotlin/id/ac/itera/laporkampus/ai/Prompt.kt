package id.ac.itera.laporkampus.ai

val GEDUNG = listOf("GKU 1", "GKU 2", "Labtek 1", "Labtek 2", "Labtek 3", "Aula", "Perpustakaan")
val KATEGORI = listOf("AC", "Listrik", "Air", "Kebersihan", "Bangunan", "Lainnya")
val URGENSI = listOf("Rendah", "Sedang", "Tinggi")

fun susunPrompt(deskripsi: String): String = buildString {
    appendLine("Kamu membantu admin fasilitas kampus ITERA.")
    appendLine("Gedung: " + GEDUNG.joinToString())
    appendLine("Kategori: " + KATEGORI.joinToString())
    appendLine("Urgensi Tinggi bila membahayakan orang atau merusak fasilitas secara aktif.")
    appendLine("Jawab hanya dengan JSON sesuai skema.")
    appendLine("Contoh: lampu R305 GKU 2 kedip berarti kategori Listrik, gedung GKU 2, urgensi Rendah.")
    append("Deskripsi pelapor: $deskripsi")
}