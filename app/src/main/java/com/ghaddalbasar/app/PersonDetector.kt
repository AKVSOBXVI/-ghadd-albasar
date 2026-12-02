
package com.ghaddalbasar.app

import android.graphics.Bitmap
import android.graphics.Rect
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.pose.PoseDetection
import com.google.mlkit.vision.pose.PoseDetector
import com.google.mlkit.vision.pose.defaults.PoseDetectorOptions

data class DetectedPerson(
    val bounds: Rect,
    val confidence: Float
)

class PersonDetector {

    private val options = PoseDetectorOptions.Builder()
        .setDetectorMode(PoseDetectorOptions.STREAM_MODE)
        .build()

    private val detector: PoseDetector =
        PoseDetection.getClient(options)

    fun detect(
        bitmap: Bitmap,
        onResult: (DetectedPerson?) -> Unit
    ) {
        val image = InputImage.fromBitmap(bitmap, 0)

        detector.process(image)
            .addOnSuccessListener { pose ->
                val landmarks = pose.allPoseLandmarks

                if (landmarks.isEmpty()) {
                    onResult(null)
                    return@addOnSuccessListener
                }

                val xs = landmarks.map { it.position.x }
                val ys = landmarks.map { it.position.y }

                val bounds = Rect(
                    xs.min().toInt(),
                    ys.min().toInt(),
                    xs.max().toInt(),
                    ys.max().toInt()
                )

                onResult(
                    DetectedPerson(
                        bounds = bounds,
                        confidence = 1f
                    )
                )
            }
            .addOnFailureListener {
                onResult(null)
            }
    }

    fun close() {
        detector.close()
    }
}
