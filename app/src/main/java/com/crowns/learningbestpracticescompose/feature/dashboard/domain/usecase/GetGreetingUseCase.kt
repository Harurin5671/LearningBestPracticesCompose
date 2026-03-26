package com.crowns.learningbestpracticescompose.feature.dashboard.domain.usecase

import com.crowns.learningbestpracticescompose.core.common.TimerProvider
import com.crowns.learningbestpracticescompose.feature.dashboard.ui.GreetingType
import javax.inject.Inject

class GetGreetingUseCase @Inject constructor(
    private val timeProvider: TimerProvider
) {
    operator fun invoke(): GreetingType {
        return when (timeProvider.getCurrentHour()) {
            in 5..11 -> GreetingType.MORNING
            in 12..18 -> GreetingType.AFTERNOON
            else -> GreetingType.NIGHT
        }
    }
}