package br.dev.rastreialti.app.models

import kotlinx.serialization.Serializable

@Serializable
data class Carreta(
    val placa: String? = null,
    val tipo: String? = null,
    val pesoMax: Double? = null,
    val metragem: Double? = null
)