package com.example.proyectoad.componentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp

@Composable
fun Myproyecto(){
    var mostrarAlertaConfirmacion by remember { mutableStateOf(false) }
    var mostrarAlertaEliminacion by remember { mutableStateOf(false) }
    var mostrarAlertaImportante by remember { mutableStateOf(false) }
    var mostrarAlertaAutentificacion by remember { mutableStateOf(false) }
    var mostrarAlertaError by remember { mutableStateOf(false) }
    var texto by remember {mutableStateOf("")}
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(30.dp), verticalArrangement = Arrangement.Center){
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(40.dp),
            horizontalArrangement = Arrangement.Center){
            Button(
                onClick = {mostrarAlertaConfirmacion = true
                    },
                modifier = Modifier.height(50.dp)){
                Text("boton1")
            }
            if(mostrarAlertaConfirmacion){
                MyAlerta("Confirmación de Acción",
                    "¿Estás seguro de que deseas continuar con la acción?",
                    "Si",
                    "No",
                    onConfirm = {texto = "Acción Confirmada"},
                    onDismissRequest = {mostrarAlertaConfirmacion = false})
            }
        }
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(40.dp),
            horizontalArrangement = Arrangement.Center){
            Button(
                onClick = {mostrarAlertaEliminacion = true},
                modifier = Modifier.height(50.dp)){
                Text("boton2")
            }
            if(mostrarAlertaEliminacion){
                MyAlerta("Eliminar Elemento",
                    "Esta acción es irreversible. ¿Deseas eliminar este elemento?",
                    "Eliminar",
                    "Cancelar",
                    onConfirm = {texto = " eliminación exitosa"},
                    onDismissRequest = {mostrarAlertaEliminacion = false})
            }
        }
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(40.dp),
            horizontalArrangement = Arrangement.Center){
            Button(
                onClick = {mostrarAlertaImportante= true},
                modifier = Modifier.height(50.dp)){
                Text("boton3")
            }
            if(mostrarAlertaImportante){
                MyAlerta("Aviso Importante",
                    "Recuerda que los cambios realizados no se pueden deshacer.",
                    "Entendido",
                    "",
                    onConfirm = {mostrarAlertaImportante = false},
                    onDismissRequest = {mostrarAlertaImportante = false})
            }
        }
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(40.dp),
            horizontalArrangement = Arrangement.Center){
            Button(
                onClick = {mostrarAlertaAutentificacion = true},
                modifier = Modifier.height(50.dp)){
                Text("boton4")
            }
            if(mostrarAlertaAutentificacion){
                MyAlerta("Requiere Autenticación",
                    "Para continuar, necesitas autenticarte de nuevo.",
                    "Autenticar",
                    "Cancelar",
                    onConfirm = {texto = "Usuario Autenticado"},
                    onDismissRequest = {mostrarAlertaAutentificacion = false})
            }
        }
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(40.dp),
            horizontalArrangement = Arrangement.Center){
            Button(
                onClick = {mostrarAlertaError = true},
                modifier = Modifier.height(50.dp)){
                Text("boton5")
            }
            if(mostrarAlertaError){
                MyAlerta("Error Crítico",
                    "Se ha producido un error crítico. ¿Deseas intentar nuevamente?",
                    "Reintentar",
                    "Cancelar",
                    onConfirm = {texto = "Intento de Reintento"},
                    onDismissRequest = {mostrarAlertaError = false})
            }
        }
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(40.dp),
            horizontalArrangement = Arrangement.Center){
            Text(texto)
        }


    }
}



@Composable
fun MyAlerta(
    titulo: String,
    mensaje: String,
    textoBotonConfirmar: String,
    textoBotonCancelar: String,
    onConfirm: () -> Unit,
    onDismissRequest: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text(text = titulo) },
        text = { Text(text = mensaje) },
        confirmButton = {
            TextButton(
                onClick = {
                    onConfirm()
                    onDismissRequest()
                }
            ) {
                Text(textoBotonConfirmar)
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    onDismissRequest()
                }
            ) {
                Text(textoBotonCancelar)
            }
        }
    )
}


