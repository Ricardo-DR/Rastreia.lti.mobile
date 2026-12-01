package br.dev.rastreialti.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import br.dev.rastreialti.app.views.HomeScreen
import br.dev.rastreialti.app.ui.theme.RastreialtiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RastreialtiTheme {
                AppNavigation()
            }
        }
    }
}


