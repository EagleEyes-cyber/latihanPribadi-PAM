package id.ac.itera.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.platform.kunciGeminiAndroid

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        kunciGeminiAndroid = getString(R.string.gemini_api_key)
        super.onCreate(savedInstanceState)

        setContent {
            App(DriverFactory(applicationContext))
        }
    }
}