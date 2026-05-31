package com.example.studyassistant.ui.resource

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.studyassistant.data.local.entity.PdfAnnotation
import com.example.studyassistant.data.repository.AnnotationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AnnotationViewModel @Inject constructor(
    private val annotationRepository: AnnotationRepository
) : ViewModel() {

    private val _annotations = MutableStateFlow<Map<Int, List<DrawnPath>>>(emptyMap())
    val annotations: StateFlow<Map<Int, List<DrawnPath>>> = _annotations.asStateFlow()

    private var currentUri: String = ""

    fun loadAnnotations(uri: String) {
        currentUri = uri
        viewModelScope.launch {
            try {
                annotationRepository.getAllAnnotations(uri).collect { list ->
                    val grouped = list.groupBy { it.pageIndex }.mapValues { (_, annotations) ->
                        annotations.map { it.toDrawnPath() }
                    }
                    _annotations.value = grouped
                }
            } catch (_: Exception) { }
        }
    }

    fun addAnnotation(pageIndex: Int, drawnPath: DrawnPath) {
        viewModelScope.launch {
            try {
                val entity = PdfAnnotation(
                    resourceUri = currentUri,
                    pageIndex = pageIndex,
                    pathData = serializePoints(drawnPath.points),
                    color = drawnPath.color.toArgb().toLong(),
                    strokeWidth = drawnPath.strokeWidth,
                    annotationType = 0
                )
                annotationRepository.insert(entity)
            } catch (_: Exception) { }
        }
    }

    fun addTextAnnotation(pageIndex: Int, text: String, position: Offset, color: Color, fontSize: Float) {
        viewModelScope.launch {
            try {
                val entity = PdfAnnotation(
                    resourceUri = currentUri,
                    pageIndex = pageIndex,
                    pathData = "TEXT:${position.x},${position.y}:$text",
                    color = color.toArgb().toLong(),
                    strokeWidth = fontSize,
                    annotationType = 1
                )
                annotationRepository.insert(entity)
            } catch (_: Exception) { }
        }
    }

    fun removeLastAnnotation(pageIndex: Int) {
        viewModelScope.launch {
            try {
                val pageAnns = _annotations.value[pageIndex] ?: return@launch
                if (pageAnns.isNotEmpty()) {
                    val allForPage = annotationRepository.getAnnotations(currentUri, pageIndex).first()
                    if (allForPage.isNotEmpty()) {
                        annotationRepository.delete(allForPage.last())
                    }
                }
            } catch (_: Exception) { }
        }
    }

    fun removeAnnotationAt(pageIndex: Int, position: Offset, eraserRadius: Float = 50f) {
        viewModelScope.launch {
            try {
                val allForPage = annotationRepository.getAnnotations(currentUri, pageIndex).first()
                for (ann in allForPage.reversed()) {
                    val drawnPath = ann.toDrawnPath()
                    val hit = if (drawnPath.isText) {
                        val tp = drawnPath.textPosition
                        kotlin.math.abs(tp.x - position.x) < eraserRadius * 2 &&
                                kotlin.math.abs(tp.y - position.y) < eraserRadius * 2
                    } else {
                        drawnPath.points.any { pt ->
                            kotlin.math.hypot((pt.x - position.x).toDouble(), (pt.y - position.y).toDouble()) < eraserRadius
                        }
                    }
                    if (hit) {
                        annotationRepository.delete(ann)
                        break
                    }
                }
            } catch (_: Exception) { }
        }
    }

    fun clearAllAnnotations() {
        viewModelScope.launch {
            try { annotationRepository.deleteByResource(currentUri) } catch (_: Exception) { }
        }
    }

    fun clearPageAnnotations(pageIndex: Int) {
        viewModelScope.launch {
            try { annotationRepository.deleteByPage(currentUri, pageIndex) } catch (_: Exception) { }
        }
    }

    private fun serializePoints(points: List<Offset>): String {
        return points.joinToString(";") { "${it.x},${it.y}" }
    }

    private fun deserializePoints(data: String): List<Offset> {
        if (data.isBlank()) return emptyList()
        return data.split(";").mapNotNull { pair ->
            val parts = pair.split(",")
            if (parts.size == 2) {
                Offset(parts[0].toFloat(), parts[1].toFloat())
            } else null
        }
    }

    private fun PdfAnnotation.toDrawnPath(): DrawnPath {
        return if (annotationType == 1 && pathData.startsWith("TEXT:")) {
            // 文本标注: "TEXT:x,y:content"
            val body = pathData.removePrefix("TEXT:")
            val firstComma = body.indexOf(',')
            val colonAfterPos = body.indexOf(':', firstComma + 1)
            if (firstComma > 0 && colonAfterPos > 0) {
                val x = body.substring(0, firstComma).toFloatOrNull() ?: 0f
                val y = body.substring(firstComma + 1, colonAfterPos).toFloatOrNull() ?: 0f
                val content = body.substring(colonAfterPos + 1)
                DrawnPath(
                    points = emptyList(),
                    color = Color(color.toInt()),
                    strokeWidth = strokeWidth,
                    isText = true,
                    text = content,
                    textPosition = Offset(x, y)
                )
            } else {
                DrawnPath(points = emptyList(), color = Color(color.toInt()), strokeWidth = strokeWidth)
            }
        } else {
            DrawnPath(
                points = deserializePoints(pathData),
                color = Color(color.toInt()),
                strokeWidth = strokeWidth
            )
        }
    }
}
