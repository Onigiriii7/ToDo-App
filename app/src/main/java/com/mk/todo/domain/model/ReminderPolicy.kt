package com.mk.todo.domain.model

sealed class ReminderPolicy {
    data object OnceAtDue : ReminderPolicy()
    data class RepeatEveryMinutes(val minutes: Int) : ReminderPolicy()
}