
package com.ghaddalbasar.app

import android.graphics.Bitmap
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class PersonDetectorEngine(
    private val detector: PersonDetector = PersonDetector()
) {
    suspend fun detect(bitmap: Bitmap): DetectedPerson? {
        return suspendCancellableCoroutine { continuation ->
            detector.detect(bitmap) { result ->
                if (continuation.isActive) {
                    continuation.resume(result)
                }
            }
        }
    }

    fun close() {
        detector.close()
    }
}
