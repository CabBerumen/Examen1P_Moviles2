package com.example.examen_1erparcial.Files

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.example.examen_1erparcial.Alarma
import kotlin.jvm.java

class AlarmaReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        Toast.makeText(context, "¡Ejecutando alarma!", Toast.LENGTH_SHORT).show()

        val actividadIntent = Intent(context, Alarma::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        try {
            context.startActivity(actividadIntent)
        } catch (e: Exception) {
            Toast.makeText(context, "Error al abrir pantalla: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}