package br.dev.rastreialti.app

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LoginViewModel : ViewModel(){
    private val _usuario = MutableStateFlow("")
    val usuario: StateFlow<String> = _usuario.asStateFlow()

    private val _senha = MutableStateFlow("")
    val senha: StateFlow<String> = _senha.asStateFlow()

    private val _senhaVisivel = MutableStateFlow(false)
    val senhaVisivel: StateFlow<Boolean> = _senhaVisivel.asStateFlow()

    fun onUsuarioChange(novoUsuario: String){
        _usuario.value = novoUsuario
    }

    fun onSenhaChange(novaSenha: String){
        _senha.value = novaSenha
    }

    fun visibilidadeSenha(){
        _senhaVisivel.value = !_senhaVisivel.value
    }

    fun fazerLogin(onSuccess: ()-> Unit){
        if (_usuario.value.isNotBlank() && _senha.value.isNotBlank()){
            onSuccess()
        }
    }
}