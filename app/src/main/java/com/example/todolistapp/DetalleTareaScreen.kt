package com.example.todolistapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todolistapp.ui.theme.BordeDetalle
import com.example.todolistapp.ui.theme.ChipCompletada
import com.example.todolistapp.ui.theme.ChipPendiente
import com.example.todolistapp.ui.theme.FondoDetalle
import com.example.todolistapp.ui.theme.Primario
import com.example.todolistapp.ui.theme.TextoPrincipal
import com.example.todolistapp.ui.theme.TextoSecundario

@Composable
fun DetalleTareaScreen(
    tareaId: Int,
    onVolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    val tarea = RepositorioTareas.obtener(tareaId)

    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Encabezado("Tarea", "Detalle")

        Row(
            modifier = Modifier.clickable(onClick = onVolver).padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                tint = TextoSecundario,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text("Volver a la lista", color = TextoSecundario)
        }

        if (tarea == null) {
            Text("Tarea no encontrada", color = TextoSecundario)
        } else {
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = FondoDetalle,
                border = BorderStroke(1.dp, BordeDetalle)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    EstadoChip(tarea.completada)

                    Etiqueta("TÍTULO")
                    Text(tarea.nombre, color = Primario, fontWeight = FontWeight.Bold, fontSize = 24.sp)

                    Etiqueta("DESCRIPCIÓN")
                    Text(tarea.descripcion.ifBlank { "Sin descripción" }, color = TextoPrincipal, fontSize = 16.sp)

                    Etiqueta("TIPO")
                    Text(tarea.tipo.name, color = TextoPrincipal, fontSize = 16.sp)

                    Button(
                        onClick = { RepositorioTareas.alternarCompletada(tarea.id) },
                        modifier = Modifier.fillMaxWidth().height(52.dp).padding(top = 0.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            if (tarea.completada) "Marcar como pendiente" else "Marcar como completada",
                            fontWeight = FontWeight.Bold
                        )
                    }

                    OutlinedButton(
                        onClick = {
                            RepositorioTareas.eliminar(tarea.id)
                            onVolver()
                        },
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, BordeDetalle),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = TextoPrincipal)
                    ) {
                        Icon(Icons.Filled.Delete, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Eliminar tarea", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun Etiqueta(texto: String) {
    Text(texto, color = TextoSecundario, fontSize = 12.sp, letterSpacing = 1.sp)
}

@Composable
private fun EstadoChip(completada: Boolean) {
    Surface(
        shape = RoundedCornerShape(50),
        color = if (completada) ChipCompletada else ChipPendiente
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (completada) {
                Icon(
                    Icons.Filled.CheckCircle,
                    contentDescription = null,
                    tint = TextoPrincipal,
                    modifier = Modifier.size(16.dp)
                )
            } else {
                Spacer(
                    Modifier
                        .size(14.dp)
                        .border(2.dp, TextoPrincipal, CircleShape)
                )
            }
            Spacer(Modifier.width(6.dp))
            Text(
                if (completada) "Completada" else "Pendiente",
                color = TextoPrincipal,
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp
            )
        }
    }
}