package com.example.controlmaterias

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModelProvider
import com.example.controlmaterias.viewmodel.MateriasViewModel
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel = ViewModelProvider(this)[MateriasViewModel::class.java]

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ControlMateriasScreen(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun ControlMateriasScreen(viewModel: MateriasViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .statusBarsPadding()
    ) {
        Text(
            text = "Control de Materias",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Tarjeta de resumen (Promedio y conteo)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                val promedioTexto = String.format(Locale.US, "%.1f", viewModel.promedioGeneral)
                Text(
                    text = "Promedio General: $promedioTexto",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Aprobadas: ${viewModel.totalAprobadas}  |  En riesgo (<70): ${viewModel.totalEnRiesgo}",
                    fontSize = 14.sp
                )
            }
        }

        // Formulario para agregar materia y calificacion
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = viewModel.nombreInput,
                onValueChange = { viewModel.actualizarNombre(it) },
                placeholder = { Text("Materia") },
                modifier = Modifier.weight(1.5f),
                singleLine = true
            )
            Spacer(modifier = Modifier.width(8.dp))
            OutlinedTextField(
                value = viewModel.calificacionInput,
                onValueChange = { viewModel.actualizarCalificacion(it) },
                placeholder = { Text("0-100") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.weight(0.9f),
                singleLine = true
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { viewModel.agregarMateria() },
                modifier = Modifier.height(56.dp)
            ) {
                Text("+", fontSize = 22.sp)
            }
        }

        // Mensaje de error de validacion
        if (viewModel.mensajeError != null) {
            Text(
                text = viewModel.mensajeError!!,
                color = Color.Red,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 6.dp)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Filtros
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Todas", "Aprobadas", "En riesgo").forEach { opcion ->
                val seleccionado = viewModel.filtroActual == opcion
                if (seleccionado) {
                    Button(
                        onClick = { viewModel.cambiarFiltro(opcion) },
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(0.dp)
                    ) { Text(opcion, fontSize = 13.sp) }
                } else {
                    OutlinedButton(
                        onClick = { viewModel.cambiarFiltro(opcion) },
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(0.dp)
                    ) { Text(opcion, fontSize = 13.sp) }
                }
            }
        }

        // Lista de materias
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(viewModel.materiasFiltradas, key = { it.id }) { materia ->
                val colorEstado = if (materia.aprobada) Color(0xFF2E7D32) else Color(0xFFC62828)
                val textoEstado = if (materia.aprobada) "Aprobada" else "En riesgo"

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = materia.nombre,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "Calificacion: ${materia.calificacion}  •  $textoEstado",
                                fontSize = 14.sp,
                                color = colorEstado
                            )
                        }
                        TextButton(onClick = { viewModel.eliminarMateria(materia.id) }) {
                            Text("X", color = Color.Red, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}