package com.example.examen_1erparcial

import android.Manifest
import android.R.attr.description
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.getSystemService
import com.example.examen_1erparcial.Files.Solicitud
import com.example.examen_1erparcial.ui.theme.AzulBancario
import com.example.examen_1erparcial.ui.theme.Examen_1erParcialTheme
import com.example.examen_1erparcial.ui.theme.FondoApp
import com.example.examen_1erparcial.ui.theme.GrisClaro
import com.example.examen_1erparcial.ui.theme.TextoPrincipal

class MainActivity : ComponentActivity() {

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (!isGranted) {
            Toast.makeText(this, "Permiso de notificaciones denegado", Toast.LENGTH_SHORT).show()
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }

        crearCanalNotificacion()

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    FormularioSolicitud()
                }
            }
        }

    }

    private fun crearCanalNotificacion() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel("BECAS_CHANNEL", "Notificaciones de Becas", NotificationManager.IMPORTANCE_HIGH).apply {
                description = "Canal para resultados de validación de becas"
            }
            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager?.createNotificationChannel(channel)
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun FormularioSolicitud() {
        val context = LocalContext.current
        var curp by remember { mutableStateOf("") }
        var nombre by remember { mutableStateOf("") }
        var apellidos by remember { mutableStateOf("") }
        var domicilio by remember { mutableStateOf("") }
        var ingreso by remember { mutableStateOf("") }

        var expandido by remember { mutableStateOf(false) }
        var tipoBeca by remember { mutableStateOf("") }
        val opcionesBeca = listOf("Institucional", "Estatal", "Federal")

        Surface(modifier = Modifier.fillMaxSize(), color = FondoApp) {
            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp, vertical = 32.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(modifier = Modifier.padding(bottom = 8.dp)) {
                    Text(
                        text = "Solicitud de Beca",
                        style = MaterialTheme.typography.headlineLarge,
                        color = TextoPrincipal,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                    )
                    Text(
                        text = "Completa tus datos para la evaluación",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                }

                val textFieldColors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AzulBancario,
                    unfocusedBorderColor = GrisClaro,
                    focusedLabelColor = AzulBancario,
                    cursorColor = AzulBancario,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )

                val shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)

                OutlinedTextField(value = curp, onValueChange = { curp = it }, label = { Text("CURP") }, modifier = Modifier.fillMaxWidth(), shape = shape, colors = textFieldColors)
                OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth(), shape = shape, colors = textFieldColors)
                OutlinedTextField(value = apellidos, onValueChange = { apellidos = it }, label = { Text("Apellidos") }, modifier = Modifier.fillMaxWidth(), shape = shape, colors = textFieldColors)
                OutlinedTextField(value = domicilio, onValueChange = { domicilio = it }, label = { Text("Domicilio") }, modifier = Modifier.fillMaxWidth(), shape = shape, colors = textFieldColors)
                OutlinedTextField(
                    value = ingreso,
                    onValueChange = { ingreso = it },
                    label = { Text("Ingreso Mensual ($)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    shape = shape,
                    colors = textFieldColors
                )
                ExposedDropdownMenuBox(
                    expanded = expandido,
                    onExpandedChange = { expandido = !expandido }
                ) {
                    OutlinedTextField(
                        value = tipoBeca.ifEmpty { "Seleccione el tipo de beca" },
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido) },
                        modifier = Modifier.menuAnchor().fillMaxWidth(),
                        shape = shape,
                        colors = textFieldColors
                    )
                    ExposedDropdownMenu(
                        expanded = expandido,
                        onDismissRequest = { expandido = false },
                        modifier = Modifier.background(Color.White)
                    ) {
                        opcionesBeca.forEach { opcion ->
                            DropdownMenuItem(
                                text = { Text(opcion, color = TextoPrincipal) },
                                onClick = {
                                    tipoBeca = opcion
                                    expandido = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            curp = ""; nombre = ""; apellidos = ""; domicilio = ""; ingreso = ""; tipoBeca = ""
                        },
                        modifier = Modifier.weight(1f).height(56.dp),
                        shape = shape,
                        border = androidx.compose.foundation.BorderStroke(1.dp, GrisClaro)
                    ) {
                        Text("Limpiar", color = TextoPrincipal)
                    }

                    Button(
                        onClick = {

                            val ingresoDouble = ingreso.toDoubleOrNull() ?: 0.0


                            val solicitud = Solicitud(curp, nombre, apellidos, domicilio, ingresoDouble, tipoBeca)

                            if (solicitud.validarIngreso()) {
                                lanzarNotificacion(context)
                                Toast.makeText(context, "Apto para la beca. Revisa tus notificaciones.", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(context, "No cumple con los requisitos de ingreso para esta beca.", Toast.LENGTH_LONG).show()
                            }
                        },
                        modifier = Modifier.weight(1f).height(56.dp),
                        shape = shape,
                        colors = ButtonDefaults.buttonColors(containerColor = AzulBancario)
                    ) {
                        Text("Validar", color = Color.White, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
                    }
                }
            }
        }
    }
    private fun lanzarNotificacion(context: Context) {
        val intentRegistro = Intent(context, Registro::class.java)
        val pendingIntentRegistro = PendingIntent.getActivity(context, 1, intentRegistro, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)

        val intentInformes = Intent(context, Informes::class.java)
        val pendingIntentInformes = PendingIntent.getActivity(context, 2, intentInformes, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)

        val builder = NotificationCompat.Builder(context, "BECAS_CHANNEL")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("¡Felicidades! Eres apto.")
            .setContentText("Selecciona el siguiente paso para tu beca.")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .addAction(android.R.drawable.ic_menu_today, "Registro", pendingIntentRegistro)
            .addAction(android.R.drawable.ic_menu_info_details, "Informes", pendingIntentInformes)
            .setAutoCancel(true)

        val notificationManager = context.getSystemService(NotificationManager::class.java)
        notificationManager?.notify(1001, builder.build())
    }


}