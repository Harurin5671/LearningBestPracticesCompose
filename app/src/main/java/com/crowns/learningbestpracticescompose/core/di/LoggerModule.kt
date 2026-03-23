package com.crowns.learningbestpracticescompose.core.di

import com.crowns.learningbestpracticescompose.core.common.AppLogger
import com.crowns.learningbestpracticescompose.core.common.TimberLogger
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Módulo de Hilt encargado de proveer la implementación de Logging.
 *
 * Se instala en [SingletonComponent] para asegurar que el Logger esté disponible
 * durante todo el ciclo de vida de la aplicación.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class LoggerModule {

    /**
     * Enlaza la interfaz [AppLogger] con su implementación real [TimberLogger].
     * Se usa @Binds por eficiencia energética y de compilación.
     */
    @Binds
    @Singleton
    abstract fun bindLogger(timberLogger: TimberLogger): AppLogger
}