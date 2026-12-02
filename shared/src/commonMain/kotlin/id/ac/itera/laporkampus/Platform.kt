package id.ac.itera.laporkampus

expect fun namaPlatform(): String

fun sapaan(): String =
    "Halo, Jova Pratama Nihanda!\nNIM:124140019\nBerjalan di ${namaPlatform()}"