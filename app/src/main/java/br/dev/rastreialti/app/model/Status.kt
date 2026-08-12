package br.dev.rastreialti.app.model

enum class StatusMotorista(val label: String) {
    DISPONIVEL("Disponível"),
    EM_VIAGEM("Em viagem"),
    INATIVO("Inativo")
}

enum class StatusVeiculo(val label: String) {
    DISPONIVEL("Disponível"),
    EM_VIAGEM("Em viagem"),
    MANUTENCAO("Em manutenção")
}

enum class StatusLogistica(val label: String) {
    PENDENTE("Pendente"),
    EM_VIAGEM("Em viagem"),
    CONCLUIDA("Concluída")
}
