package com.example.todolistapp

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todolistapp.ui.theme.BordeDetalle
import com.example.todolistapp.ui.theme.FondoTarjeta
import com.example.todolistapp.ui.theme.Primario
import com.example.todolistapp.ui.theme.TextoPrincipal
import com.example.todolistapp.ui.theme.TextoSecundario
import com.example.todolistapp.ui.theme.TextoSobrePrimario

@Composable
fun AgregarTareaScreen(onGuardada: () -> Unit, modifier: Modifier = Modifier) {
    var nombre by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf(TipoTarea.Trabajo) }

    val coloresCampo = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = Primario,
        unfocusedBorderColor = BordeDetalle,
        focusedLabelColor = Primario,
        unfocusedLabelColor = TextoSecundario,
        cursorColor = Primario,
        focusedContainerColor = FondoTarjeta,
        unfocusedContainerColor = FondoTarjeta
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Encabezado("Nueva", "Agregar tarea")

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = coloresCampo,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción") },
            minLines = 3,
            shape = RoundedCornerShape(16.dp),
            colors = coloresCampo,
            modifier = Modifier.fillMaxWidth()
        )

        Text("TIPO", color = TextoSecundario, fontSize = 12.sp, letterSpacing = 1.sp)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TipoTarea.values().forEach { opcion ->
                val seleccionado = tipo == opcion
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (seleccionado) Primario else FondoTarjeta,
                    border = BorderStroke(1.dp, if (seleccionado) Primario else BordeDetalle),
                    modifier = Modifier.clickable { tipo = opcion }
                ) {
                    Text(
                        opcion.name,
                        color = if (seleccionado) TextoSobrePrimario else TextoPrincipal,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                    )
                }
            }
        }

        Button(
            onClick = {
                RepositorioTareas.agregar(nombre, descripcion, tipo)
                onGuardada()
            },
            enabled = nombre.isNotBlank(),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth().height(52.dp)
        ) {
            Text("Guardar", fontWeight = FontWeight.Bold)
        }
    }
}