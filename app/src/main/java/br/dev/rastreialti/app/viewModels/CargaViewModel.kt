package br.dev.rastreialti.app.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.dev.rastreialti.app.conexao.RetrofitClient
import br.dev.rastreialti.app.models.Carga
import kotlinx.coroutines.launch
import retrofit2.HttpException

class CargaViewModel: ViewModel() {
    var cargaCompleta by mutableStateOf<Carga?>(null)
    var carregando by mutableStateOf(false)
    var erro by mutableStateOf<String?>(null)

    fun carregarCargaCompleta(id: Long, onSessaoExpirada: () -> Unit = {}){
        viewModelScope.launch {
            carregando = true
            erro = null
            try {
                cargaCompleta = RetrofitClient.apiService.listarCargaPorId(
                    authHeader = "Bearer ${RetrofitClient.token}",
                    id = id
                )
            } catch (e: HttpException){
                when (e.code()) {
                    401 -> {
                        RetrofitClient.token = ""
                        erro = "Sessão expirada"
                        onSessaoExpirada()
                    }
                    404 -> erro = "Carga não encontrada"
                    else -> erro = "Erro ao carregar carga (${e.code()})"
                }
            } catch (_: Exception){
                erro = "Sem conexão com o servidor"
            } finally {
                carregando = false
            }
        }
    }
}