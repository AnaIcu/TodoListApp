package com.example.todolistapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todolistapp.ui.theme.BordeTarjeta
import com.example.todolistapp.ui.theme.FondoTarjeta
import com.example.todolistapp.ui.theme.Primario
import com.example.todolistapp.ui.theme.TextoPrincipal
import com.example.todolistapp.ui.theme.TextoSecundario

@Composable
fun Encabezado(subtitulo: String, titulo: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 4.dp)) {
        Text(subtitulo, color = TextoSecundario, style = MaterialTheme.typography.bodyMedium)
        Text(titulo, color = Primario, fontWeight = FontWeight.Bold, fontSize = 30.sp)
    }
}

@Composable
fun TarjetaResumen(numero: Int, etiqueta: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = FondoTarjeta,
        border = BorderStroke(1.dp, BordeTarjeta)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(numero.toString(), color = Primario, fontWeight = FontWeight.Bold, fontSize = 36.sp)
            Text(etiqueta, color = TextoSecundario, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun TarjetaTarea(
    tarea: Tarea,
    onClick: () -> Unit,
    onAlternar: () -> Unit,
    onEliminar: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = FondoTarjeta,
        border = BorderStroke(1.dp, BordeTarjeta)
    ) {
        Row(
            modifier = Modifier.clickable(onClick = onClick).padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(if (tarea.completada) Primario else Color.Transparent)
                    .border(2.dp, Primario.copy(alpha = 0.6f), CircleShape)
                    .clickable(onClick = onAlternar),
                contentAlignment = Alignment.Center
            ) {
                if (tarea.completada) {
                    Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                }
            }

            Column(modifier = Modifier.weight(1f).padding(horizontal = 12.dp)) {
                Text(
                    tarea.nombre,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textDecoration = if (tarea.completada) TextDecoration.LineThrough else TextDecoration.None,
                    color = if (tarea.completada) TextoPrincipal.copy(alpha = 0.6f) else TextoPrincipal
                )
                Text(
                    tarea.descripcion.ifBlank { "Sin descripción" },
                    color = TextoSecundario,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IconButton(onClick = onEliminar) {
                Icon(Icons.Filled.Delete, contentDescription = "Eliminar tarea", tint = TextoSecundario, modifier = Modifier.size(20.dp))
            }
        }
    }
}