package my.edu.umt.datalab

import kotlin.math.atan2
import kotlin.math.sqrt

object SensorMath {

    // TODO 1: pitch = atan2(ay, sqrt(ax^2 + az^2)), in degrees
    fun pitchDeg(ax: Float, ay: Float, az: Float): Double {
        val horiz = sqrt((ax * ax + az * az).toDouble())
        return Math.toDegrees(atan2(ay.toDouble(), horiz))
    }

    // TODO 2: roll = atan2(ax, az), in degrees
    fun rollDeg(ax: Float, az: Float): Double {
        return Math.toDegrees(atan2(ax.toDouble(), az.toDouble()))
    }

    // TODO 3: convert azimuth (radians, -pi to pi) to a heading of 0 to 360 degrees
    fun headingDeg(azimuthRad: Float): Double {
        val deg = Math.toDegrees(azimuthRad.toDouble())
        return ((deg % 360.0) + 360.0) % 360.0
    }

    // Step 12: low-pass filter to smooth accelerometer readings
    fun lowPass(old: Float, new: Float, alpha: Float): Float {
        return alpha * old + (1 - alpha) * new
    }
}
