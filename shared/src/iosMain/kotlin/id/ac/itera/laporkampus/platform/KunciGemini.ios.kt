package id.ac.itera.laporkampus.platform

import platform.Foundation.NSProcessInfo

actual fun kunciGemini(): String =
    NSProcessInfo.processInfo.environment["GEMINI_API_KEY"] as? String ?: ""