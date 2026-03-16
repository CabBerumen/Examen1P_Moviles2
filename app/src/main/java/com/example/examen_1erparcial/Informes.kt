package com.example.examen_1erparcial

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.examen_1erparcial.Files.AlarmaReceiver
import com.example.examen_1erparcial.ui.theme.Examen_1erParcialTheme
import kotlin.jvm.java

class Informes : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LaunchedEffect(Unit) {
                        programarAlarma()
                    }

                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Informes de Becas", style = MaterialTheme.typography.headlineMedium)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam.")
                    }
                }
            }
        }
    }

    private fun programarAlarma() {
        val alarmManager = getSystemService(AlarmManager::class.java)
        val intent = Intent(this, AlarmaReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)


        val tiempoDisparo = System.currentTimeMillis() + 5000

        try {
            alarmManager?.setExact(AlarmManager.RTC_WAKEUP, tiempoDisparo, pendingIntent)
            Toast.makeText(this, "Alarma programada en segundo plano...", Toast.LENGTH_SHORT).show()
        } catch (e: SecurityException) {
            Toast.makeText(this, "Permiso de alarma no concedido", Toast.LENGTH_SHORT).show()
        }
    }
}

