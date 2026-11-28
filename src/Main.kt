fun main() {
    println("=== TP6 Mini Project ===")
    println("Agenda Tugas Siswa")
    println("Program Kotlin Console")
    println("Versi 1.1 - Pembaruan program")
    println()

    println("=== MENU UTAMA ===")
    println("1. Lihat daftar tugas")
    println("2. Tambah tugas")
    println("3. Cari tugas")
    println("4. Tandai tugas selesai")
    println("0. Keluar")
    print("Pilih menu: ")

    val pilihan = readln()

    when (pilihan) {
        "1" -> println("Menu daftar tugas dipilih.")
        "2" -> println("Menu tambah tugas dipilih.")
        "3" -> println("Menu pencarian tugas dipilih.")
        "4" -> println("Menu tandai tugas selesai dipilih.")
        "0" -> println("Terima kasih telah menggunakan Agenda Tugas Siswa.")
        else -> println("Pilihan tidak valid.")
    }
}