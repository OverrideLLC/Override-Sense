package org.override.sense.feature.monitor.data

import android.content.Context
import org.override.sense.feature.monitor.domain.SoundCategory
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel

data class ClassificationResult(
    val label: String,
    val score: Float,
    val category: SoundCategory,
    val index: Int
)

private data class SoundClassInfo(
    val label: String,
    val category: SoundCategory
)

class SoundClassifier(
    private val context: Context
) : AutoCloseable {
    companion object {
        private const val MODEL_FILENAME = "1.tflite"
        private const val SOUND_CLASSES_FILENAME = "sound_classes.csv"
        private const val MIN_CLASSIFIER_SCORE = 0.05f
    }

    private var interpreter: Interpreter? = null
    private val soundClasses = mutableMapOf<Int, SoundClassInfo>()

    init {
        setup()
    }

    override fun close() {
        interpreter?.close()
        interpreter = null
    }

    private fun setup() {
        try {
            val model = loadModelFile(context, MODEL_FILENAME)
            interpreter = Interpreter(model)
            loadSoundClasses()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun loadModelFile(context: Context, modelPath: String): MappedByteBuffer {
        val fileDescriptor = context.assets.openFd(modelPath)
        val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
        val fileChannel = inputStream.channel
        val startOffset = fileDescriptor.startOffset
        val declaredLength = fileDescriptor.declaredLength
        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength)
    }

    private fun loadSoundClasses() {
        context.assets.open(SOUND_CLASSES_FILENAME).bufferedReader().useLines { lines ->
            lines.drop(1).forEach { line ->
                if (line.isBlank()) return@forEach
                val parts = line.split(',', limit = 3)
                if (parts.size != 3) return@forEach
                val index = parts[0].trim().toIntOrNull() ?: return@forEach
                val label = parts[1].trim()
                val category = runCatching {
                    SoundCategory.valueOf(parts[2].trim())
                }.getOrNull() ?: return@forEach
                soundClasses[index] = SoundClassInfo(label, category)
            }
        }
    }

    fun classify(audioData: FloatArray): List<ClassificationResult> {
        if (interpreter == null) return emptyList()

        // YAMNet Input: [1, 15600]
        // Output: [1, 521]
        val input = FloatArray(15600)
        if (audioData.size >= 15600) {
            System.arraycopy(audioData, 0, input, 0, 15600)
        } else {
            System.arraycopy(audioData, 0, input, 0, audioData.size)
        }

        val outputBuffer = Array(1) { FloatArray(521) }
        interpreter?.run(input, outputBuffer)

        val scores = outputBuffer[0]
        val results = mutableListOf<ClassificationResult>()

        for (i in scores.indices) {
            val soundClass = soundClasses[i] ?: continue
            val score = scores[i]
            if (score > MIN_CLASSIFIER_SCORE) {
                results.add(
                    ClassificationResult(
                        label = soundClass.label,
                        score = score,
                        category = soundClass.category,
                        index = i
                    )
                )
            }
        }

        return results.sortedByDescending { it.score }
    }
}
