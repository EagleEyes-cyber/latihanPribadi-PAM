package id.ac.itera.laporkampus.ai

import kotlinx.serialization.Serializable

@Serializable
data class Part(val text: String)

@Serializable
data class Content(val parts: List<Part>)

@Serializable
data class Candidate(val content: Content? = null)

@Serializable
data class GeminiResponse(val candidates: List<Candidate>? = null)

@Serializable
data class GenerationConfig(
    val responseMimeType: String,
    val responseSchema: Skema
)

@Serializable
data class GeminiRequest(
    val contents: List<Content>,
    val generationConfig: GenerationConfig
)

fun permintaan(promptTeks: String): GeminiRequest = GeminiRequest(
    contents = listOf(Content(parts = listOf(Part(text = promptTeks)))),
    generationConfig = GenerationConfig(
        responseMimeType = "application/json",
        responseSchema = SKEMA_SARAN
    )
)