package br.dev.rastreialti.app.views

import android.widget.Toast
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
import androidx.compose.material.icons.filled.Refresh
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.dev.rastreialti.app.ui.theme.corAzulao
import br.dev.rastreialti.app.ui.theme.corBranca
import br.dev.rastreialti.app.ui.theme.corCinza
import br.dev.rastreialti.app.viewModels.LoginViewModel

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    viewModel: LoginViewModel = viewModel()
) {
    val usuario = viewModel.usuario
    val senha = viewModel.senha
    val senhaVisivel = viewModel.senhaVisivel
    val focusManager = LocalFocusManager.current
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .pointerInput(Unit) { detectTapGestures(onTap = { focusManager.clearFocus() }) },
        verticalArrangement = Arrangement.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(Color(0xff534ab7), shape = RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Route,
                    contentDescription = "Logo",
                    tint = corBranca,
                    modifier = Modifier.rotate(90f)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))

            Column {
                Text(text = "RASTREIA.LTI", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = "Sistema de rastreamento logistico", fontSize = 14.sp, color = corCinza)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Digite Suas credenciais para continuar", fontSize = 14.sp, color = corCinza)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = usuario,
            onValueChange = { viewModel.onUsuarioChange(it.trim()) },
            label = { Text("Usuario") },
            placeholder = { Text("Digite seu usuario", color = corCinza) },
            leadingIcon = { Icon(Icons.Outlined.Person, contentDescription = "Icone usuario", tint = corCinza) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = corBranca,
                unfocusedContainerColor = corBranca,
                focusedBorderColor = corAzulao,
                unfocusedBorderColor = corCinza,
                focusedTextColor = corAzulao,
                unfocusedTextColor = corAzulao,
                cursorColor = corAzulao
            )
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = senha,
            onValueChange = { viewModel.onSenhaChange(it.trim()) },
            label = { Text("Senha") },
            placeholder = { Text("••••••••", color = corCinza) },
            leadingIcon = { Icon(Icons.Outlined.Lock, contentDescription = "Icone senha", tint = corCinza) },
            trailingIcon = {
                val image = if (senhaVisivel) Icons.Default.Visibility
                else Icons.Default.VisibilityOff

                IconButton(onClick = { viewModel.visibilidadeSenha() }) {
                    Icon(imageVector = image, contentDescription = "Mostrar senha", tint = corCinza)
                }
            },
            visualTransformation = if (senhaVisivel) VisualTransformation.None
            else PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = corBranca,
                unfocusedContainerColor = corBranca,
                focusedBorderColor = corAzulao,
                unfocusedBorderColor = corCinza,
                focusedTextColor = corAzulao,
                unfocusedTextColor = corAzulao,
                cursorColor = corAzulao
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
            border = BorderStroke(1.dp, corAzulao),
            enabled = !viewModel.carregando
        ) {
            Icon(
                imageVector = if (viewModel.carregando) Icons.Default.Refresh else Icons.AutoMirrored.Filled.Login,
                contentDescription = if (viewModel.carregando) "Entrando" else "Entrar",
                modifier = Modifier.size(20.dp),
                tint = corAzulao
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(if (viewModel.carregando) "Entrando" else "Entrar", fontSize = 16.sp, color = corAzulao)
        }

        LaunchedEffect(viewModel.erro) {
            if (!viewModel.erro.isNullOrEmpty()){
                Toast.makeText(context, viewModel.erro, Toast.LENGTH_SHORT).show()
                viewModel.limparErro()
            }

        }

    }
}

