package task

import data.TaskInfo

class TaskManager {
    private val tasks = mutableListOf<TaskInfo>()
    private var id = 0

    fun addTask(title: String, deadline: String, status: TaskStatus, priority: Priority){
        val task = TaskInfo(
            id = id++,
            title = title,
            deadline = deadline,
            status = status,
            priority = priority
        )
    }

    fun changeStatus(id: Int, newStatus: TaskStatus){
        val task = tasks.find { it.id == id }

        if (task != null) {
            task.status = newStatus
            println("Task status deyisdirildi!")
        } else {
            println("Task tapilmadi!")
        }
    }
}