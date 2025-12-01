package com.sampletask.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sampletask.data.TaskData
import com.sampletask.data.TaskRepository
import com.sampletask.ui.components.PressHoldMicButton
import kotlinx.coroutines.launch

@Composable
fun ImageDescriptionScreen(
    repository: TaskRepository,
    onTaskComplete: () -> Unit
) {
    val imageUrl = "https://cdn.dummyjson.com/product-images/14/2.jpg"
    
    var isRecording by remember { mutableStateOf(false) }
    var recordingDuration by remember { mutableStateOf(0) }
    var hasRecorded by remember { mutableStateOf(false) }
    var audioPath by remember { mutableStateOf("") }
    var savedDuration by remember { mutableStateOf(0) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    val scope = rememberCoroutineScope()
    val scrollState = rememberScrollState()
    
    // Timer for recording duration
    LaunchedEffect(isRecording) {
        if (isRecording) {
            recordingDuration = 0
            while (isRecording) {
                kotlinx.coroutines.delay(1000)
                recordingDuration++
            }
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(scrollState),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Image Description Task",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        // Instruction
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Text(
                text = "Describe what you see in your native language.",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        }
        
        // Image placeholder (in real app would load from URL)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .padding(bottom = 24.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Image Preview\n$imageUrl",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
        
        // Error message
        errorMessage?.let { error ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = error,
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
        
        // Recording section
        if (!hasRecorded) {
            PressHoldMicButton(
                isRecording = isRecording,
                recordingDuration = recordingDuration,
                onStartRecording = {
                    isRecording = true
                    errorMessage = null
                },
                onStopRecording = {
                    isRecording = false
                    
                    // Validate duration
                    if (recordingDuration < 10) {
                        errorMessage = "Recording too short (min 10 s)."
                    } else if (recordingDuration > 20) {
                        errorMessage = "Recording too long (max 20 s)."
                    } else {
                        // Valid recording
                        hasRecorded = true
                        savedDuration = recordingDuration
                        audioPath = "/local/path/desc_audio_${System.currentTimeMillis()}.m4a"
                        errorMessage = null
                    }
                }
            )
        }
        
        // Submit section
        if (hasRecorded) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "✓ Recording complete (${savedDuration}s)",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = audioPath,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
            
            Button(
                onClick = {
                    scope.launch {
                        val task = TaskData.ImageDescription(
                            taskId = repository.generateTaskId(),
                            imageUrl = imageUrl,
                            audioPath = audioPath,
                            durationSec = savedDuration,
                            timestamp = kotlinx.datetime.Clock.System.now().toString()
                        )
                        repository.addTask(task)
                        onTaskComplete()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Submit", style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}
