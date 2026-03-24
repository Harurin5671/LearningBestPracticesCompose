package com.crowns.learningbestpracticescompose.feature.dashboard.domain.usecase

import com.crowns.learningbestpracticescompose.core.common.TimerProvider
import javax.inject.Inject

class GetGreetingUseCase @Inject constructor(
    private val timeProvider: TimerProvider
) {
    operator fun invoke(): String {
        return when (timeProvider.getCurrentHour()) {
            in 5..11 -> "Good Morning"
            in 12..18 -> "Good Afternoon"
            else -> "Good Night"
        }
    }
}