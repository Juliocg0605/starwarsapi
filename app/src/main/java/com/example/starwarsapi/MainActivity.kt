package com.example.starwarsapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.starwarsapi.ui.theme.StarWarsAPITheme
import com.example.starwarsapi.ui2.EstadoUI
import com.example.starwarsapi.ui2.PersonajeViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            StarWarsAPITheme {

                PantallaPersonajes()
            }
        }
    }
}

@Composable
fun PantallaPersonajes(
    viewModel: PersonajeViewModel = viewModel()
) {

    val estado by viewModel.estado

    when (estado) {

        is EstadoUI.Cargando -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                CircularProgressIndicator()
            }
        }

        is EstadoUI.Error -> {

            val mensaje =
                (estado as EstadoUI.Error).mensaje

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(text = mensaje)
            }
        }

        is EstadoUI.Exito -> {

            val personajes =
                (estado as EstadoUI.Exito).personajes

            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {

                items(personajes) { personaje ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp)
                    ) {

                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {

                            AsyncImage(
                                model =
                                    "https://picsum.photos/200",
                                contentDescription = "Imagen",
                                modifier =
                                    Modifier.size(80.dp),
                                contentScale =
                                    ContentScale.Crop
                            )

                            Spacer(
                                modifier =
                                    Modifier.width(16.dp)
                            )

                            Text(
                                text = personaje.name,
                                style =
                                    MaterialTheme.typography.titleMedium
                            )
                        }
                    }
                }
            }
        }
    }
}