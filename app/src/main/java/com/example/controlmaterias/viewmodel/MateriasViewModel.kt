package com.example.controlmaterias.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.controlmaterias.data.MateriasRepositorio
import com.example.controlmaterias.model.Materia

// Maneja el estado, validaciones, calculo de promedio y filtros (Patron MVVM)
class MateriasViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio = MateriasRepositorio(application)

    var nombreInput by mutableStateOf("")
        private set

    var calificacionInput by mutableStateOf("")
        private set

    var mensajeError by mutableStateOf<String?>(null)
        private set

    var materias by mutableStateOf(repositorio.cargarMaterias())
        private set

    var filtroActual by mutableStateOf("Todas")
        private set

    val promedioGeneral: Double
        get() = if (materias.isEmpty()) 0.0 else materias.map { it.calificacion }.average()

    val totalAprobadas: Int
        get() = materias.count { it.aprobada }

    val totalEnRiesgo: Int
        get() = materias.count { !it.aprobada }

    val materiasFiltradas: List<Materia>
        get() = when (filtroActual) {
            "Aprobadas" -> materias.filter { it.aprobada }
            "En riesgo" -> materias.filter { !it.aprobada }
            else -> materias
        }

    fun actualizarNombre(valor: String) {
        nombreInput = valor
        mensajeError = null
    }

    fun actualizarCalificacion(valor: String) {
        calificacionInput = valor
        mensajeError = null
    }

    fun cambiarFiltro(nuevoFiltro: String) {
        filtroActual = nuevoFiltro
    }

    fun agregarMateria() {
        val nombreLimpio = nombreInput.trim()
        val calif = calificacionInput.trim().toDoubleOrNull()

        if (nombreLimpio.isEmpty()) {
            mensajeError = "Escribe el nombre de la materia"
            return
        }
        if (calif == null || calif < 0.0 || calif > 100.0) {
            mensajeError = "Ingresa una calificacion valida (0 a 100)"
            return
        }

        val nueva = Materia(
            id = System.currentTimeMillis(),
            nombre = nombreLimpio,
            calificacion = calif
        )
        materias = materias + nueva
        nombreInput = ""
        calificacionInput = ""
        mensajeError = null
        repositorio.guardarMaterias(materias)
    }

    fun eliminarMateria(id: Long) {
        materias = materias.filter { it.id != id }
        repositorio.guardarMaterias(materias)
    }
}