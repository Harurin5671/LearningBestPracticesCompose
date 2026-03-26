package com.crowns.learningbestpracticescompose.feature.dashboard.ui.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit

/**
 * Componente base de texto para la aplicación.
 * Soporta [String] directo y [Int] de recursos (R.string).
 * Limpia automáticamente los saltos de línea literales (\\n).
 *
 * @param text Texto a mostrar.
 * @param modifier Modificador de composición.
 * @param style Estilo base del texto (por defecto bodyMedium).
 * @param color Color del texto.
 * @param fontWeight Peso de la fuente.
 * @param fontSize Tamaño de la fuente.
 * @param letterSpacing Espaciado entre caracteres. Usa [TextUnit.Unspecified] para heredar del estilo.
 * @param lineHeight Altura de línea. Usa [TextUnit.Unspecified] para heredar del estilo.
 * @param textAlign Alineación del texto.
 * @param maxLines Número máximo de líneas.
 * @param overflow Comportamiento cuando el texto excede el espacio.
 * @param allCaps Si es true, convierte el texto a mayúsculas.
 * @param italic Si es true, aplica estilo itálico.
 * @param textDecoration Decoración del texto (subrayado, tachado, etc.).
 */
@Composable
fun AppText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    color: Color = Color.Unspecified,
    fontWeight: FontWeight? = null,
    fontSize: TextUnit = TextUnit.Unspecified,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    lineHeight: TextUnit = TextUnit.Unspecified,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
    allCaps: Boolean = false,
    italic: Boolean = false,
    textDecoration: TextDecoration? = null
) {
    val finalStyle = style.copy(
        fontWeight = fontWeight ?: style.fontWeight,
        fontSize = if (fontSize != TextUnit.Unspecified) fontSize else style.fontSize,
        fontStyle = if (italic) FontStyle.Italic else FontStyle.Normal,
        letterSpacing = if (letterSpacing != TextUnit.Unspecified) letterSpacing else style.letterSpacing,
        lineHeight = if (lineHeight != TextUnit.Unspecified) lineHeight else style.lineHeight,
        textDecoration = textDecoration ?: style.textDecoration
    )

    Text(
        text = if (allCaps) text.decodeLineBreaks().uppercase() else text.decodeLineBreaks(),
        modifier = modifier,
        style = finalStyle,
        color = color,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow
    )
}

/**
 * Sobrecarga de AppText para soportar recursos de texto (R.string).
 */
@Composable
fun AppText(
    textResId: Int,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.bodyMedium,
    color: Color = Color.Unspecified,
    fontWeight: FontWeight? = null,
    fontSize: TextUnit = TextUnit.Unspecified,
    letterSpacing: TextUnit = TextUnit.Unspecified,
    lineHeight: TextUnit = TextUnit.Unspecified,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip,
    allCaps: Boolean = false,
    italic: Boolean = false,
    textDecoration: TextDecoration? = null
) {
    AppText(
        text = stringResource(id = textResId),
        modifier = modifier,
        style = style,
        color = color,
        fontWeight = fontWeight,
        fontSize = fontSize,
        letterSpacing = letterSpacing,
        lineHeight = lineHeight,
        textAlign = textAlign,
        maxLines = maxLines,
        overflow = overflow,
        allCaps = allCaps,
        italic = italic,
        textDecoration = textDecoration
    )
}

/**
 * Extensión para transformar saltos de línea literales ("\\n") en saltos reales ("\n").
 */
private fun String.decodeLineBreaks(): String {
    return this.replace("\\n", "\n")
}