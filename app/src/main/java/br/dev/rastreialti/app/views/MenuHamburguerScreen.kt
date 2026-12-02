package br.dev.rastreialti.app.views

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.AddBox
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.dev.rastreialti.app.conexao.RetrofitClient
import br.dev.rastreialti.app.ui.theme.corAzulao
import br.dev.rastreialti.app.ui.theme.corBranca
import br.dev.rastreialti.app.ui.theme.corCinza
import br.dev.rastreialti.app.ui.theme.corLaranja
import br.dev.rastreialti.app.ui.theme.corQuaseBranca
import kotlinx.coroutines.launch

enum class RotaMenu {
    DASHBOARD,
    SOLICITAR_CARGA,

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuHamburguer(
    modifier: Modifier = Modifier,
    titulo: String,
    rotaAtual: RotaMenu,
    onNavigateToDashboard: () -> Unit = { },
    onNavigateToSolicitarCarga: () -> Unit = {},
    onLogout: () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = corBranca
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "RASTREIA.LTI",
                    color = corAzulao,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                Text(
                    text = "Menu principal",
                    color = corCinza,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = corQuaseBranca)
                Spacer(modifier = Modifier.height(12.dp))

                NavigationDrawerItem(
                    icon = {
                        Icon(Icons.Default.Dashboard,
                        contentDescription = null)
                    },
                    label = { Text("Dashboard") },
                    selected = rotaAtual == RotaMenu.DASHBOARD,
                    onClick = {
                        scope.launch { drawerState.close() }
                        if (rotaAtual != RotaMenu.DASHBOARD) {
                            onNavigateToDashboard()
                        }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                    colors = NavigationDrawerItemDefaults.colors(
                        selectedContainerColor = corQuaseBranca,
                        selectedIconColor = corAzulao,
                        selectedTextColor = corAzulao,
                        unselectedIconColor = corAzulao,
                        unselectedTextColor = corAzulao
                    )
                )

                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.AddBox, contentDescription = null) },
                    label = { Text("Solicitar carga") },
                    selected = rotaAtual == RotaMenu.SOLICITAR_CARGA,
                    onClick = {
                        scope.launch { drawerState.close() }
                        if (rotaAtual != RotaMenu.SOLICITAR_CARGA) {
                            onNavigateToSolicitarCarga()
                        }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
                    colors = NavigationDrawerItemDefaults.colors(
                        selectedContainerColor = corQuaseBranca,
                        selectedIconColor = corAzulao,
                        selectedTextColor = corAzulao,
                        unselectedIconColor = corAzulao,
                        unselectedTextColor = corAzulao
                    )
                )

                Spacer(modifier = Modifier.weight(1f))
                HorizontalDivider(color = corQuaseBranca)

                NavigationDrawerItem(
                    icon = {
                        Icon(
                            Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = null,
                            tint = corLaranja
                        )
                    },
                    label = { Text("Sair", color = corLaranja) },
                    selected = false,
                    onClick = {
                        scope.launch {
                            try {
                                RetrofitClient.apiService.logout("Bearer ${RetrofitClient.token}")
                            } catch (_: Exception){
                            } finally {
                                RetrofitClient.token = ""
                                onLogout()
                            }

                        }

                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    ) {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            containerColor = corQuaseBranca,
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = titulo,
                            color = corAzulao,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                focusManager.clearFocus()
                                scope.launch { drawerState.open() }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Abrir menu",
                                tint = corAzulao
                            )
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = corQuaseBranca
                    )
                )
            }
        ) { innerPadding ->
            content(innerPadding)
        }
    }
}


