package id.ac.itera.laporkampus.latihan

sealed class NetworkResult<out T> {
    data object Loading : NetworkResult<Nothing>()
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Error(val message: String) : NetworkResult<Nothing>()
}

fun <T> NetworkResult<T>.tampilkan(): String = when (this) {
    NetworkResult.Loading -> "Memuat..."
    is NetworkResult.Success -> "Berhasil: $data"
    is NetworkResult.Error -> "Gagal: $message"
}

fun demoNetworkResult() {
    val hasil: List<NetworkResult<String>> = listOf(
        NetworkResult.Loading,
        NetworkResult.Success("Proyektor mati, GKU 1 R201"),
        NetworkResult.Error("Server tidak merespons")
    )
    hasil.forEach { println(it.tampilkan()) }
}