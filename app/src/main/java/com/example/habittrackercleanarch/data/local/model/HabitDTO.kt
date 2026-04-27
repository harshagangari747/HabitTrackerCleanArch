package com.example.habittrackercleanarch.data.local.model

import java.util.Date

data class HabitDTO(
    val id:Int,
    val name: String,
    val datesAchieved: List<Date>
)