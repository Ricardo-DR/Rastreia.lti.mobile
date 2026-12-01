package br.dev.rastreialti.app.models

import kotlinx.serialization.Serializable

@Serializable
data class Login(val usuario: String, val senha: String)

@Serializable
data class Token(val token: String)