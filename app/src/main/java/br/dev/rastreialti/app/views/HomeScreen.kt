package br.dev.rastreialti.app.views

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.dev.rastreialti.app.models.Carga
import br.dev.rastreialti.app.models.Etapa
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
import br.dev.rastreialti.app.viewModels.HomeViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(),
    onLogout: () -> Unit = {},
    onCargaClick: (Long) -> Unit = {},

    emViagemCount: Int = viewModel.cargas.count {
        it.status == StatusLogistica.EM_ANDAMENTO
    },
    pendenteCount: Int = viewModel.cargas.count {
        it.status == StatusLogistica.ABERTO

    },
    concluidaCount: Int = viewModel.cargas.count {
        it.status == StatusLogistica.ENTREGUE

    },

    busca: String = viewModel.busca,
    onBuscaChange: (String) -> Unit = viewModel::onBuscaChange,
    filtros: List<String> = viewModel.filtros,
    filtroSelecionado: String = viewModel.filtroSelecionado,
    onFiltroChange: (String) -> Unit = viewModel::onFiltroChange,
    cargas: List<Carga> = viewModel.cargasFiltradas,
) {
    val focusManager = LocalFocusManager.current

    LaunchedEffect(Unit) {
        viewModel.carregarCargas( onSessaoExpirada = onLogout )
    }

    MenuHamburguer(
        titulo = "Minhas cargas",
        rotaAtual = RotaMenu.DASHBOARD,
        onLogout = onLogout,
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .pointerInput(Unit) { detectTapGestures(onTap = { focusManager.clearFocus() }) }
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ResumoCard(
                    titulo = "Em viagem",
                    quantidade = emViagemCount,
                    corFundo = corEmViagemFundo,
                    corLetra = corEmViagemLetra,
                    modifier = Modifier.weight(1f)
                )
                ResumoCard(
                    titulo = "Pendente",
                    quantidade = pendenteCount,
                    corFundo = corPendenteFundo,
                    corLetra = corPendenteLetra,
                    modifier = Modifier.weight(1f)
                )
                ResumoCard(
                    titulo = "Concluída",
                    quantidade = concluidaCount,
                    corFundo = corConcluidaFundo,
                    corLetra = corConcluidaLetra,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = busca,
                onValueChange = onBuscaChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(
                        text = "Buscar por PO, NF, invoice ou cidade",
                        color = corCinza,
                        fontSize = 14.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Buscar",
                        tint = corCinza,
                        modifier = Modifier.size(20.dp)
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = corBranca,
                    unfocusedContainerColor = corBranca,
                    focusedBorderColor = corAzulao,
                    unfocusedBorderColor = corBranca,
                    focusedTextColor = corAzulao,
                    unfocusedTextColor = corAzulao,
                    cursorColor = corAzulao
                )
            )

            Spacer(modifier = Modifier.height(14.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(filtros) { filtro ->
                    FiltroItem(
                        texto = filtro,
                        selecionado = filtro == filtroSelecionado,
                        onClick = { onFiltroChange(filtro) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (viewModel.carregando) CircularProgressIndicator()

            viewModel.erro?.let { mensagemErro ->
                Text(
                    text = mensagemErro,
                    color = Color.Red,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            if (!viewModel.carregando && viewModel.erro == null && cargas.isEmpty()) {
                Text(
                    text = "Nenhuma carga encontrada.",
                    color = corCinza,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(cargas, key = { it.id }) { carga ->
                    CargaItemCard(
                        carga = carga,
                        onClick = { onCargaClick(carga.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ResumoCard(
    titulo: String,
    quantidade: Int,
    corFundo: Color,
    corLetra: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(corFundo)
            .padding(12.dp)
    ) {
        Text(
            text = titulo,
            color = corLetra,
            fontSize = 12.sp,
            maxLines = 1
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = quantidade.toString(),
            color = corLetra,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun FiltroItem(
    texto: String,
    selecionado: Boolean,
    onClick: () -> Unit
) {
    val bgColor = if (selecionado) corAzulao else corBranca
    val textColor = if (selecionado) corBranca else corAzulao

    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(bgColor)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = texto,
            color = textColor,
            fontSize = 13.sp,
            fontWeight = if (selecionado) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

@Composable
fun CargaItemCard(
    carga: Carga,
    onClick: () -> Unit
) {
    val status = carga.status

    val (corFundo, corLetra) = when (status) {
        StatusLogistica.EM_ANDAMENTO -> corEmViagemFundo to corEmViagemLetra
        StatusLogistica.ABERTO -> corPendenteFundo to corPendenteLetra
        StatusLogistica.ENTREGUE -> corConcluidaFundo to corConcluidaLetra
        else -> corQuaseBranca to corCinza
    }

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = corBranca),
        border = BorderStroke(1.dp, corQuaseBranca)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
            Text(
                text = carga.pedidos.joinToString(", ").ifBlank { carga.idLti.orEmpty().ifBlank { "Carga #${carga.id}" } },
                color = corAzulao,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(corFundo)
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = status.label,
                        color = corLetra,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            val nfTexto = carga.notas.joinToString(", ") { it.numero }.ifBlank { "-" }
            val invTexto = carga.invoices.joinToString(", ").ifBlank { "-" }

            Text(
                text = "NF $nfTexto - Inv $invTexto",
                color = corCinza,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = carga.origem.orEmpty().ifBlank { "-" },
                    color = corAzulao,
                    fontSize = 13.sp
                )
                Text(
                    text = carga.destinoFinal.orEmpty().ifBlank { "-" },
                    color = corAzulao,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Localidade atual: ${carga.localidade.orEmpty().ifBlank { "-" }}",
                color = corCinza,
                fontSize = 12.sp
            )
        }
    }
}

