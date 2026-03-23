package com.crowns.learningbestpracticescompose.core.common

/**
 * Interface que define el contrato para el sistema de logging de la aplicación.
 * Sigue los principios de Clean Architecture al abstraer la implementación real.
 */
interface AppLogger {
    /**
     * Log de nivel DEBUG (Depuración).
     * Úsalo para imprimir información técnica que ayude a entender el flujo interno
     * de la aplicación durante el desarrollo.
     * @param message El mensaje a registrar.
     */
    fun d(message: String)

    /**
     * Log de nivel ERROR.
     * Úsalo para registrar excepciones capturadas o fallos críticos que impidan
     * el funcionamiento normal de una tarea.
     * @param throwable La excepción o error capturado.
     * @param message Un mensaje opcional para dar más contexto al error.
     */
    fun e(throwable: Throwable, message: String? = null)

    /**
     * Log de nivel INFO (Informativo).
     * Úsalo para registrar eventos importantes del ciclo de vida o hitos de éxito
     * (ej: "Usuario autenticado", "Transacción guardada").
     * @param message El mensaje a registrar.
     */
    fun i(message: String)

    /**
     * Log de nivel WARN (Advertencia).
     * Úsalo para situaciones inesperadas que no son errores críticos, pero que
     * podrían indicar un problema potencial (ej: "API retornó lista vacía inesperadamente").
     * @param message El mensaje a registrar.
     */
    fun w(message: String)

    /**
     * Log de nivel VERBOSE (Detallado).
     * El nivel más bajo de log. Úsalo para trazas extremadamente detalladas, 
     * como el contenido completo de una respuesta JSON o pasos dentro de un bucle.
     * @param message El mensaje a registrar.
     */
    fun v(message: String)
}
