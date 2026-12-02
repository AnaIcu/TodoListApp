package com.example.todolistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.todolistapp.ui.theme.TodoListAppTheme

sealed class Pantalla {
    object Inicio : Pantalla()
    object Agregar : Pantalla()
    object Lista : Pantalla()
    data class Detalle(val id: Int, val volverA: Pantalla) : Pantalla()
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        RepositorioTareas.iniciar(this)
        setContent {
            TodoListAppTheme {
                var pantalla by remember { mutableStateOf<Pantalla>(Pantalla.Inicio) }

                BackHandler(enabled = pantalla != Pantalla.Inicio) {
                    val actual = pantalla
                    pantalla = if (actual is Pantalla.Detalle) actual.volverA else Pantalla.Inicio
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        BarraInferior(
                            seccion = when (pantalla) {
                                is Pantalla.Inicio -> Seccion.Inicio
                                is Pantalla.Agregar -> Seccion.Otra
                                else -> Seccion.Tareas
                            },
                            onInicio = { pantalla = Pantalla.Inicio },
                            onAgregar = { pantalla = Pantalla.Agregar },
                            onTareas = { pantalla = Pantalla.Lista }
                        )
                    }
                ) { innerPadding ->
                    val modifier = Modifier.padding(innerPadding)

                    when (val actual = pantalla) {
                        is Pantalla.Inicio -> InicioScreen(
                            onListaClick = { pantalla = Pantalla.Lista },
                            onTareaClick = { id -> pantalla = Pantalla.Detalle(id, Pantalla.Inicio) },
                            modifier = modifier
                        )
                        is Pantalla.Agregar -> AgregarTareaScreen(
                            onGuardada = { pantalla = Pantalla.Inicio },
                            modifier = modifier
                        )
                        is Pantalla.Lista -> ListaTareasScreen(
                            onTareaClick = { id -> pantalla = Pantalla.Detalle(id, Pantalla.Lista) },
                            modifier = modifier
                        )
                        is Pantalla.Detalle -> DetalleTareaScreen(
                            tareaId = actual.id,
                            onVolver = { pantalla = Pantalla.Lista },
                            modifier = modifier
                        )
                    }
                }
            }
        }
    }
}