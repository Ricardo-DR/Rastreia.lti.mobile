package br.dev.rastreialti.app.models

import kotlinx.serialization.Serializable

@Serializable
data class Carga(
    val id: Long,
    val idLti: String? = null,
    val origem: String? = null,
    val destinoFinal: String? = null,
    val pesoTotal: Double? = null,
    val localidade: String? = null,
    val status: StatusLogistica,
    val criadoEm: String? = null,
    val atualizadoEm: String? = null,
    val invoices: List<String> = emptyList(),
    val notas: List<Nota> = emptyList(),
    val pedidos: List<String> = emptyList(),
    val etapas: List<Etapa> = emptyList()
)

@Serializable
data class Nota(
    val numero: String,
    val serie: String? = null
)

@Serializable
data class SolicitacaoCargaRequest(
    val origem: String,
    val destinoFinal: String,
    val numerosNfe: List<String> = emptyList(),
    val numerosPo: List<String>,
    val numerosInvoice: List<String>
)