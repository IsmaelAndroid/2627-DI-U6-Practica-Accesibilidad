package es.dam.rescate

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

/* ═══════════════════════════════════════════════════════════════════
 *  🟢 NIVEL VERDE · Copia, pega y mira qué cambia        (10 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  La pantalla de una tarea tiene 5 fallos de accesibilidad.
 *  La solución de cada uno está en el comentario:
 *
 *    1. Lee qué falla y ejecuta la app para verlo.
 *    2. Copia el código de la SOLUCIÓN (sin las barras //).
 *    3. Pégalo donde te dice, ejecuta y mira el Comprobador.
 */

@Composable
fun PantallaVerde() {
    Tarjeta("Mi tarea") {
        Zona("contraste") { VerdeContraste() }
        Fila("Borrar") { Zona("toque") { VerdeToque() } }
        Fila("Compartir") { Zona("descripcion") { VerdeDescripcion() } }
        Fila("Estado") { Zona("estado") { VerdeEstado() } }
        CampoConError("Teléfono", "60012")
        Zona("mensaje") { VerdeMensaje() }
    }
}

// ───────────────────────────────────────────────────────────────────
//  🟢 1 · CONTRASTE
//  QUÉ FALLA: gris claro sobre blanco. Casi no se lee (1,88:1).
//  LA REGLA:  el texto normal necesita 4,5:1 como mínimo.
//
//  ✅ SOLUCIÓN · cambia la línea del Text por esta (gris oscuro):
//
//    Text("Comprar el pan", color = Color(0xFF424242))
// ───────────────────────────────────────────────────────────────────
@Composable
private fun VerdeContraste() {
    Text("Comprar el pan", color = Color(0xFFBDBDBD))
}

// ───────────────────────────────────────────────────────────────────
//  🟢 2 · TAMAÑO DEL BOTÓN
//  QUÉ FALLA: el botón mide 24 x 24 dp. Es fácil no acertar con el dedo.
//  LA REGLA:  un botón mide 48 x 48 dp como mínimo.
//
//  ✅ SOLUCIÓN · cambia la línea del IconButton por esta:
//
//    IconButton(onClick = {}, modifier = Modifier.size(48.dp)) {
//
//  El dibujo sigue igual de pequeño: lo que crece es la zona que se pulsa.
// ───────────────────────────────────────────────────────────────────
@Composable
private fun VerdeToque() {
    IconButton(onClick = {}, modifier = Modifier.size(24.dp)) {
        Icon(painterResource(R.drawable.ic_borrar), contentDescription = "Borrar tarea")
    }
}

// ───────────────────────────────────────────────────────────────────
//  🟢 3 · DESCRIPCIÓN DEL ICONO
//  QUÉ FALLA: el icono no tiene descripción. TalkBack, el lector de
//             pantalla, solo dice «botón» y no se sabe para qué sirve.
//  LA REGLA:  un icono que se pulsa describe LO QUE HACE.
//
//  ✅ SOLUCIÓN · cambia la línea del Icon por esta:
//
//    Icon(painterResource(R.drawable.ic_compartir), contentDescription = "Compartir tarea")
// ───────────────────────────────────────────────────────────────────
@Composable
private fun VerdeDescripcion() {
    IconButton(onClick = {}, modifier = Modifier.size(48.dp)) {
        Icon(painterResource(R.drawable.ic_compartir), contentDescription = null)
    }
}

// ───────────────────────────────────────────────────────────────────
//  🟢 4 · NO SOLO COLOR
//  QUÉ FALLA: el estado es un punto rojo. Quien no distingue los
//             colores no sabe qué significa.
//  LA REGLA:  el color ayuda, pero el dato se da con un texto.
//
//  ✅ SOLUCIÓN · añade esta línea DEBAJO del Punto:
//
//    Text("Pendiente")
// ───────────────────────────────────────────────────────────────────
@Composable
private fun VerdeEstado() {
    Punto(Color(0xFFC62828))
}

// ───────────────────────────────────────────────────────────────────
//  🟢 5 · MENSAJE CLARO
//  QUÉ FALLA: «Campo inválido» no dice qué está mal ni cómo arreglarlo.
//  LA REGLA:  un buen mensaje dice QUÉ PASA y QUÉ HACER.
//
//  ✅ SOLUCIÓN · cambia la línea del Text por esta:
//
//    Text("El teléfono debe tener 9 cifras. Has escrito 5.", color = Color(0xFFB3261E))
// ───────────────────────────────────────────────────────────────────
@Composable
private fun VerdeMensaje() {
    Text("Campo inválido", color = Color(0xFFB3261E))
}
