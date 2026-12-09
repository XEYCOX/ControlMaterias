package com.example.controlmaterias.data

import android.content.Context
import com.example.controlmaterias.model.Materia
import org.json.JSONArray
import org.json.JSONObject

// Guarda y recupera las materias en la memoria local del dispositivo
class MateriasRepositorio(context: Context) {

    private val prefs = context.getSharedPreferences("control_materias_prefs", Context.MODE_PRIVATE)
    private val claveMaterias = "lista_materias"

    fun guardarMaterias(materias: List<Materia>) {
        val jsonArray = JSONArray()
        for (materia in materias) {
            val obj = JSONObject()
            obj.put("id", materia.id)
            obj.put("nombre", materia.nombre)
            obj.put("calificacion", materia.calificacion)
            jsonArray.put(obj)
        }
        prefs.edit().putString(claveMaterias, jsonArray.toString()).apply()
    }

    fun cargarMaterias(): List<Materia> {
        val jsonString = prefs.getString(claveMaterias, null) ?: return emptyList()
        val lista = mutableListOf<Materia>()
        try {
            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                lista.add(
                    Materia(
                        id = obj.getLong("id"),
                        nombre = obj.getString("nombre"),
                        calificacion = obj.getDouble("calificacion")
                    )
                )
            }
        } catch (e: Exception) {
            return emptyList()
        }
        return lista
    }
}