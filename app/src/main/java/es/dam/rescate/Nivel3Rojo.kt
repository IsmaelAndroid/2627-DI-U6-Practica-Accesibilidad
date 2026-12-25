package es.dam.rescate

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

/* ═══════════════════════════════════════════════════════════════════
 *  🔴 NIVEL ROJO · Escríbelo tú                          (20 minutos)
 * ═══════════════════════════════════════════════════════════════════
 *  Los mismos 5 conceptos en la reserva de una pista de pádel, pero
 *  ahora los huecos están VACÍOS y solo tienes PISTAS.
 *
 *  ✍️ Escribe el código a mano, letra a letra: sin copiar y pegar.
 *  En cada hueco, borra la línea Falta(...) y escribe la tuya.
 *  Los import que necesitas ya están puestos arriba.
 */

@Composable
fun PantallaRoja() {
    Tarjeta("Mi reserva") {
        Zona("contraste") { RojoContraste() }
        Fila("Borrar la reserva") { Zona("toque") { RojoToque() } }
        Fila("Compartir la reserva") { Zona("descripcion") { RojoDescripcion() } }
        Fila("Estado") { Zona("estado") { RojoEstado() } }
        CampoConError("Número de jugadores", "7")
        Zona("mensaje") { RojoMensaje() }
    }
}

// ───────────────────────────────────────────────────────────────────
//  🔴 1 · CONTRASTE
//  Que se lea «Pista de pádel» en un color que elijas tú.
//  💡 PISTA: ¿el fondo es claro u oscuro? Pues el texto, al revés.
//  💡 PISTA: un color se escribe con 0xFF y seis cifras más.
// ───────────────────────────────────────────────────────────────────
@Composable
private fun RojoContraste() {
    Falta("Rojo 1")
}

// ───────────────────────────────────────────────────────────────────
//  🔴 2 · TAMAÑO DEL BOTÓN
//  Un botón con el icono de borrar que se pueda pulsar sin fallar.
//  💡 PISTA: son dos piezas, una dentro de otra: el botón y su dibujo.
//  💡 PISTA: el dibujo se llama R.drawable.ic_borrar
//  💡 PISTA: ¿cuántos dp mide como mínimo? ¿En qué parámetro se pone?
// ───────────────────────────────────────────────────────────────────
@Composable
private fun RojoToque() {
    Falta("Rojo 2")
}

// ───────────────────────────────────────────────────────────────────
//  🔴 3 · DESCRIPCIÓN DEL ICONO
//  Otro botón, ahora con R.drawable.ic_compartir, que TalkBack sepa leer.
//  💡 PISTA: cierra los ojos. ¿Qué tendría que decirte el móvil?
//  💡 PISTA: empieza por un verbo.
// ───────────────────────────────────────────────────────────────────
@Composable
private fun RojoDescripcion() {
    Falta("Rojo 3")
}

// ───────────────────────────────────────────────────────────────────
//  🔴 4 · NO SOLO COLOR
//  La pista está confirmada. Que lo entienda también quien no ve el verde.
//  💡 PISTA: son dos líneas: una da el color y la otra da el dato.
//  💡 PISTA: para el círculo ya tienes una pieza hecha en Comun.kt.
// ───────────────────────────────────────────────────────────────────
@Composable
private fun RojoEstado() {
    Falta("Rojo 4")
}

// ───────────────────────────────────────────────────────────────────
//  🔴 5 · MENSAJE CLARO
//  Han escrito 7 jugadores y en una pista caben 4.
//  💡 PISTA: ¿qué pasa? ¿Y qué tiene que hacer el usuario?
//  💡 PISTA: nada de «error», «inválido» ni códigos.
// ───────────────────────────────────────────────────────────────────
@Composable
private fun RojoMensaje() {
    Falta("Rojo 5")
}
