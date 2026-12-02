package com.example.todolistapp

import androidx.compose.runtime.mutableStateListOf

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

    fun agregar(nombre: String, descripcion: String, tipo: TipoTarea) {
        tareas.add(Tarea(siguienteId++, nombre, descripcion, tipo))
    }

    fun marcarCompletada(id: Int) {
        val i = tareas.indexOfFirst { it.id == id }
        if (i >= 0) tareas[i] = tareas[i].copy(completada = true)
    }

    fun alternarCompletada(id: Int) {
        val i = tareas.indexOfFirst { it.id == id }
        if (i >= 0) tareas[i] = tareas[i].copy(completada = !tareas[i].completada)
    }

    fun eliminar(id: Int) {
        tareas.removeAll { it.id == id }
    }

    fun obtener(id: Int): Tarea? = tareas.find { it.id == id }
}