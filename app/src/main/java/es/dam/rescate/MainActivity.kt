package es.dam.rescate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/*
 * Las tres pestañas de la práctica. NO hace falta tocar este fichero.
 * Tu trabajo está en Nivel1Verde.kt, Nivel2Amarillo.kt y Nivel3Rojo.kt.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { MaterialTheme { AppRescate() } }
    }
}

@Composable
fun AppRescate() {
    var nivel by rememberSaveable { mutableIntStateOf(0) }
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.safeDrawingPadding()) {
            PrimaryTabRow(selectedTabIndex = nivel) {
                listOf("🟢 Verde", "🟡 Amarillo", "🔴 Rojo").forEachIndexed { i, nombre ->
                    Tab(selected = nivel == i, onClick = { nivel = i }, text = { Text(nombre) })
                }
            }
            key(nivel) {
                Column(
                    Modifier.verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    when (nivel) {
                        0 -> PantallaVerde()
                        1 -> PantallaAmarilla()
                        else -> PantallaRoja()
                    }
                    Comprobador()
                }
            }
        }
    }
}
