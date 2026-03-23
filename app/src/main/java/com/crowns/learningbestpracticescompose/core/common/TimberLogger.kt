package com.crowns.learningbestpracticescompose.core.common

import timber.log.Timber
import javax.inject.Inject

/**
 * Implementación real del [AppLogger] utilizando la librería Timber.
 * Esta clase se encarga de redirigir los logs a la consola de Android.
 */
class TimberLogger @Inject constructor() : AppLogger {
    override fun d(message: String) = Timber.d(message)

    override fun e(throwable: Throwable, message: String?) = Timber.e(throwable, message)

    override fun i(message: String) = Timber.i(message)

    override fun w(message: String) = Timber.w(message)

    override fun v(message: String) = Timber.v(message)
}
