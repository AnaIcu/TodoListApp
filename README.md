# TodoListApp

Aplicación móvil para Android que funciona como una herramienta sencilla para gestionar tareas pendientes. Permite agregar tareas, listarlas, marcarlas como completadas, eliminarlas y consultar el detalle de cada una.

Proyecto del curso **Introducción al Desarrollo de Aplicaciones Móviles**, Técnico en Desarrollo de Software, Universidad Galileo.

**Autora:** Ana Icú

---

## Funcionalidades

- **Inicio:** muestra un resumen con la cantidad de tareas pendientes y completadas, y las próximas tareas pendientes con acceso rápido a "Ver todas".
- **Agregar tareas:** formulario con nombre, descripción y tipo de tarea (Trabajo, Casa o Negocios).
- **Lista de tareas:** muestra en una sola pantalla las tareas pendientes y las completadas. Permite marcar una tarea como completada (o devolverla a pendiente) y eliminarla.
- **Detalle de tarea:** al tocar una tarea se muestran su estado, título, descripción y tipo. Desde ahí se puede marcar como completada o pendiente, y eliminarla.
- **Conservación de datos:** las tareas se guardan en el teléfono y se mantienen al cerrar y volver a abrir la aplicación.

## Tecnologías

- Android Studio
- Kotlin
- Jetpack Compose (interfaz)
- SharedPreferences (almacenamiento local de las tareas)

## Estructura del proyecto

Los archivos principales están en `app/src/main/java/com/example/todolistapp/`:

| Archivo | Descripción |
| --- | --- |
| `MainActivity.kt` | Punto de entrada de la aplicación y navegación entre pantallas. |
| `Tarea.kt` | Modelo de la tarea, tipos de tarea y repositorio que guarda y carga las tareas. |
| `InicioScreen.kt` | Pantalla de inicio con el resumen de tareas. |
| `AgregarTareaScreen.kt` | Pantalla para agregar una nueva tarea. |
| `ListaTareasScreen.kt` | Pantalla con la lista de tareas pendientes y completadas. |
| `DetalleTareaScreen.kt` | Pantalla con el detalle de una tarea. |
| `BarraInferior.kt` | Barra de navegación inferior (Inicio, agregar y Tareas). |
| `Componentes.kt` | Componentes reutilizables: encabezado, tarjetas de resumen y tarjeta de tarea. |
| `ui/theme/Theme.kt` | Colores y tema de la aplicación. |

## Cómo probar la aplicación

### Opción A: instalar el APK en un celular Android

1. Copia el archivo `app-debug.apk` al celular.
2. Ábrelo desde el administrador de archivos.
3. Si Android lo solicita, permite la instalación de aplicaciones de origen desconocido.
4. Toca **Instalar** y luego **Abrir**.

### Opción B: ejecutar el proyecto desde Android Studio

1. Clona el repositorio:

   ```
   git clone https://github.com/AnaIcu/TodoListApp.git
   ```

2. En Android Studio, elige **File > Open** y selecciona la carpeta del proyecto.
3. Espera a que termine la sincronización de Gradle.
4. Selecciona un emulador o un celular conectado y presiona el botón verde **Run**.

### Pasos sugeridos para probar

1. Abre la aplicación: Inicio muestra 0 tareas pendientes y 0 completadas.
2. Toca el botón **+**, llena el formulario y guarda varias tareas de distintos tipos.
3. Revisa el resumen de Inicio y la sección "Próximas".
4. Entra a **Tareas** y completa una tarea con el círculo: pasa a la sección COMPLETADAS.
5. Elimina una tarea con el ícono de papelera.
6. Toca una tarea para ver su detalle, márcala como completada o pendiente, o elimínala.
7. Cierra la aplicación por completo y ábrela de nuevo: las tareas se conservan.
