package br.dev.rastreialti.app.models

import kotlinx.serialization.Serializable


@Serializable
data class Motorista(
    val nome: String? = null,
    val sobrenome: String? = null
)