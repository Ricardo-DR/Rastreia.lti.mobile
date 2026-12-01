package br.dev.rastreialti.app.models

import kotlinx.serialization.Serializable

@Serializable
data class Etapa(
    val id: Long,
    val caminhao: Caminhao? = null,
    val carreta: Carreta? = null,
    val motorista: Motorista? = null,
    val proximaParada: String? = null,
    val ultimaLocalidade: String? = null,
    val observacoes: String? = null,
    val criadoEm: String? = null,
    val atualizadoEm: String? = null
)