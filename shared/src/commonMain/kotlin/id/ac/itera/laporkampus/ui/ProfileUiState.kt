package id.ac.itera.laporkampus.ui

data class ProfileUiState(
    val nama: String = "Jova Pratama Nihanda",
    val bio: String = "NIM: 124140019 - Teknik Informatika ITERA",
    val isEditing: Boolean = false,
    val isDarkMode: Boolean = false
) {
    val bisaSimpan: Boolean
        get() = nama.isNotBlank() && bio.isNotBlank()
}