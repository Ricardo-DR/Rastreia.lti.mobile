package br.dev.rastreialti.app.views

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.dev.rastreialti.app.ui.theme.corAzulao
import br.dev.rastreialti.app.ui.theme.corBranca
import br.dev.rastreialti.app.ui.theme.corCinza
import br.dev.rastreialti.app.viewModels.SolicitacaoViewModel

@Composable
fun SolicitarCargaScreen(
    modifier: Modifier = Modifier,
    viewModel: SolicitacaoViewModel = viewModel(),
    onNavigateToDashboard: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    val context = LocalContext.current

    val cores = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = corBranca,
        unfocusedContainerColor = corBranca,
        focusedBorderColor = corAzulao,
        unfocusedBorderColor = corCinza,
        focusedLabelColor = corAzulao,
        unfocusedLabelColor = corCinza,
        focusedTextColor = corAzulao,
        unfocusedTextColor = corAzulao
    )

    MenuHamburguer(
        titulo = "Solicitar carga",
        rotaAtual = RotaMenu.SOLICITAR_CARGA,
        onNavigateToDashboard = onNavigateToDashboard,
        onLogout = onLogout,
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = viewModel.origem,
                onValueChange = { if (it.length <= 20) viewModel.origem = it },
                label = { Text("Origem *") },
                placeholder = { Text("Ex: São Paulo") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = cores,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.destinoFinal,
                onValueChange = { if (it.length <= 20) viewModel.destinoFinal = it },
                label = { Text("Destino final *") },
                placeholder = { Text("Ex: Florianópolis") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = cores,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.invoices,
                onValueChange = { viewModel.invoices = it },
                label = { Text("Invoices *") },
                placeholder = { Text("Ex: INV-1001, INV-1002") },
                shape = RoundedCornerShape(12.dp),
                colors = cores,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.notasFiscais,
                onValueChange = { viewModel.notasFiscais = it },
                label = { Text("Notas fiscais") },
                placeholder = { Text("Ex: 4521, 4522") },
                shape = RoundedCornerShape(12.dp),
                colors = cores,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = viewModel.pedidos,
                onValueChange = { viewModel.pedidos = it },
                label = { Text("Pedidos (PO) *") },
                placeholder = { Text("Ex: PO-2026-01") },
                shape = RoundedCornerShape(12.dp),
                colors = cores,
                modifier = Modifier.fillMaxWidth()
            )

            viewModel.erro?.let { msg ->
                Text(
                    text = msg,
                    color = Color.Red,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    viewModel.enviarSolicitacao(
                        onSucesso = {
                            Toast.makeText(context, "Solicitação enviada!", Toast.LENGTH_SHORT).show()
                            onNavigateToDashboard()
                        },
                        onSessaoExpirada = onLogout
                    )
                },
                enabled = !viewModel.carregando,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = corAzulao,
                    contentColor = corBranca
                )
            ) {
                if (viewModel.carregando) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = corBranca
                    )
                } else {
                    Text(
                        text = "Enviar solicitação",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}
