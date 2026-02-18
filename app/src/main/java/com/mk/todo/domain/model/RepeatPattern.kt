package com.mk.todo.domain.model

data class RepeatPattern(
    val days: Set<Weekday>
    ) {
    companion object{
        val None = RepeatPattern(emptySet())
    }
}