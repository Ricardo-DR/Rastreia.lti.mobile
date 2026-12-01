package br.dev.rastreialti.app.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import br.dev.rastreialti.app.conexao.RetrofitClient
import br.dev.rastreialti.app.models.Carga
import br.dev.rastreialti.app.models.Etapa
import br.dev.rastreialti.app.models.StatusLogistica
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    var cargas by mutableStateOf<List<Carga>>(emptyList())
    var carregando by mutableStateOf(false)
    var erro by mutableStateOf<String?>(null)
    var etapas by mutableStateOf<List<Etapa>>(emptyList())
    var busca by mutableStateOf("")
    var filtroSelecionado by mutableStateOf("Todas")
    val filtros = listOf("Todas", "Em viagem", "Pendente", "Concluída")

    val cargasFiltradas: List<Carga>
        get() = cargas.filter { carga ->
            val filtroSelecionado = when (filtroSelecionado) {
                "Em viagem" -> carga.status == StatusLogistica.EM_ANDAMENTO
                "Pendente" -> carga.status == StatusLogistica.ABERTO
                "Concluída" -> carga.status == StatusLogistica.ENTREGUE
                else -> true
            }
            val termo = busca.trim()
            val buscaDigitada = termo.isBlank() ||
                    carga.idLti.orEmpty().contains(termo, ignoreCase = true) ||
                    carga.pedidos.any { it.contains(termo, ignoreCase = true) } ||
                    carga.invoices.any { it.contains(termo, ignoreCase = true) } ||
                    carga.notas.any { it.numero.contains(termo, ignoreCase = true) }
            filtroSelecionado && buscaDigitada
        }


    fun carregarCargas(onSessaoExpirada: ()-> Unit = {}){
        viewModelScope.launch {
            carregando = true
            erro = null
            try {
               cargas = RetrofitClient.apiService.listarCargas("Bearer ${RetrofitClient.token}")
            } catch (e: retrofit2.HttpException){
                if (e.code() == 401){
                    RetrofitClient.token = ""
                    erro = "Sessão expirada"
                    onSessaoExpirada()
                } else {
                    erro = "Erro ao carregar cargas (${e.code()})"
                }
            } catch (e: Exception){
                erro = "Erro: ${e.localizedMessage ?: "Sem conexão com o servidor"}"
            } finally {
                carregando = false
            }
        }
    }


    fun onBuscaChange(novaBusca: String) {
        busca = novaBusca
    }

    fun onFiltroChange(novoFiltro: String) {
        filtroSelecionado = novoFiltro
    }

}