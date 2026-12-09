package com.example.controlmaterias.model

// Representa una materia del semestre con su calificacion (escala 0 a 100)
data class Materia(
    val id: Long,
    val nombre: String,
    val calificacion: Double
) {
    // En el sistema universitario (TecNM), 70 es la calificacion minima aprobatoria
    val aprobada: Boolean
        get() = calificacion >= 70.0
}