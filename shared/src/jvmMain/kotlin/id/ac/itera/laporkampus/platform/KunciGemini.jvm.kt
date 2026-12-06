package id.ac.itera.laporkampus.platform

import java.io.File
import java.util.Properties

actual fun kunciGemini(): String {
    System.getenv("GEMINI_API_KEY")?.takeIf { it.isNotBlank() }?.let { return it }
    val fileLokal = File("local.properties").takeIf { it.exists() }
        ?: File("../local.properties").takeIf { it.exists() }
    if (fileLokal != null) {
        val props = Properties().apply { fileLokal.inputStream().use { load(it) } }
        return props.getProperty("GEMINI_API_KEY", "")
    }
    return ""
}