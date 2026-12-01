package br.dev.rastreialti.app.models

import kotlinx.serialization.Serializable

@Serializable
enum class StatusLogistica(val label: String) {
    ABERTO("Pendente"),
    EM_ANDAMENTO("Em viagem"),
    ENTREGUE("Concluída"),
    CANCELADO("Cancelado")
}