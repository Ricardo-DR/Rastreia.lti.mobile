package br.dev.rastreialti.app.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.dev.rastreialti.app.conexao.RetrofitClient
import br.dev.rastreialti.app.models.SolicitacaoCargaRequest
import kotlinx.coroutines.launch

class SolicitacaoViewModel : ViewModel() {

    var origem by mutableStateOf("")
    var destinoFinal by mutableStateOf("")
    var invoices by mutableStateOf("")
    var notasFiscais by mutableStateOf("")
    var pedidos by mutableStateOf("")

    var carregando by mutableStateOf(false)
    var erro by mutableStateOf<String?>(null)

    private fun separarLista(texto: String): List<String> =
        texto.split(",").map { it.trim() }.filter { it.isNotBlank() }

    fun enviarSolicitacao(
        onSucesso: () -> Unit,
        onSessaoExpirada: () -> Unit = {}
    ) {
        val listaInvoices = separarLista(invoices)
        val listaPedidos = separarLista(pedidos)
        val listaNotas = separarLista(notasFiscais)

        if (origem.isBlank() || destinoFinal.isBlank() || listaInvoices.isEmpty() || listaPedidos.isEmpty()) {
            erro = "Preencha origem, destino, invoices e pedidos"
            return
        }

        viewModelScope.launch {
            carregando = true
            erro = null
            try {
                val resposta = RetrofitClient.apiService.solicitarCarga(
                    authHeader = "Bearer ${RetrofitClient.token}",
                    request = SolicitacaoCargaRequest(
                        origem = origem.trim(),
                        destinoFinal = destinoFinal.trim(),
                        numerosNfe = listaNotas,
                        numerosPo = listaPedidos,
                        numerosInvoice = listaInvoices
                    )
                )

                when {
                    resposta.isSuccessful -> {
                        origem = ""
                        destinoFinal = ""
                        invoices = ""
                        notasFiscais = ""
                        pedidos = ""
                        onSucesso()
                    }
                    resposta.code() == 401 -> {
                        RetrofitClient.token = ""
                        erro = "Sessão expirada"
                        onSessaoExpirada()
                    }
                    else -> {
                        val msg = resposta.errorBody()?.string()?.takeIf { it.isNotBlank() }
                        erro = msg ?: "Erro ao solicitar carga (${resposta.code()})"
                    }
                }
            } catch (_: Exception) {
                erro = "Sem conexão com o servidor"
            } finally {
                carregando = false
            }
        }
    }
}
