package au.sheetset.domain

import kotlin.math.cos
import kotlin.math.PI
import kotlin.math.roundToInt

object SheetLength {
    fun calculate(runMm: Int, pitchDegrees: Double, allowanceMm: Int = 50): Int {
        require(pitchDegrees >= 0.0 && pitchDegrees < 90.0) { "Pitch must be >= 0 and < 90" }
        require(runMm > 0) { "Run must be positive" }

        val pitchRadians = pitchDegrees * PI / 180.0
        val slopeLength = runMm / cos(pitchRadians)
        val totalLength = slopeLength + allowanceMm

        return totalLength.roundToInt()
    }
}
