package com.polman.oop.diagram2code

/**
 * Main ini contoh kerangka uji manual.
 * Setelah TODO diimplementasikan, uncomment baris-baris pengujian untuk
 * memverifikasi perilaku.
 */

fun main() {
    println("=== TEMPLATE OOP: Lengkapi TODO di kelas-kelas terlebih dahulu ===")

    // Studikasus 1
        val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
        val m2 = Member("M002", "Budi", MemberLevel.PLATINUM)
        val lib = Librarian("L001", "Sari", "LIB-777")
        println(m1.showInfo())
        println(m2.showInfo())
        println(lib.showInfo())

        m1.name = "  Ani Putri  "
        println("Nama m1: '${m1.name}'")

    // Studikasus 2

        println("\nFee REGULAR (0 hari): ${m1.calculateFee(3)}")
        println("Fee GOLD (1 hari): ${m2.calculateFee(3)}")
        println("Fee PLATINUM (3 hari): ${m2.calculateFee(3)}")
        println("Fee Librarian (10 hari): ${lib.calculateFee(3)}")

    // Studikasus 3

        val b1 = Book("\nB001", "Clean Code", "Robert C. Martin", 2008, 2)
        println(b1.info())
        println("loan(m1) = ${b1.loan(m1)} -> stok=${b1.available()}")
        println("loan(m2) = ${b1.loan(m2)} -> stok=${b1.available()}")
        println("loan(m1) (habis) = ${b1.loan(m1)} -> stok=${b1.available()}")
        b1.returnOne()

    // Studikasus 4

        println("\nSetelah returnOne -> stok=${b1.available()}")
        try {
            b1.returnOne() // Jika stok sudah penuh, seharusnya exception
        } catch (e: IllegalArgumentException) {
            println("OK: exception over-capacity -> ${e.message}")
        }

    // Studikasus 5

    println("\n=== LAPORAN RINGKAS ===")

    println("=== PERSONS ===")
    println(m1.showInfo())
    println(m2.showInfo())
    println(lib.showInfo())

    println("=== BOOKS ===")
    println(b1.info())

// BONUS OMG

    println("\n=== NEGATIVE TESTS ===")
    try {
        val invalidBook = Book("B002", "", "Unknown", 1300, 1)
    } catch (e: IllegalArgumentException) {
        println("OK: validasi tahun & title kosong tertangkap -> ${e.message}")
    }

    try {
        val invalidLibrarian = Librarian("L002", "Joko", "")
    } catch (e: IllegalArgumentException) {
        println("OK: validasi staffCode kosong tertangkap -> ${e.message}")
    }

    try {
        val b2 = Book("B003", "Test", "Penulis", 2000, 1)
        b2.returnOne() // langsung return tanpa dipinjam dulu
    } catch (e: IllegalArgumentException) {
        println("OK: proteksi over-capacity tertangkap -> ${e.message}")
    }

    
}

    // Contoh pengujian (UNCOMMENT setelah TODO selesai):

    // val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
    // val m2 = Member("M002", "Budi", MemberLevel.PLATINUM)
    // val lib = Librarian("L001", "Sari", "LIB-777")
    // println(m1.showInfo())
    // println(m2.showInfo())
    // println(lib.showInfo())
    //
    // m1.name = "  Ani Putri  "
    // println("Nama m1: '${m1.name}'")
    //
    // println("Fee REGULAR (3 hari): ${m1.calculateFee(3)}")
    // println("Fee PLATINUM (3 hari): ${m2.calculateFee(3)}")
    // println("Fee Librarian (3 hari): ${lib.calculateFee(3)}")
    //
    // val b1 = Book("B001", "Clean Code", "Robert C. Martin", 2008, 2)
    // println(b1.info())
    // println("loan(m1) = ${b1.loan(m1)} -> stok=${b1.available()}")
    // println("loan(m2) = ${b1.loan(m2)} -> stok=${b1.available()}")
    // println("loan(m1) (habis) = ${b1.loan(m1)} -> stok=${b1.available()}")
    // b1.returnOne()
    // println("Setelah returnOne -> stok=${b1.available()}")
    // try {
    //     b1.returnOne() // Jika stok sudah penuh, seharusnya exception
    // } catch (e: IllegalArgumentException) {
    //     println("OK: exception over-capacity -> ${e.message}")
    // }
