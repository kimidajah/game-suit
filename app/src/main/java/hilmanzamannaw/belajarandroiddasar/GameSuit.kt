package hilmanzamannaw.belajarandroiddasar

import kotlin.random.Random

/**
 * Class utama untuk mengelola logika permainan Batu Gunting Kertas
 */
class GameSuit {

    enum class Pilihan {
        BATU, GUNTING, KERTAS
    }

    enum class Hasil {
        MENANG, KALAH, SERI
    }

    /**
     * Fungsi untuk menentukan hasil permainan berdasarkan pilihan player dan komputer.
     * @param playerChoice pilihan pemain (BATU / GUNTING / KERTAS)
     * @param computerChoice pilihan komputer (BATU / GUNTING / KERTAS)
     * @return Hasil (MENANG / KALAH / SERI)
     */
    fun tentukanPemenang(playerChoice: Pilihan, computerChoice: Pilihan): Hasil {
        return if (playerChoice == computerChoice) {
            Hasil.SERI
        } else {
            when (playerChoice) {
                Pilihan.BATU -> if (computerChoice == Pilihan.GUNTING) Hasil.MENANG else Hasil.KALAH
                Pilihan.GUNTING -> if (computerChoice == Pilihan.KERTAS) Hasil.MENANG else Hasil.KALAH
                Pilihan.KERTAS -> if (computerChoice == Pilihan.BATU) Hasil.MENANG else Hasil.KALAH
            }
        }
    }

    /**
     * Fungsi untuk menghasilkan pilihan acak dari komputer.
     * @return salah satu dari enum Pilihan
     */
    fun pilihanKomputer(): Pilihan {
        val nilaiAcak = Random.nextInt(3)
        return Pilihan.values()[nilaiAcak]
    }

    /**
     * Fungsi utama untuk menjalankan satu ronde permainan.
     * Mengembalikan hasil dalam bentuk string yang bisa ditampilkan di UI.
     */
    fun mainkan(playerChoice: Pilihan): String {
        val computerChoice = pilihanKomputer()
        val hasil = tentukanPemenang(playerChoice, computerChoice)
        return "Kamu memilih: $playerChoice\nKomputer memilih: $computerChoice\nHasil: $hasil"
    }
}
