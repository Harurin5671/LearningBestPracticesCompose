package com.crowns.learningbestpracticescompose.core.di

import com.crowns.learningbestpracticescompose.core.common.SystemTimeProvider
import com.crowns.learningbestpracticescompose.core.common.TimerProvider
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class TimerModule {

    @Binds
    @Singleton
    abstract fun bindTimerProvider(systemTimeProvider: SystemTimeProvider): TimerProvider
}
