package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LayarAsisten() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Asisten AI, diisi di minggu 9")
    }
}

@Composable
fun LayarProfil() {
    Column(Modifier.fillMaxSize()) {
        Text("Profil dan pengaturan", modifier = Modifier.padding(start = 16.dp, top = 16.dp))
        ProfileScreen()
    }
}