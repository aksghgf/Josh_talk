package com.sampletask.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.sampletask.data.TaskData
import com.sampletask.data.TaskRepository
import com.sampletask.ui.components.PressHoldMicButton
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class Product(
    val id: Int,
    val title: String,
    val description: String
)

@Serializable
data class ProductsResponse(
    val products: List<Product>
)

@Composable
fun TextReadingScreen(
    repository: TaskRepository,
    onTaskComplete: () -> Unit
) {
    var productText by remember { mutableStateOf("Loading...") }
    var isRecording by remember { mutableStateOf(false) }
    var recordingDuration by remember { mutableStateOf(0) }
    var hasRecorded by remember { mutableStateOf(false) }
    var audioPath by remember { mutableStateOf("") }
    var savedDuration by remember { mutableStateOf(0) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    // Checkboxes
    var noBackgroundNoise by remember { mutableStateOf(false) }
    var noMistakes by remember { mutableStateOf(false) }
    var beechMeKoiGaltiNahi by remember { mutableStateOf(false) }
    
    val scope = rememberCoroutineScope()
    val scrollState = rememberScrollState()
    
    // Fetch product on launch
    LaunchedEffect(Unit) {
        val client = HttpClient {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }
        }
        
        try {
            val response: ProductsResponse = client.get("https://dummyjson.com/products").body()
            productText = response.products.firstOrNull()?.description ?: "No product found"
        } catch (e: Exception) {
            productText = "Error loading product: ${e.message}"
        } finally {
            client.close()
        }
    }
    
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
            text = "Text Reading Task",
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
                text = "Read the passage aloud in your native language.",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodyLarge
            )
        }
        
        // Product text to read
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        ) {
            Text(
                text = productText,
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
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
        
        // Recording button (simulated - actual implementation would use platform API)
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
                        audioPath = "/local/path/audio_${System.currentTimeMillis()}.m4a"
                        errorMessage = null
                    }
                }
            )
        }
        
        // Playback and checkboxes (shown after recording)
        if (hasRecorded) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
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
            
            // Checkboxes
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = noBackgroundNoise,
                        onCheckedChange = { noBackgroundNoise = it }
                    )
                    Text("No background noise")
                }
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = noMistakes,
                        onCheckedChange = { noMistakes = it }
                    )
                    Text("No mistakes while reading")
                }
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = beechMeKoiGaltiNahi,
                        onCheckedChange = { beechMeKoiGaltiNahi = it }
                    )
                    Text("Beech me koi galti nahi hai")
                }
            }
            
            // Action buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        hasRecorded = false
                        noBackgroundNoise = false
                        noMistakes = false
                        beechMeKoiGaltiNahi = false
                        errorMessage = null
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Record Again")
                }
                
                Button(
                    onClick = {
                        scope.launch {
                            val task = TaskData.TextReading(
                                taskId = repository.generateTaskId(),
                                text = productText,
                                audioPath = audioPath,
                                durationSec = savedDuration,
                                timestamp = kotlinx.datetime.Clock.System.now().toString()
                            )
                            repository.addTask(task)
                            onTaskComplete()
                        }
                    },
                    enabled = noBackgroundNoise && noMistakes && beechMeKoiGaltiNahi,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Submit")
                }
            }
        }
    }
}
