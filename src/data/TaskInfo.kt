package data

import task.Priority
import task.TaskStatus

data class TaskInfo(
    val id: Int,
    val title: String,
    val deadline: String,
    var status: TaskStatus,
    val priority: Priority
)