package com.example.myapplication.model

data class Speaker(
    val name: String,
    val title: String,
    val avatarColor: String = "yellow"
)

data class ScheduleItem(
    val time: String,
    val title: String,
    val type: ScheduleType,
    val detailedInfo: String? = null,
    val location: String? = null,
    val isExpanded: Boolean = false
)

enum class ScheduleType {
    ALL, KEYNOTE, WORKSHOP, NETWORKING
}

data class Review(
    val reviewerName: String,
    val rating: Int,
    val comment: String
)

