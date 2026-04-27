package com.example.habittrackercleanarch.util

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromList( list: List<Long>):String{
        return list.joinToString(",")

    }

    @TypeConverter
    fun toList(value: String): List<Long> {
        return if (value.isEmpty()) emptyList()
        else value.split(",").map { it.toLong() }
    }


}