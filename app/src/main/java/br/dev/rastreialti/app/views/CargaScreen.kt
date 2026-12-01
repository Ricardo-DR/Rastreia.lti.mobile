package br.dev.rastreialti.app.views

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.dev.rastreialti.app.models.Caminhao
import br.dev.rastreialti.app.models.Carga
import br.dev.rastreialti.app.models.Carreta
import br.dev.rastreialti.app.models.Etapa
import br.dev.rastreialti.app.models.Motorista
import br.dev.rastreialti.app.models.Nota
import br.dev.rastreialti.app.models.StatusLogistica
import br.dev.rastreialti.app.ui.theme.corAzulao
import br.dev.rastreialti.app.ui.theme.corBranca
import br.dev.rastreialti.app.ui.theme.corCinza
import br.dev.rastreialti.app.ui.theme.corConcluidaFundo
import br.dev.rastreialti.app.ui.theme.corConcluidaLetra
import br.dev.rastreialti.app.ui.theme.corEmViagemFundo
import br.dev.rastreialti.app.ui.theme.corEmViagemLetra
import br.dev.rastreialti.app.ui.theme.corPendenteFundo
import br.dev.rastreialti.app.ui.theme.corPendenteLetra
import br.dev.rastreialti.app.ui.theme.corQuaseBranca
import br.dev.rastreialti.app.viewModels.CargaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CargaScreen(
    cargaId: Long,
    viewModel: CargaViewModel = viewModel(),
    onVoltar: () -> Unit = {},
    carga: Carga? = viewModel.cargaCompleta
) {
    LaunchedEffect(cargaId) {
        if (cargaId > 0L) {
            viewModel.carregarCargaCompleta(cargaId)
        }
    }

    Scaffold(
        containerColor = corQuaseBranca,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Detalhes da carga",
                        color = corAzulao,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onVoltar) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = corAzulao
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = corBranca
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                viewModel.carregando -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = corAzulao
                    )
                }

                viewModel.erro != null -> {
                    Text(
                        text = viewModel.erro!!,
                        color = Color.Red,
                        fontSize = 18.sp,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(24.dp)
                    )
                }

                carga != null -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            ResumoCarga(carga = carga)
                        }

                        item {
                            DocumentosCarga(carga = carga)
                        }

                        item {
                            Text(
                                text = "Etapas (${carga.etapas.size})",
                                color = corAzulao,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }

                        if (carga.etapas.isEmpty()) {
                            item {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = corBranca),
                                    border = BorderStroke(1.dp, corCinza)
                                ) {
                                    Text(
                                        text = "Nenhuma etapa registrada ainda.",
                                        color = corCinza,
                                        fontSize = 14.sp,
                                        modifier = Modifier.padding(16.dp)
                                    )
                                }
                            }
                        } else {
                            val etapasOrdenadas = carga.etapas.sortedByDescending { it.id }
                            itemsIndexed(etapasOrdenadas, key = { _, etapa -> etapa.id }) { index, etapa ->
                                EtapaCard(numero = etapasOrdenadas.size - index, etapa = etapa)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ResumoCarga(carga: Carga) {
    val (corBadgeFundo, corBadgeLetra) = when (carga.status) {
        StatusLogistica.EM_ANDAMENTO -> corEmViagemFundo to corEmViagemLetra
        StatusLogistica.ABERTO -> corPendenteFundo to corPendenteLetra
        StatusLogistica.ENTREGUE -> corConcluidaFundo to corConcluidaLetra
        StatusLogistica.CANCELADO -> Color(0xFFF3F4F6) to corCinza
    }

    val linhas = listOf(
        "Origem" to carga.origem.orEmpty().ifBlank { "-" },
        "Destino final" to carga.destinoFinal.orEmpty().ifBlank { "-" },
        "Localidade atual" to carga.localidade.orEmpty().ifBlank { "-" },
        "Peso total" to (carga.pesoTotal?.let { "$it kg" } ?: "-")
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = corBranca),
        border = BorderStroke(1.dp, corCinza)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = carga.idLti.orEmpty().ifBlank { "Carga #${carga.id}" },
                    color = corAzulao,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(corBadgeFundo)
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = carga.status.label,
                        color = corBadgeLetra,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = corCinza)
            Spacer(modifier = Modifier.height(12.dp))

            linhas.forEach { (label, valor) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = label, color = corCinza, fontSize = 13.sp)
                    Text(text = valor, color = corAzulao, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
private fun DocumentosCarga(carga: Carga) {
    val pos = carga.pedidos.joinToString(", ").ifBlank { "-" }
    val nfs = carga.notas.joinToString(", ") { nota ->
        if (nota.serie.isNullOrBlank()) nota.numero else "${nota.numero} (Série ${nota.serie})"
    }.ifBlank { "-" }
    val invoices = carga.invoices.joinToString(", ").ifBlank { "-" }

    val linhas = listOf(
        "POs" to pos,
        "Notas Fiscais" to nfs,
        "Invoices" to invoices
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = corBranca),
        border = BorderStroke(1.dp, corCinza)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Documentos",
                color = corAzulao,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            linhas.forEach { (label, valor) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = label, color = corCinza, fontSize = 13.sp)
                    Text(text = valor, color = corAzulao, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
private fun EtapaCard(numero: Int, etapa: Etapa) {
    val nomeMotorista = listOfNotNull(
        etapa.motorista?.nome,
        etapa.motorista?.sobrenome
    ).joinToString(" ").ifBlank { "-" }

    val caminhaoTexto = etapa.caminhao?.let {
        listOfNotNull(it.placa, it.marca, it.modelo).joinToString(" - ")
    }?.ifBlank { "-" } ?: "-"

    val carretaTexto = etapa.carreta?.let {
        listOfNotNull(it.placa, it.tipo).joinToString(" - ")
    }?.ifBlank { "-" } ?: "-"

    val linhas = buildList {
        add("Motorista" to nomeMotorista)
        add("Caminhão" to caminhaoTexto)
        add("Carreta" to carretaTexto)
        add("Última localidade" to etapa.ultimaLocalidade.orEmpty().ifBlank { "-" })
        add("Próxima parada" to etapa.proximaParada.orEmpty().ifBlank { "-" })
        if (!etapa.observacoes.isNullOrBlank()) {
            add("Observações" to etapa.observacoes)
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = corBranca),
        border = BorderStroke(1.dp, corCinza)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Etapa $numero",
                color = corAzulao,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            linhas.forEach { (label, valor) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = label, color = corCinza, fontSize = 13.sp)
                    Text(text = valor, color = corAzulao, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

