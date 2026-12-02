package com.example.todolistapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.todolistapp.ui.theme.Primario
import com.example.todolistapp.ui.theme.TextoSecundario

@Composable
fun InicioScreen(
    onListaClick: () -> Unit,
    onTareaClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val pendientes = RepositorioTareas.tareas.filter { !it.completada }
    val completadas = RepositorioTareas.tareas.count { it.completada }

    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Encabezado("¡Hola de nuevo!", "Mis Tareas")

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            TarjetaResumen(pendientes.size, "Pendientes", Modifier.weight(1f))
            TarjetaResumen(completadas, "Completadas", Modifier.weight(1f))
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Próximas",
                color = Primario,
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                "Ver todas",
                color = TextoSecundario,
                modifier = Modifier.clickable(onClick = onListaClick)
            )
        }

        if (pendientes.isEmpty()) {
            Text("No hay tareas pendientes", color = TextoSecundario)
        } else {
            pendientes.take(3).forEach { tarea ->
                TarjetaTarea(
                    tarea = tarea,
                    onClick = { onTareaClick(tarea.id) },
                    onAlternar = { RepositorioTareas.alternarCompletada(tarea.id) },
                    onEliminar = { RepositorioTareas.eliminar(tarea.id) }
                )
            }
        }
    }
}