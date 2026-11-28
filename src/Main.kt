fun main() {
    println("=== TP6 Mini Project ===")
    println("Agenda Tugas Siswa")
    println("Program Kotlin Console")
    println("Versi 1.1 - Pembaruan program")
    println()

    println("=== MENU UTAMA ===")
    println("1. Mulai")
    println("2. Tentang Aplikasi")
    println("0. Keluar")
    print("Pilih menu: ")

    val pilihan = readln()

    when (pilihan) {
        "1" -> println("Menu Agenda Tugas Siswa dibuka.")
        "2" -> println("Aplikasi Agenda Tugas Siswa dibuat untuk praktikum TP6.")
        "0" -> println("Terima kasih telah menggunakan aplikasi.")
        else -> println("Pilihan tidak valid.")
    }
}