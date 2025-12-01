package com.sampletask.data

import kotlinx.serialization.Serializable

@Serializable
sealed class TaskData {
    abstract val taskId: String
    abstract val taskType: String
    abstract val durationSec: Int
    abstract val timestamp: String
    
    @Serializable
    data class TextReading(
        override val taskId: String,
        override val taskType: String = "text_reading",
        val text: String,
        val audioPath: String,
        override val durationSec: Int,
        override val timestamp: String
    ) : TaskData()
    
    @Serializable
    data class ImageDescription(
        override val taskId: String,
        override val taskType: String = "image_description",
        val imageUrl: String,
        val audioPath: String,
        override val durationSec: Int,
        override val timestamp: String
    ) : TaskData()
    
    @Serializable
    data class PhotoCapture(
        override val taskId: String,
        override val taskType: String = "photo_capture",
        val imagePath: String,
        val audioPath: String,
        val textDescription: String = "",
        override val durationSec: Int,
        override val timestamp: String
    ) : TaskData()
}
