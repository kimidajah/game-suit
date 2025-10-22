package hilmanzamannaw.belajarandroiddasar

import org.junit.Assert.*
import org.junit.Test

class Mathtest {

    @Test
    fun testAdd() {
        val result = Mathutils.add(5, 3)
        assertEquals(8, result)
    }

    @Test
    fun testIsEven() {
        val isEven = Mathutils.isEven(4)
        assertTrue(isEven)
    }

}