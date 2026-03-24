package com.crowns.learningbestpracticescompose.core.common

import java.util.Calendar
import javax.inject.Inject

interface TimerProvider {
    fun getCurrentHour(): Int
}

class SystemTimeProvider @Inject constructor() : TimerProvider {
    override fun getCurrentHour(): Int {
        return Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    }
}