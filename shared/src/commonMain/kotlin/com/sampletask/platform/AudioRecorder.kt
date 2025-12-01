package com.sampletask.platform

// Common interface for audio recording
interface AudioRecorder {
    fun startRecording(outputPath: String)
    fun stopRecording(): Int // Returns duration in seconds
    fun isRecording(): Boolean
}

expect fun createAudioRecorder(): AudioRecorder
