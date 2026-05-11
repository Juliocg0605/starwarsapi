package com.example.starwarsapi.ui2

import com.example.starwarsapi.model.Personaje

sealed class EstadoUI {

    object Cargando : EstadoUI()

    data class Exito(
        val personajes: List<Personaje>
    ) : EstadoUI()

    data class Error(
        val mensaje: String
    ) : EstadoUI()
}