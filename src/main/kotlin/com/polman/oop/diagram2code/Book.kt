package com.polman.oop.diagram2code

/**
 * class Book : Loanable {
 * +id: String
 * +title: String
 * +author: String
 * +year: Int
 * +totalCount: Int
 * -availableCount: Int
 * +inStock(): Boolean
 * +loan(to: Member): Boolean
 * +returnOne(): void
 * +available(): Int
 * +info(): String
 * }
 *
 * Invarian:
 * - 0 <= availableCount <= totalCount
 * - year in [1400..2100]
 * - loan(): false jika stok habis
 * - returnOne(): tidak boleh melebihi totalCount (lempar exception)
 */
class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: Int,
    val totalCount: Int
) : Loanable {

    // Simpan stok tersedia saat ini (private), inisialisasi = totalCount
    private var availableCount: Int = totalCount

    init {
        require(id.isNotBlank()) {"id tidak boleh kosong"}
        require(title.isNotBlank()) {"title tidak boleh kosong"}
        require(author.isNotBlank()) { "author tidak boleh kosong" }
        require(year in 1400..2100) { "year harus antara 1400 hingga 2100" }
        require(totalCount >= 0) { "totalCount tidak boleh negatif" }
        availableCount = totalCount

        // - id/title/author non-blank
        // - year in 1400..2100
        // - totalCount >= 0
        // - set availableCount = totalCount

    }

    fun inStock(): Boolean {
        return availableCount > 0

    }

    override fun loan(to: Member): Boolean {
        return if (inStock()) {
            availableCount--
            require(availableCount >= 0) {"availableCount tidak boleh negatif"}
            true
        } else {
            false
        }

        // - jika inStock(): kurangi availableCount lalu return true
        // - jika tidak: return false (bukan exception)
        // - jaga invarian: tidak boleh turun < 0

    }

    fun returnOne() {
        if (availableCount >= totalCount) {
            throw IllegalArgumentException("Stok sudah penuh, tidak bisa ditambah lagi")
        }
        availableCount++
        require(availableCount <= totalCount) { "availableCount tidak boleh melebihi totalCount" }

        // - tambah availableCount
        // - jika sudah penuh (availableCount == totalCount) lalu dipaksa
        //   tambah -> lempar IllegalArgumentException
        // - jaga invarian: tidak boleh > totalCount

    }

    fun available(): Int {
        return availableCount
    }

    fun info(): String {
        return "Book[id=$id, title=$title, author=$author, year=$year, stock=$availableCount/$totalCount]"

    }
}