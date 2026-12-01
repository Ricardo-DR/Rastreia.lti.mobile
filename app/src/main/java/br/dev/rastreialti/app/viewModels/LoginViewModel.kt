package br.dev.rastreialti.app.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.dev.rastreialti.app.conexao.RetrofitClient
import br.dev.rastreialti.app.models.Login
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    var usuario by mutableStateOf("")
    var senha by mutableStateOf("")
    var senhaVisivel by mutableStateOf(false)
    var carregando by mutableStateOf(false)
    var erro by mutableStateOf<String?>(null)

    fun onUsuarioChange(novoUsuario: String) {
        usuario = novoUsuario
    }

    fun onSenhaChange(novaSenha: String) {
        senha = novaSenha
    }

    fun visibilidadeSenha() {
        senhaVisivel = !senhaVisivel
    }

    fun fazerLogin(onSuccess: () -> Unit) {
        if (usuario.isBlank() || senha.isBlank()) {
            erro = "Preencha usuario e senha"
            return
        }

        viewModelScope.launch {
            carregando = true
            erro = null
            try {
                val resposta = RetrofitClient.apiService.login(Login(usuario, senha))
                RetrofitClient.token = resposta.token
                onSuccess()
            } catch (e: Exception){
                erro = "Usuário ou senha inválidos (${e.message})"
            } finally {
                carregando = false
            }
        }
    }

    fun limparErro(){
        erro = null
    }
}