package com.example.studyassistant.ui.resource

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp

object RichTextParser {

    fun toAnnotatedString(markup: String): AnnotatedString {
        return buildAnnotatedString {
            parseRecursive(this, markup, 0, markup.length)
        }
    }

    private fun parseRecursive(builder: AnnotatedString.Builder, text: String, start: Int, end: Int) {
        val tagPattern = Regex("""\[(/)?(\w+)(?:=([^\]]*))?\]""")
        var cursor = start

        while (cursor < end) {
            val match = tagPattern.find(text, cursor)
            if (match == null || match.range.first >= end) {
                builder.append(text.substring(cursor, end))
                break
            }

            // Append text before the tag
            if (match.range.first > cursor) {
                builder.append(text.substring(cursor, match.range.first))
            }

            val isClosing = match.groupValues[1] == "/"
            val tagName = match.groupValues[2]
            val tagValue = match.groupValues[3]

            if (isClosing) {
                cursor = match.range.last + 1
                continue
            }

            // Find matching closing tag
            val openPattern = Regex("""\[/?${Regex.escape(tagName)}(?:=[^\]]*)?\]""")

            var depth = 1
            var searchPos = match.range.last + 1
            var closePos = -1

            while (searchPos < end && depth > 0) {
                val nextTag = openPattern.find(text, searchPos)
                if (nextTag == null || nextTag.range.first >= end) break

                val isOpening = nextTag.groupValues[1].isEmpty()
                if (isOpening) depth++ else depth--

                if (depth == 0) {
                    closePos = nextTag.range.first
                    cursor = nextTag.range.last + 1
                } else {
                    searchPos = nextTag.range.last + 1
                }
            }

            if (closePos == -1) {
                // No matching close tag, output as plain text
                builder.append(text.substring(match.range.first, match.range.last + 1))
                cursor = match.range.last + 1
            } else {
                val innerText = text.substring(match.range.last + 1, closePos)
                val style = getStyleForTag(tagName, tagValue)
                if (style != null) {
                    builder.withStyle(style) {
                        parseRecursive(this, innerText, 0, innerText.length)
                    }
                } else {
                    parseRecursive(builder, innerText, 0, innerText.length)
                }
            }
        }
    }

    private fun getStyleForTag(tag: String, value: String): SpanStyle? {
        return when (tag) {
            "b" -> SpanStyle(fontWeight = FontWeight.Bold)
            "italic" -> SpanStyle(fontStyle = FontStyle.Italic)
            "h1" -> SpanStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold)
            "h2" -> SpanStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold)
            "size" -> {
                val size = value.toIntOrNull() ?: 16
                SpanStyle(fontSize = size.sp)
            }
            "color" -> {
                val color = parseColor(value)
                SpanStyle(color = color)
            }
            "center" -> null // Center is handled at paragraph level
            else -> null
        }
    }

    private fun parseColor(value: String): Color {
        return try {
            val hex = value.removePrefix("#")
            when (hex.length) {
                6 -> Color(android.graphics.Color.parseColor("#$hex"))
                8 -> Color(android.graphics.Color.parseColor("#$hex"))
                else -> Color.Unspecified
            }
        } catch (_: Exception) {
            Color.Unspecified
        }
    }

    // Strip all markup tags to get plain text
    fun toPlainText(markup: String): String {
        return markup.replace(Regex("""\[(/)?(\w+)(?:=[^\]]*)?\]"""), "")
    }

    // Insert a tag around selected text
    fun insertTag(text: String, selectionStart: Int, selectionEnd: Int, tag: String, value: String = ""): Pair<String, Int> {
        val openTag = if (value.isNotEmpty()) "[$tag=$value]" else "[$tag]"
        val closeTag = "[/$tag]"

        val before = text.substring(0, selectionStart)
        val selected = text.substring(selectionStart, selectionEnd)
        val after = text.substring(selectionEnd)

        val newText = "$before$openTag$selected$closeTag$after"
        val newCursorPos = selectionEnd + openTag.length + closeTag.length
        return Pair(newText, newCursorPos)
    }

    // Get available colors for the color picker
    val presetColors = listOf(
        "FF0000" to "红色",
        "FF6600" to "橙色",
        "FFCC00" to "黄色",
        "33CC33" to "绿色",
        "3399FF" to "蓝色",
        "9933FF" to "紫色",
        "FF3399" to "粉色",
        "333333" to "深灰"
    )
}
