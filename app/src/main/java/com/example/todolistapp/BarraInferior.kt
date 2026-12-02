package com.example.todolistapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.todolistapp.ui.theme.BordeTarjeta
import com.example.todolistapp.ui.theme.FondoTarjeta
import com.example.todolistapp.ui.theme.Primario
import com.example.todolistapp.ui.theme.TextoSecundario

enum class Seccion { Inicio, Tareas, Otra }

@Composable
fun BarraInferior(
    seccion: Seccion,
    onInicio: () -> Unit,
    onAgregar: () -> Unit,
    onTareas: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(start = 20.dp, end = 20.dp, bottom = 16.dp)
            .height(84.dp)
    ) {
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(64.dp),
            shape = RoundedCornerShape(24.dp),
            color = FondoTarjeta,
            border = BorderStroke(1.dp, BordeTarjeta)
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ItemBarra("Inicio", Icons.Filled.Home, seccion == Seccion.Inicio, onInicio)
                Spacer(Modifier.width(60.dp))
                ItemBarra("Tareas", Icons.AutoMirrored.Filled.List, seccion == Seccion.Tareas, onTareas)
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .size(60.dp)
                .shadow(8.dp, CircleShape)
                .clip(CircleShape)
                .background(Primario)
                .clickable(onClick = onAgregar),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Agregar tarea",
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
private fun ItemBarra(
    texto: String,
    icono: ImageVector,
    activo: Boolean,
    onClick: () -> Unit
) {
    val color = if (activo) Primario else TextoSecundario
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icono, contentDescription = texto, tint = color, modifier = Modifier.size(22.dp))
        Text(texto, color = color, style = MaterialTheme.typography.labelSmall)
    }
}