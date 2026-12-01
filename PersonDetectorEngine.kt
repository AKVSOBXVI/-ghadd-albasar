
package com.ghaddalbasar.app

import android.graphics.Bitmap
import android.graphics.Rect
import kotlinx.coroutines.tasks.await

class PersonDetectorEngine(
    private val detector: PersonDetector = PersonDetector()
) {
    suspend fun detect(bitmap: Bitmap): DetectedPerson? {
        return kotlinx.coroutines.suspendCancellableCoroutine { continuation ->
            detector.detect(bitmap) { result ->
                if (continuation.isActive) {
                    continuation.resume(result) {}
                }
            }
        }
    }

    fun close() {
        detector.close()
    }
}
