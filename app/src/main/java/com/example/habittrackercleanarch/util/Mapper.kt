package com.example.habittrackercleanarch.util

import com.example.habittrackercleanarch.data.local.model.HabitDTO
import com.example.habittrackercleanarch.domain.model.Habit
import java.util.Date


fun List<Habit>.toDTO(): List<HabitDTO> {

    val habits = ArrayList<HabitDTO>()
    for (habit in this) {
        habits.add(
            HabitDTO(
                name = habit.name,
                id = habit.id,
                datesAchieved = habit.datesAchieved.toDates()
            )
        )

    }
    return habits

}


fun List<Long>.toDates(): List<Date> {
    val dates = ArrayList<Date>()
    for (lDate in this) {
        dates.add(Date(lDate))
    }
    return dates

}