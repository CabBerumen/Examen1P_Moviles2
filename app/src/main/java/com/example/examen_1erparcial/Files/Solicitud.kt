package com.example.examen_1erparcial.Files

data class Solicitud(
    var curp: String = "",
    var nombre: String = "",
    var apellidos: String = "",
    var domicilio: String = "",
    var cantidadIngreso: Double = 0.0,
    var tipoBeca: String = ""
) {
    fun validarIngreso(): Boolean {
        return when (tipoBeca) {
            "Institucional" -> cantidadIngreso in 4000.0..6000.0
            "Estatal" -> cantidadIngreso > 6000.0 && cantidadIngreso <= 8000.0
            "Federal" -> cantidadIngreso > 8000.0 && cantidadIngreso <= 12000.0
            else -> false
        }
    }
}