package com.example.todolistapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todolistapp.ui.theme.TextoSecundario

@Composable
fun ListaTareasScreen(onTareaClick: (Int) -> Unit, modifier: Modifier = Modifier) {
    val pendientes = RepositorioTareas.tareas.filter { !it.completada }
    val completadas = RepositorioTareas.tareas.filter { it.completada }
    val subtitulo = if (pendientes.size == 1) "1 pendiente" else "${pendientes.size} pendientes"

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 20.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Encabezado(subtitulo, "Lista de tareas") }

        item { TituloSeccion("PENDIENTES") }
        if (pendientes.isEmpty()) {
            item { Text("No hay tareas pendientes", color = TextoSecundario) }
        }
        items(pendientes, key = { it.id }) { tarea ->
            TarjetaTarea(
                tarea = tarea,
                onClick = { onTareaClick(tarea.id) },
                onAlternar = { RepositorioTareas.alternarCompletada(tarea.id) },
                onEliminar = { RepositorioTareas.eliminar(tarea.id) }
            )
        }

        item { TituloSeccion("COMPLETADAS", Modifier.padding(top = 12.dp)) }
        if (completadas.isEmpty()) {
            item { Text("No hay tareas completadas", color = TextoSecundario) }
        }
        items(completadas, key = { it.id }) { tarea ->
            TarjetaTarea(
                tarea = tarea,
                onClick = { onTareaClick(tarea.id) },
                onAlternar = { RepositorioTareas.alternarCompletada(tarea.id) },
                onEliminar = { RepositorioTareas.eliminar(tarea.id) }
            )
        }
    }
}

@Composable
private fun TituloSeccion(texto: String, modifier: Modifier = Modifier) {
    Text(
        texto,
        color = TextoSecundario,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        letterSpacing = 1.sp,
        modifier = modifier
    )
}