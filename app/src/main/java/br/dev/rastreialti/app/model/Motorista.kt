package br.dev.rastreialti.app.model


data class Motorista(
    val id: Int,
    val nome: String,
    val cpf: String,
    val status: StatusMotorista
)