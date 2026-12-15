package au.sheetset.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SheetLengthTest {
    @Test fun f1Baseline() { assertEquals(4050, SheetLength.calculate(4000, 0.0, 50)) }
    @Test fun f1Changed() { assertEquals(4057, SheetLength.calculate(4000, 0.0, 57)) }
    @Test fun f2Baseline() { assertEquals(4669, SheetLength.calculate(4000, 30.0, 50)) }
    @Test fun f2Changed() { assertEquals(4676, SheetLength.calculate(4000, 30.0, 57)) }

    @Test fun invalidNinetyDegreesThrows() {
        assertFailsWith<IllegalArgumentException> {
            SheetLength.calculate(4000, 90.0, 50)
        }
    }

    @Test fun versionIsRecorded() {
        assertEquals("v1.6.1", SheetLength.ruleSetVersion())
    }
}
