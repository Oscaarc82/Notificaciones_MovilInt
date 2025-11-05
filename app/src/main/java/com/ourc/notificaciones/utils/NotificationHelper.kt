package com.ourc.notificaciones.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

object NotificationHelper {

    // Constantes - Como las "etiquetas" de tus cajas organizadoras 📦
    const val CHANNEL_ID = "estudio_recordatorios_channel"
    const val CHANNEL_NAME = "Recordatorios de Estudio"
    const val CHANNEL_DESCRIPTION = "Notificaciones motivadoras para no olvidar tus estudios 📚"
    const val NOTIFICATION_ID = 1001

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val importance = NotificationManager.IMPORTANCE_HIGH

            val channel = NotificationChannel(
                CHANNEL_ID,           // ID único - como tu número de teléfono
                CHANNEL_NAME,         // Nombre visible - como tu nombre artístico
                importance            // Qué tan "ruidoso" será
            ).apply {
                description = CHANNEL_DESCRIPTION

                enableLights(true)    // LED de notificación (si el dispositivo lo tiene)
                enableVibration(true) // Vibración - ¡bzz bzz! 📳
                setShowBadge(true)    // Muestra el "numerito" en el ícono de la app
            }

            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
}