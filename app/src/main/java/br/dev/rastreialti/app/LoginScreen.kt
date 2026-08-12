package br.dev.rastreialti.app

import android.R
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun LoginScreen(
    onLoginSuccess: ()-> Unit,
    viewModel: LoginViewModel = viewModel()
){
    val usuario by viewModel.usuario.collectAsState()
    val senha by viewModel.senha.collectAsState()
    val senhaVisivel by viewModel.senhaVisivel.collectAsState()
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .pointerInput(Unit){ detectTapGestures(onTap = {focusManager.clearFocus()})},
        verticalArrangement =  Arrangement.Center
    ){
        Row(verticalAlignment = Alignment.CenterVertically){

            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(0xff534ab7), shape = RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ){
                Icon(
                    Icons.Default.Route,
                    contentDescription = "Logo",
                    tint = Color.White,
                    modifier = Modifier.rotate(90f))
            }
            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(text = "RASTREIA.LTI", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = "Sistema de rastreamento logistico", fontSize = 14.sp, color = Color.Gray)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Digite Suas credenciais para continuar.", fontSize = 14.sp, color = Color.Gray)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = usuario,
            onValueChange = {viewModel.onUsuarioChange(it)},
            label = { Text("Usuario")},
            placeholder = { Text("Digite seu usuario")},
            leadingIcon = { Icon(Icons.Outlined.Person, contentDescription = "Icone usuario")},
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.DarkGray,
                unfocusedTextColor = Color.DarkGray
            )

        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = senha,
            onValueChange = {viewModel.onSenhaChange(it)},
            label = { Text("Senha")},
            placeholder = { Text("••••••••")},
            leadingIcon = { Icon(Icons.Outlined.Lock, contentDescription = "Icone senha")},
            trailingIcon = {
                val image = if (senhaVisivel) Icons.Default.Visibility
                else Icons.Default.VisibilityOff

                IconButton(onClick = {viewModel.visibilidadeSenha()}) {
                    Icon(imageVector = image, contentDescription = "Mostrar senha")
                }
            },
            visualTransformation = if (senhaVisivel) VisualTransformation.None
            else PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.DarkGray,
                unfocusedTextColor = Color.DarkGray
            )
        )
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedButton(
            onClick = {
                viewModel.fazerLogin(onSuccess = onLoginSuccess)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color.Black)
        ) {
            Icon(Icons.AutoMirrored.Filled.Login, contentDescription = "Entrar", modifier = Modifier.size(20.dp), tint = Color.Black)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Entrar", fontSize = 16.sp, color = Color.Black)
        }
    }
}