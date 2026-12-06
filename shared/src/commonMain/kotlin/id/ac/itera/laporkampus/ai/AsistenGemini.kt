package id.ac.itera.laporkampus.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.json.Json

private const val GEMINI_MODEL = "gemini-3.5-flash-lite"
private const val URL_GEMINI =
    "https://generativelanguage.googleapis.com/v1beta/models/$GEMINI_MODEL:generateContent"

private val jsonGemini = Json {
    ignoreUnknownKeys = true
    isLenient = true
}

class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String
) : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> = runCatching {
        val kunciBersih = kunci.trim()
        require(kunciBersih.isNotBlank()) { "Kunci API Gemini belum diisi di local.properties" }

        val jawab: GeminiResponse = client.post(URL_GEMINI) {
            header("x-goog-api-key", kunciBersih)
            contentType(ContentType.Application.Json)
            setBody(permintaan(susunPrompt(isi)))
        }.body()

        val teks = jawab.candidates?.firstOrNull()
            ?.content?.parts?.firstOrNull()?.text
            ?: error("Gemini tidak memberi jawaban")

        jsonGemini.decodeFromString<SaranLaporan>(teks)
    }
}