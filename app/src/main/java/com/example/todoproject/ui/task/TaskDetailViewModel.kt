package com.example.todoproject.ui.task

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoproject.data.local.PriorityLevel
import com.example.todoproject.data.local.Task
import com.example.todoproject.data.local.TaskDao
import com.example.todoproject.data.local.TaskStatus
import kotlinx.coroutines.launch

class TaskDetailViewModel(private val taskDao: TaskDao) : ViewModel() {

    fun getTask(taskId: Int) = taskDao.getTask(taskId)

    fun updateTask(task: Task, name: String, content: String, startDate: String, endDate: String, actualEndDate: String?, priority: PriorityLevel, category: String, status: TaskStatus) {
        viewModelScope.launch {
            taskDao.update(task.copy(name = name, content = content, startDate = startDate, endDate = endDate, actualEndDate = actualEndDate, priority = priority, category = category, status = status))
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            taskDao.delete(task)
        }
    }
}
