package com.example.starwarsapi.ui2

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.starwarsapi.repository.PersonajeRepository
import kotlinx.coroutines.launch

class PersonajeViewModel : ViewModel() {

    var estado = mutableStateOf<EstadoUI>(
        EstadoUI.Cargando
    )
        private set

    private val repository =
        PersonajeRepository()

    init {
        cargarPersonajes()
    }

    private fun cargarPersonajes() {

        viewModelScope.launch {

            try {

                val personajes =
                    repository.obtenerPersonajes()

                estado.value =
                    EstadoUI.Exito(personajes)

            } catch (e: Exception) {

                estado.value =
                    EstadoUI.Error(
                        "Error al cargar datos"
                    )
            }
        }
    }
}