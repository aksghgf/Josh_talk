package com.sampletask.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun TaskSelectionScreen(
    onTextReadingClick: () -> Unit,
    onImageDescriptionClick: () -> Unit,
    onPhotoCaptureClick: () -> Unit,
    onViewHistory: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Select a Task",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        TaskCard(
            title = "Text Reading Task",
            description = "Read a passage aloud and record your voice",
            emoji = "📖",
            onClick = onTextReadingClick
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        TaskCard(
            title = "Image Description Task",
            description = "Describe an image in your language",
            emoji = "🖼️",
            onClick = onImageDescriptionClick
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        TaskCard(
            title = "Photo Capture Task",
            description = "Capture a photo and describe it",
            emoji = "📷",
            onClick = onPhotoCaptureClick
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        OutlinedButton(
            onClick = onViewHistory,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(text = "📜", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "View Task History",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
private fun TaskCard(
    title: String,
    description: String,
    emoji: String,
    onClick: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = emoji,
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.size(48.dp)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
