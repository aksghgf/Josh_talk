package com.sampletask.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun NoiseTestScreen(
    onTestPassed: () -> Unit
) {
    var isTesting by remember { mutableStateOf(false) }
    var currentDb by remember { mutableStateOf(0f) }
    var testResult by remember { mutableStateOf<String?>(null) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Noise Level Test",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        // Decibel Meter Display
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(bottom = 24.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (currentDb < 40) Color(0xFF4CAF50) else Color(0xFFF44336)
            )
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "${currentDb.toInt()} dB",
                    style = MaterialTheme.typography.displayLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                
                LinearProgressIndicator(
                    progress = currentDb / 60f,
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .padding(top = 16.dp),
                    color = Color.White,
                    trackColor = Color.White.copy(alpha = 0.3f)
                )
            }
        }
        
        // Test Result
        testResult?.let { result ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (result.contains("Good")) 
                        MaterialTheme.colorScheme.primaryContainer 
                    else 
                        MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = result,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
            }
        }
        
        // Start Test Button
        Button(
            onClick = {
                isTesting = true
                testResult = null
            },
            enabled = !isTesting,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = if (isTesting) "Testing..." else "Start Test",
                style = MaterialTheme.typography.titleMedium
            )
        }
        
        // Proceed Button (only shown after passing test)
        if (testResult?.contains("Good") == true) {
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onTestPassed,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = "Proceed to Tasks",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
    
    // Simulate noise test
    LaunchedEffect(isTesting) {
        if (isTesting) {
            val readings = mutableListOf<Float>()
            repeat(20) { // 2 seconds of testing (20 x 100ms)
                val db = Random.nextFloat() * 60f
                currentDb = db
                readings.add(db)
                delay(100)
            }
            
            val averageDb = readings.average().toFloat()
            testResult = if (averageDb < 40) {
                "✓ Good to proceed! Average: ${averageDb.toInt()} dB"
            } else {
                "✗ Please move to a quieter place. Average: ${averageDb.toInt()} dB"
            }
            
            isTesting = false
        }
    }
}
