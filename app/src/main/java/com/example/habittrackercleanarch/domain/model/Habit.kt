package com.example.habittrackercleanarch.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id:Int,
    val name:String,
    val datesAchieved:List<Long>
)