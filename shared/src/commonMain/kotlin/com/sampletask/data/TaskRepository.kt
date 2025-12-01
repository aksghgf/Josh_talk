package com.sampletask.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString

class TaskRepository {
    private val _tasks = MutableStateFlow<List<TaskData>>(emptyList())
    val tasks: Flow<List<TaskData>> = _tasks.asStateFlow()
    
    private val json = Json { prettyPrint = true }
    
    fun addTask(task: TaskData) {
        _tasks.value = _tasks.value + task
        // In a real app, persist to database here
    }
    
    fun getAllTasks(): List<TaskData> {
        return _tasks.value
    }
    
    fun getTotalDuration(): Int {
        return _tasks.value.sumOf { it.durationSec }
    }
    
    fun getTaskCount(): Int {
        return _tasks.value.size
    }
    
    fun generateTaskId(): String {
        return "task_${System.currentTimeMillis()}"
    }
    
    fun getCurrentTimestamp(): String {
        // Simple ISO timestamp format
        return kotlinx.datetime.Clock.System.now().toString()
    }
}
