package com.example.todoproject.ui.todolist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoproject.data.local.PriorityLevel
import com.example.todoproject.data.local.Task
import com.example.todoproject.data.local.TaskDao
import kotlinx.coroutines.launch

class TodoListViewModel(private val taskDao: TaskDao) : ViewModel() {

    fun getTasks(userId: Int) = taskDao.getAllTasks(userId)

    fun createTask(name: String, content: String, startDate: String, endDate: String, priority: PriorityLevel, category: String, userId: Int) {
        viewModelScope.launch {
            taskDao.insert(Task(name = name, content = content, startDate = startDate, endDate = endDate, priority = priority, category = category, userId = userId))
        }
    }
}
