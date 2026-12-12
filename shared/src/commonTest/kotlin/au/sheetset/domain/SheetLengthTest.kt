package au.sheetset.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SheetLengthTest {
    @Test
    fun testBaselineFlatRoof() {
        assertEquals(4050, SheetLength.calculate(4000, 0.0, 50))
    }

    @Test
    fun testBaselinePitchedRoof() {
        assertEquals(4669, SheetLength.calculate(4000, 30.0, 50))
    }

    @Test
    fun testChangedAllowancePitchedRoof() {
        assertEquals(4676, SheetLength.calculate(4000, 30.0, 57))
    }

    @Test
    fun testInvalidPitchThrows() {
        assertFailsWith<IllegalArgumentException> {
            SheetLength.calculate(4000, 90.0, 50)
        }
    }
}
