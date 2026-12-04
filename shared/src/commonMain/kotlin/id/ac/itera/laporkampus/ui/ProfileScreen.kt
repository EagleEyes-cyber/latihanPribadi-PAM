package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ProfileScreen(
    vm: ProfileViewModel = viewModel { ProfileViewModel() }
) {
    val state by vm.uiState.collectAsState()

    MaterialTheme(
        colorScheme = if (state.isDarkMode) darkColorScheme() else lightColorScheme()
    ) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Dark Mode")
                    Switch(
                        checked = state.isDarkMode,
                        onCheckedChange = vm::toggleDarkMode
                    )
                }

                if (state.isEditing) {
                    KolomTeks("Nama", state.nama, vm::ubahNama)
                    KolomTeks("Bio", state.bio, vm::ubahBio)
                    Button(
                        onClick = vm::simpanProfil,
                        enabled = state.bisaSimpan
                    ) {
                        Text("Simpan")
                    }
                } else {
                    ProfileCard(name = state.nama, bio = state.bio)
                    Button(onClick = vm::mulaiEdit) {
                        Text("Edit Profil")
                    }
                }
            }
        }
    }
}