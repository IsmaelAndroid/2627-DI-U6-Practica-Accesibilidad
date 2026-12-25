package es.dam.rescate

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.dp

/*
 * Piezas comunes a los tres niveles. NO hace falta tocar este fichero.
 */

/** Tarjeta blanca con el título de la pantalla. */
@Composable
fun Tarjeta(titulo: String, contenido: @Composable ColumnScope.() -> Unit) {
    OutlinedCard(Modifier.fillMaxWidth(), colors = CardDefaults.outlinedCardColors(containerColor = Color.White)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(titulo, style = MaterialTheme.typography.titleLarge)
            contenido()
        }
    }
}

/** Una fila de la tarjeta: a la izquierda, el nombre; a la derecha, lo que tienes que arreglar. */
@Composable
fun Fila(nombre: String, contenido: @Composable () -> Unit) {
    Row(Modifier.fillMaxWidth().heightIn(min = 48.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(nombre, Modifier.weight(1f))
        contenido()
    }
}

/** Marca la zona que revisa el Comprobador. */
@Composable
fun Zona(prueba: String, contenido: @Composable RowScope.() -> Unit) {
    Row(
        Modifier.testTag(prueba),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        content = contenido,
    )
}

/** Un círculo de color. */
@Composable
fun Punto(color: Color) {
    Box(Modifier.size(16.dp).background(color, CircleShape))
}

/** Un campo con un dato mal escrito, para enseñar el mensaje de error debajo. */
@Composable
fun CampoConError(nombre: String, valor: String) {
    OutlinedTextField(
        value = valor, onValueChange = {}, readOnly = true, isError = true,
        label = { Text(nombre) }, modifier = Modifier.fillMaxWidth(),
    )
}

/** Hueco de un TODO sin hacer. Cuando escribas tu código, borra la llamada a Falta(). */
@Composable
fun Falta(todo: String) {
    Text(
        "⏳ $todo",
        color = Color(0xFF6B5200),
        modifier = Modifier.background(Color(0xFFFFF4CC)).padding(8.dp).clearAndSetSemantics { },
    )
}
