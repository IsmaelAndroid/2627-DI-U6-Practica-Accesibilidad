package es.dam.rescate

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

/* ═══════════════════════════════════════════════════════════════════
 *  🟡 NIVEL AMARILLO · Sigue los pasos                   (15 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Los mismos 5 fallos en otra pantalla: el pedido de una pizza.
 *  Ahora no tienes la solución, sino LOS PASOS para llegar a ella.
 *  Si te atascas, mira cómo quedó el mismo número en el nivel verde.
 */

@Composable
fun PantallaAmarilla() {
    Tarjeta("Mi pedido") {
        Zona("contraste") { AmarilloContraste() }
        Fila("Cambiar el pedido") { Zona("toque") { AmarilloToque() } }
        Fila("Llamar al repartidor") { Zona("descripcion") { AmarilloDescripcion() } }
        Fila("Estado") { Zona("estado") { AmarilloEstado() } }
        CampoConError("Código postal", "110")
        Zona("mensaje") { AmarilloMensaje() }
    }
}

// ───────────────────────────────────────────────────────────────────
//  🟡 1 · CONTRASTE
//  PASOS:
//    1. Busca el parámetro color del Text. Ahora es un amarillo claro.
//    2. Cambia el código que va detrás de 0xFF por el de un color oscuro.
//       Por ejemplo, un marrón: 5D4037.
//    3. Ejecuta: el Comprobador tiene que dar 4,5:1 o más.
// ───────────────────────────────────────────────────────────────────
@Composable
private fun AmarilloContraste() {
    Text("Pizza margarita", color = Color(0xFFFFD54F))
}

// ───────────────────────────────────────────────────────────────────
//  🟡 2 · TAMAÑO DEL BOTÓN
//  PASOS:
//    1. Busca el modifier del IconButton. Ahora mide 30 dp.
//    2. Cambia el número que hay dentro de size( ) por el mínimo de Android.
//    3. No toques el Icon: el dibujo puede seguir siendo pequeño.
// ───────────────────────────────────────────────────────────────────
@Composable
private fun AmarilloToque() {
    IconButton(onClick = {}, modifier = Modifier.size(30.dp)) {
        Icon(painterResource(R.drawable.ic_editar), contentDescription = "Cambiar el pedido")
    }
}

// ───────────────────────────────────────────────────────────────────
//  🟡 3 · DESCRIPCIÓN DEL ICONO
//  PASOS:
//    1. Busca contentDescription dentro del Icon. Ahora vale null.
//    2. Cambia null por un texto entre comillas.
//    3. El texto dice lo que HACE el botón (empieza por un verbo),
//       no lo que se ve en el dibujo: nada de «teléfono».
// ───────────────────────────────────────────────────────────────────
@Composable
private fun AmarilloDescripcion() {
    IconButton(onClick = {}, modifier = Modifier.size(48.dp)) {
        Icon(painterResource(R.drawable.ic_llamar), contentDescription = null)
    }
}

// ───────────────────────────────────────────────────────────────────
//  🟡 4 · NO SOLO COLOR
//  PASOS:
//    1. Deja el Punto como está.
//    2. En la línea de debajo, escribe un Text( ).
//    3. Dentro, entre comillas, el estado del pedido: En camino.
// ───────────────────────────────────────────────────────────────────
@Composable
private fun AmarilloEstado() {
    Punto(Color(0xFF2E7D32))
}

// ───────────────────────────────────────────────────────────────────
//  🟡 5 · MENSAJE CLARO
//  PASOS:
//    1. Mira el campo de la pantalla: han escrito 110, solo 3 cifras.
//    2. Cambia «Error 400» por una frase que diga qué pasa:
//       cuántas cifras debe tener un código postal (son 5).
//    3. Añade una segunda frase con cuántas ha escrito el usuario.
// ───────────────────────────────────────────────────────────────────
@Composable
private fun AmarilloMensaje() {
    Text("Error 400", color = Color(0xFFB3261E))
}
