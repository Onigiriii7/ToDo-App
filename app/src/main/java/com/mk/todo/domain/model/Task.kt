package com.mk.todo.domain.model

import java.time.Instant
import java.util.UUID

data class Task (
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val priority: Priority = Priority.MEDIUM,
    val dueAt: Instant? = null,
    val reminderPolicy: ReminderPolicy = ReminderPolicy.OnceAtDue,
    val repeat: RepeatPattern = RepeatPattern.None,
    val status: TaskStatus = TaskStatus.OPEN,
    val lastRemindedAt: Instant? = null
) {
    fun isDone(): Boolean = status == TaskStatus.DONE
}