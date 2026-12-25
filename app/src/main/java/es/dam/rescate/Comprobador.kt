package es.dam.rescate

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.node.RootForTest
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.semantics.*
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import java.util.Locale
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow

/*
 * Revisa la pantalla y dice qué arreglos están bien. NO hace falta tocar este fichero.
 * Mira el árbol de semántica: lo mismo que usa TalkBack para leer la pantalla.
 */

/** La fórmula de contraste de las WCAG (apartado 5 de la teoría). */
object Contraste {
    private fun lineal(c: Float) =
        c.toDouble().let { if (it <= 0.03928) it / 12.92 else ((it + 0.055) / 1.055).pow(2.4) }

    private fun luminancia(c: Color) = 0.2126 * lineal(c.red) + 0.7152 * lineal(c.green) + 0.0722 * lineal(c.blue)

    fun ratio(fondo: Color, texto: Color): Double {
        val a = luminancia(fondo)
        val b = luminancia(texto)
        return (max(a, b) + 0.05) / (min(a, b) + 0.05)
    }
}

private data class Resultado(val nombre: String, val bien: Boolean, val detalle: String)

private fun SemanticsNode.todos(): List<SemanticsNode> = listOf(this) + children.flatMap { it.todos() }

private fun SemanticsNode.texto() = config.getOrNull(SemanticsProperties.Text)?.joinToString(" ") { it.text }.orEmpty()

private fun SemanticsNode.colorDelTexto(): Color? {
    val salida = mutableListOf<TextLayoutResult>()
    config.getOrNull(SemanticsActions.GetTextLayoutResult)?.action?.invoke(salida)
    return salida.firstOrNull()?.layoutInput?.style?.color
}

private fun revisar(raiz: SemanticsNode, densidad: Float): List<Resultado> {
    val nodos = raiz.todos()
    fun zona(nombre: String) =
        nodos.firstOrNull { it.config.getOrNull(SemanticsProperties.TestTag) == nombre }?.todos().orEmpty()

    val color = zona("contraste").firstNotNullOfOrNull { it.colorDelTexto() }
    val ratio = color?.let { Contraste.ratio(Color.White, it) } ?: 0.0
    val boton = zona("toque").firstOrNull { it.config.contains(SemanticsActions.OnClick) }
    val ancho = ((boton?.size?.width ?: 0) / densidad + 0.5f).toInt()
    val alto = ((boton?.size?.height ?: 0) / densidad + 0.5f).toInt()
    val descripcion = zona("descripcion")
        .firstNotNullOfOrNull { it.config.getOrNull(SemanticsProperties.ContentDescription)?.joinToString() }.orEmpty()
    val estado = zona("estado").joinToString("") { it.texto() }
    val mensaje = zona("mensaje").joinToString("") { it.texto() }
    val falta = "todavía no hay nada"

    return listOf(
        Resultado("1 · Contraste", ratio >= 4.5,
            if (color == null) falta else String.format(Locale.forLanguageTag("es-ES"), "%.2f:1 (mínimo 4,5:1)", ratio)),
        Resultado("2 · Tamaño del botón", ancho >= 48 && alto >= 48,
            if (boton == null) falta else "$ancho x $alto dp (mínimo 48 x 48)"),
        Resultado("3 · Descripción del icono", descripcion.isNotBlank(),
            if (descripcion.isBlank()) "TalkBack no sabe qué es" else "TalkBack lee «$descripcion»"),
        Resultado("4 · No solo color", estado.isNotBlank(),
            if (estado.isBlank()) "no hay ningún texto" else "se lee «$estado»"),
        Resultado("5 · Mensaje claro", mensaje.split(" ").size >= 5 && mensaje.any { it.isDigit() },
            if (mensaje.isBlank()) falta else "«$mensaje»"),
    )
}

@Composable
fun Comprobador() {
    val vista = LocalView.current
    val densidad = LocalDensity.current.density
    var resultados by remember { mutableStateOf(emptyList<Resultado>()) }
    LaunchedEffect(Unit) {
        while (true) { // vuelve a mirar cada medio segundo
            delay(500)
            (vista as? RootForTest)?.let { resultados = revisar(it.semanticsOwner.unmergedRootSemanticsNode, densidad) }
        }
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Comprobador: ${resultados.count { it.bien }} de 5", style = MaterialTheme.typography.titleMedium)
            resultados.forEach {
                Text((if (it.bien) "✅ " else "❌ ") + it.nombre)
                Text(it.detalle, Modifier.padding(start = 26.dp), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
