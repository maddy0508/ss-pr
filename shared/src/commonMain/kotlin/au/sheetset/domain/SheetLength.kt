package au.sheetset.domain

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt

object SheetLength {
    const val RULE_SET_VERSION: String = "v1.6.1"

    fun calculate(runMm: Int, pitchDegrees: Double, allowanceMm: Int = 50): Int {
        require(runMm > 0) { "Run must be positive" }
        require(pitchDegrees >= 0.0 && pitchDegrees < 90.0) {
            "Pitch must be >= 0 and < 90"
        }
        require(allowanceMm >= 0) { "Allowance must be non-negative" }

        val pitchRadians = pitchDegrees * PI / 180.0
        val slopeLength = runMm / cos(pitchRadians)
        val totalLength = slopeLength + allowanceMm

        return totalLength.roundToInt()
    }

    fun ruleSetVersion(): String = RULE_SET_VERSION
}
