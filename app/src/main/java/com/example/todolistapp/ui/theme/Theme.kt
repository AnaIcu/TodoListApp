package com.example.todolistapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Primario = Color(0xFF465EC4)
val TextoSobrePrimario = Color(0xFFF7FAFF)
val FondoTarjeta = Color(0xFFF4F5FB)
val BordeTarjeta = Color(0xFFE5E8F7)
val FondoDetalle = Color(0xFFF0F2FA)
val BordeDetalle = Color(0xFFDEE2F4)
val TextoPrincipal = Color(0xFF2C2E33)
val TextoSecundario = Color(0xFF6F7178)
val ChipPendiente = Color(0xFFDADFF3)
val ChipCompletada = Color(0xFFB5E8D9)

private val Esquema = lightColorScheme(
    primary = Primario,
    onPrimary = TextoSobrePrimario,
    background = Color.White,
    surface = Color.White,
    onBackground = TextoPrincipal,
    onSurface = TextoPrincipal,
    onSurfaceVariant = TextoSecundario,
    surfaceVariant = FondoTarjeta,
    outlineVariant = BordeTarjeta
)

@Composable
fun TodoListAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = Esquema,
        typography = Typography,
        content = content
    )
}