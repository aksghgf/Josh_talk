package com.sampletask.platform

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import java.io.File

class AndroidAudioRecorder(private val context: Context) : AudioRecorder {
    private var mediaRecorder: MediaRecorder? = null
    private var startTime: Long = 0
    private var recording = false
    
    override fun startRecording(outputPath: String) {
        try {
            val file = File(outputPath)
            file.parentFile?.mkdirs()
            
            mediaRecorder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                @Suppress("DEPRECATION")
                MediaRecorder()
            }.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                setOutputFile(outputPath)
                prepare()
                start()
            }
            
            startTime = System.currentTimeMillis()
            recording = true
        } catch (e: Exception) {
            e.printStackTrace()
            recording = false
        }
    }
    
    override fun stopRecording(): Int {
        return try {
            mediaRecorder?.apply {
                stop()
                release()
            }
            mediaRecorder = null
            recording = false
            
            val duration = ((System.currentTimeMillis() - startTime) / 1000).toInt()
            duration
        } catch (e: Exception) {
            e.printStackTrace()
            recording = false
            0
        }
    }
    
    override fun isRecording(): Boolean = recording
}

actual fun createAudioRecorder(): AudioRecorder {
    // This will need context, which should be passed in from Android side
    throw IllegalStateException("Use createAudioRecorder(context) on Android")
}

fun createAudioRecorder(context: Context): AudioRecorder {
    return AndroidAudioRecorder(context)
}
