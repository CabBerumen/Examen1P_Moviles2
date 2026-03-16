package com.example.examen_1erparcial

import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.examen_1erparcial.ui.theme.AzulBancario
import com.example.examen_1erparcial.ui.theme.Examen_1erParcialTheme
import com.example.examen_1erparcial.ui.theme.FondoApp
import com.example.examen_1erparcial.ui.theme.TextoPrincipal
import java.util.Calendar

class Registro : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PantallaCita()
                }
            }
        }

    }

    @Composable
    fun PantallaCita() {
        val context = LocalContext.current
        var fechaSeleccionada by remember { mutableStateOf("No seleccionada") }
        var horaSeleccionada by remember { mutableStateOf("No seleccionada") }

        val calendar = java.util.Calendar.getInstance()
        val datePickerDialog = android.app.DatePickerDialog(
            context, { _, year, month, day -> fechaSeleccionada = "$day/${month + 1}/$year" },
            calendar.get(java.util.Calendar.YEAR), calendar.get(java.util.Calendar.MONTH), calendar.get(java.util.Calendar.DAY_OF_MONTH)
        )
        val timePickerDialog = android.app.TimePickerDialog(
            context, { _, hour, min -> horaSeleccionada = String.format("%02d:%02d", hour, min) },
            calendar.get(java.util.Calendar.HOUR_OF_DAY), calendar.get(java.util.Calendar.MINUTE), true
        )

        Surface(modifier = Modifier.fillMaxSize(), color = FondoApp) {
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = androidx.compose.material.icons.Icons.Default.DateRange,
                    contentDescription = null,
                    tint = AzulBancario,
                    modifier = Modifier.size(64.dp).padding(bottom = 16.dp)
                )

                Text("Agendar Cita", style = MaterialTheme.typography.headlineMedium, color = TextoPrincipal, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
                Spacer(modifier = Modifier.height(32.dp))

                val buttonShape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)

                OutlinedButton(
                    onClick = { datePickerDialog.show() },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = buttonShape,
                    border = androidx.compose.foundation.BorderStroke(1.dp, AzulBancario)
                ) {
                    Text(if (fechaSeleccionada == "No seleccionada") "Seleccionar Fecha" else "Fecha: $fechaSeleccionada", color = AzulBancario)
                }

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedButton(
                    onClick = { timePickerDialog.show() },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = buttonShape,
                    border = androidx.compose.foundation.BorderStroke(1.dp, AzulBancario)
                ) {
                    Text(if (horaSeleccionada == "No seleccionada") "Seleccionar Hora" else "Hora: $horaSeleccionada", color = AzulBancario)
                }

                Spacer(modifier = Modifier.height(48.dp))

                Button(
                    onClick = {
                        if (fechaSeleccionada != "No seleccionada" && horaSeleccionada != "No seleccionada") {
                            Toast.makeText(context, "Cita agendada: $fechaSeleccionada a las $horaSeleccionada", Toast.LENGTH_LONG).show()
                        } else {
                            Toast.makeText(context, "Por favor selecciona fecha y hora", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = buttonShape,
                    colors = ButtonDefaults.buttonColors(containerColor = AzulBancario)
                ) {
                    Text("Confirmar Cita", color = Color.White, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
                }
            }
        }
    }
}
