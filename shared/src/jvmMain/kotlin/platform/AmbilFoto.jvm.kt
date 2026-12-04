package id.ac.itera.laporkampus.platform

import androidx.compose.runtime.Composable
import java.awt.FileDialog
import java.awt.Frame
import java.io.File

@Composable
actual fun rememberAmbilFoto(
    hasil: (ByteArray?) -> Unit
): () -> Unit {
    return {
        val dialog = FileDialog(null as Frame?, "Pilih Foto Bukti", FileDialog.LOAD).apply {
            file = "*.jpg;*.jpeg;*.png"
            isVisible = true
        }
        val dir = dialog.directory
        val fileName = dialog.file
        if (dir != null && fileName != null) {
            val file = File(dir, fileName)
            hasil(file.readBytes())
        } else {
            hasil(null)
        }
    }
}