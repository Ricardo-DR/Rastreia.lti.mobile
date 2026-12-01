package br.dev.rastreialti.app.models

import kotlinx.serialization.Serializable

@Serializable
data class Caminhao(
    val placa: String? = null,
    val marca: String? = null,
    val modelo: String? = null
)
