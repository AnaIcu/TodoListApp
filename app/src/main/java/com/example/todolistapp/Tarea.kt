package com.example.todolistapp

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.mutableStateListOf
import org.json.JSONArray
import org.json.JSONObject

enum class TipoTarea { Trabajo, Casa, Negocios }

data class Tarea(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val tipo: TipoTarea,
    val completada: Boolean = false
)

object RepositorioTareas {
    val tareas = mutableStateListOf<Tarea>()
    private var siguienteId = 1
    private var prefs: SharedPreferences? = null

    fun iniciar(context: Context) {
        if (prefs != null) return
        val p = context.applicationContext.getSharedPreferences("todo_prefs", Context.MODE_PRIVATE)
        prefs = p
        val texto = p.getString("tareas", null) ?: return
        try {
            val arreglo = JSONArray(texto)
            for (i in 0 until arreglo.length()) {
                val o = arreglo.getJSONObject(i)
                tareas.add(
                    Tarea(
                        id = o.getInt("id"),
                        nombre = o.getString("nombre"),
                        descripcion = o.getString("descripcion"),
                        tipo = TipoTarea.valueOf(o.getString("tipo")),
                        completada = o.getBoolean("completada")
                    )
                )
            }
            siguienteId = (tareas.maxOfOrNull { it.id } ?: 0) + 1
        } catch (e: Exception) {
            tareas.clear()
        }
    }

    private fun guardar() {
        val arreglo = JSONArray()
        tareas.forEach { t ->
            arreglo.put(
                JSONObject().apply {
                    put("id", t.id)
                    put("nombre", t.nombre)
                    put("descripcion", t.descripcion)
                    put("tipo", t.tipo.name)
                    put("completada", t.completada)
                }
            )
        }
        prefs?.edit()?.putString("tareas", arreglo.toString())?.apply()
    }

    fun agregar(nombre: String, descripcion: String, tipo: TipoTarea) {
        tareas.add(Tarea(siguienteId++, nombre, descripcion, tipo))
        guardar()
    }

    fun marcarCompletada(id: Int) {
        val i = tareas.indexOfFirst { it.id == id }
        if (i >= 0) tareas[i] = tareas[i].copy(completada = true)
        guardar()
    }

    fun alternarCompletada(id: Int) {
        val i = tareas.indexOfFirst { it.id == id }
        if (i >= 0) tareas[i] = tareas[i].copy(completada = !tareas[i].completada)
        guardar()
    }

    fun eliminar(id: Int) {
        tareas.removeAll { it.id == id }
        guardar()
    }

    fun obtener(id: Int): Tarea? = tareas.find { it.id == id }
}