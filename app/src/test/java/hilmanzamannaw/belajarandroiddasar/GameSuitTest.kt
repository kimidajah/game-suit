package hilmanzamannaw.belajarandroiddasar

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class GameSuitTest {

    private lateinit var gameSuit: GameSuit

    @Before
    fun setUp() {
        gameSuit = GameSuit()
    }

    // --- TEST SERI ---
    @Test
    fun `test seri bila batu vs batu`() {
        val result = gameSuit.tentukanPemenang(
            GameSuit.Pilihan.BATU,
            GameSuit.Pilihan.BATU
        )
        assertEquals(GameSuit.Hasil.SERI, result)
    }

    @Test
    fun `test seri bila gunting vs gunting`() {
        val result = gameSuit.tentukanPemenang(
            GameSuit.Pilihan.GUNTING,
            GameSuit.Pilihan.GUNTING
        )
        assertEquals(GameSuit.Hasil.SERI, result)
    }

    @Test
    fun `test seri bila kertas vs kertas`() {
        val result = gameSuit.tentukanPemenang(
            GameSuit.Pilihan.KERTAS,
            GameSuit.Pilihan.KERTAS
        )
        assertEquals(GameSuit.Hasil.SERI, result)
    }

    // --- TEST MENANG ---
    @Test
    fun `test menang bila kertas kalahkan batu`() {
        val result = gameSuit.tentukanPemenang(
            GameSuit.Pilihan.KERTAS,
            GameSuit.Pilihan.BATU
        )
        assertEquals(GameSuit.Hasil.MENANG, result)
    }

    @Test
    fun `test menang bila gunting kalahkan kertas`() {
        val result = gameSuit.tentukanPemenang(
            GameSuit.Pilihan.GUNTING,
            GameSuit.Pilihan.KERTAS
        )
        assertEquals(GameSuit.Hasil.MENANG, result)
    }

    @Test
    fun `test menang bila batu kalahkan gunting`() {
        val result = gameSuit.tentukanPemenang(
            GameSuit.Pilihan.BATU,
            GameSuit.Pilihan.GUNTING
        )
        assertEquals(GameSuit.Hasil.MENANG, result)
    }

    // --- TEST KALAH ---
    @Test
    fun `test kalah bila gunting lawan batu`() {
        val result = gameSuit.tentukanPemenang(
            GameSuit.Pilihan.GUNTING,
            GameSuit.Pilihan.BATU
        )
        assertEquals(GameSuit.Hasil.KALAH, result)
    }

    @Test
    fun `test kalah bila batu lawan kertas`() {
        val result = gameSuit.tentukanPemenang(
            GameSuit.Pilihan.BATU,
            GameSuit.Pilihan.KERTAS
        )
        assertEquals(GameSuit.Hasil.KALAH, result)
    }

    @Test
    fun `test kalah bila kertas lawan gunting`() {
        val result = gameSuit.tentukanPemenang(
            GameSuit.Pilihan.KERTAS,
            GameSuit.Pilihan.GUNTING
        )
        assertEquals(GameSuit.Hasil.KALAH, result)
    }

    // --- TEST RANDOM KOMPUTER ---
    @Test
    fun `test pilihan komputer hanya keluarkan tiga pilihan valid`() {
        repeat(100) {
            val choice = gameSuit.pilihanKomputer()
            assertTrue(
                "Pilihan komputer tidak valid: $choice",
                choice in GameSuit.Pilihan.values()
            )
        }
    }
}
