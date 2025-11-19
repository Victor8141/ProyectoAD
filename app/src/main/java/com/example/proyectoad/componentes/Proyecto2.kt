package com.example.proyectoad.componentes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Badge
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material3.BadgedBox
enum class Priority { ALTA, MEDIA, BAJA }

data class Tarea(
    val id: Int,
    val titulo: String,
    var completada: Boolean = false,
    var prioridad: Priority = Priority.MEDIA
)
@Composable
fun TareaCard(tarea: Tarea, onUpdate: (Tarea) -> Unit) {

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { expanded = true },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            BadgedBox(
                badge = {
                    Badge(
                        containerColor = when (tarea.prioridad) {
                            Priority.ALTA -> Color.Red
                            Priority.MEDIA -> Color.Yellow
                            Priority.BAJA -> Color.Green
                        }
                    )
                }
            ) {Icon(modifier = Modifier
                .width(30.dp)
                .height(30.dp),
                imageVector = Icons.Default.MoreVert,
                contentDescription = "Home"
            )}

            Spacer(Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Text(tarea.titulo)
                Text(text = "Prioridad: ${tarea.prioridad}")
            }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {


                    DropdownMenuItem(
                        text = { Text(if (!tarea.completada) "Marcar como completada" else "Marcar como pendiente") },
                        onClick = {
                            onUpdate(tarea.copy(completada = !tarea.completada))
                            expanded = false
                        }
                    )

                    DropdownMenuItem(
                        text = { Text("Prioridad Alta") },
                        onClick = {
                            onUpdate(tarea.copy(prioridad = Priority.ALTA))
                            expanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Prioridad Media") },
                        onClick = {
                            onUpdate(tarea.copy(prioridad = Priority.MEDIA))
                            expanded = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Prioridad Baja") },
                        onClick = {
                            onUpdate(tarea.copy(prioridad = Priority.BAJA))
                            expanded = false
                        }
                    )
                }
            }
        }
    }

@Composable
fun MyListaTareas() {

    var tareas by remember {
        mutableStateOf(
            listOf(
                Tarea(1, "Comprar comida", completada = false, prioridad = Priority.ALTA),
                Tarea(2, "Hacer ejercicio", completada = true, prioridad = Priority.MEDIA),
                Tarea(3, "Estudiar Kotlin", completada = false, prioridad = Priority.BAJA)
            )
        )
    }
    Column(Modifier.padding(16.dp)) {

        Text("Tareas Pendientes")

        tareas.filter { !it.completada }.forEach { tarea ->
            TareaCard(
                tarea = tarea,
                onUpdate = { updated ->
                    tareas = tareas.map { if (it.id == updated.id) updated else it }
                }
            )
        }
        Divider(Modifier.padding(vertical = 12.dp))
        Text("Tareas Completadas")
        tareas.filter { it.completada }.forEach { tarea ->
            TareaCard(
                tarea = tarea,
                onUpdate = { updated ->
                    tareas = tareas.map { if (it.id == updated.id) updated else it }
                }
            )
        }
    }
}
