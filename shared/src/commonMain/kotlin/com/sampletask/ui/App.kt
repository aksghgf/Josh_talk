package com.sampletask.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sampletask.data.TaskRepository
import com.sampletask.ui.screens.*

@Composable
fun App() {
    MaterialTheme {
        val navController = rememberNavController()
        val repository = TaskRepository()
        
        NavHost(
            navController = navController,
            startDestination = "start"
        ) {
            composable("start") {
                StartScreen(
                    onStartTask = { navController.navigate("noise_test") }
                )
            }
            
            composable("noise_test") {
                NoiseTestScreen(
                    onTestPassed = { navController.navigate("task_selection") }
                )
            }
            
            composable("task_selection") {
                TaskSelectionScreen(
                    onTextReadingClick = { navController.navigate("text_reading") },
                    onImageDescriptionClick = { navController.navigate("image_description") },
                    onPhotoCaptureClick = { navController.navigate("photo_capture") },
                    onViewHistory = { navController.navigate("task_history") }
                )
            }
            
            composable("text_reading") {
                TextReadingScreen(
                    repository = repository,
                    onTaskComplete = { navController.popBackStack() }
                )
            }
            
            composable("image_description") {
                ImageDescriptionScreen(
                    repository = repository,
                    onTaskComplete = { navController.popBackStack() }
                )
            }
            
            composable("photo_capture") {
                PhotoCaptureScreen(
                    repository = repository,
                    onTaskComplete = { navController.popBackStack() }
                )
            }
            
            composable("task_history") {
                TaskHistoryScreen(
                    repository = repository,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
