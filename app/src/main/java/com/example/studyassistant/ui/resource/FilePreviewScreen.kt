package com.example.studyassistant.ui.resource

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController

data class DrawnPath(
    val points: List<Offset>,
    val color: Color,
    val strokeWidth: Float,
    val isText: Boolean = false,
    val text: String = "",
    val textPosition: Offset = Offset.Zero
)

enum class AnnotationMode { DRAW, TEXT, ERASER }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilePreviewScreen(
    navController: NavController,
    uri: Uri,
    annotationViewModel: AnnotationViewModel = hiltViewModel()
) {
    val context = LocalContext.current

    val fileName = remember {
        try {
            val cursor = context.contentResolver.query(uri, null, null, null, null)
            cursor?.use { c ->
                val nameIndex = c.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
                c.moveToFirst()
                if (nameIndex >= 0) c.getString(nameIndex) else "文件预览"
            } ?: "文件预览"
        } catch (_: Exception) {
            "文件预览"
        }
    }

    val isPdf = remember {
        val mimeType = context.contentResolver.getType(uri)
        fileName.endsWith(".pdf", true) || mimeType?.contains("pdf") == true
    }

    // 加载数据库中的标注
    LaunchedEffect(uri) {
        if (isPdf) {
            annotationViewModel.loadAnnotations(uri.toString())
        }
    }

    val savedAnnotations by annotationViewModel.annotations.collectAsStateWithLifecycle()

    // 标注工具状态
    var isAnnotating by remember { mutableStateOf(false) }
    var annotationMode by remember { mutableStateOf(AnnotationMode.DRAW) }
    var annotationColor by remember { mutableStateOf(Color.Red) }
    var strokeWidth by remember { mutableFloatStateOf(5f) }

    Scaffold(
        topBar = {
            Surface(tonalElevation = 3.dp, shadowElevation = 2.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .padding(horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                    Text(
                        text = fileName,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        modifier = Modifier.weight(1f)
                    )
                    if (isPdf) {
                        IconButton(onClick = {
                            isAnnotating = !isAnnotating
                            if (!isAnnotating) annotationMode = AnnotationMode.DRAW
                        }) {
                            Icon(
                                if (isAnnotating) Icons.Default.Close else Icons.Default.Edit,
                                contentDescription = if (isAnnotating) "退出标注" else "标注",
                                tint = if (isAnnotating) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        },
        bottomBar = {
            if (isAnnotating && isPdf) {
                AnnotationToolbar(
                    selectedColor = annotationColor,
                    strokeWidth = strokeWidth,
                    annotationMode = annotationMode,
                    onColorChange = { annotationColor = it; annotationMode = AnnotationMode.DRAW },
                    onStrokeWidthChange = { strokeWidth = it },
                    onModeChange = { annotationMode = it },
                    onClearAll = { annotationViewModel.clearAllAnnotations() }
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Spacer(modifier = Modifier.height(4.dp))
            if (isPdf) {
                PdfContinuousScroll(
                    uri = uri,
                    isAnnotating = isAnnotating,
                    annotationMode = annotationMode,
                    annotationColor = annotationColor,
                    strokeWidth = strokeWidth,
                    savedAnnotations = savedAnnotations,
                    onAnnotationAdded = { pageIndex, drawnPath ->
                        annotationViewModel.addAnnotation(pageIndex, drawnPath)
                    },
                    onTextAnnotationAdded = { pageIndex, text, position, color, fontSize ->
                        annotationViewModel.addTextAnnotation(pageIndex, text, position, color, fontSize)
                    },
                    onEraserPositioned = { pageIndex, position ->
                        annotationViewModel.removeAnnotationAt(pageIndex, position)
                    },
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                ImagePreviewContent(
                    uri = uri,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnnotationToolbar(
    selectedColor: Color,
    strokeWidth: Float,
    annotationMode: AnnotationMode,
    onColorChange: (Color) -> Unit,
    onStrokeWidthChange: (Float) -> Unit,
    onModeChange: (AnnotationMode) -> Unit,
    onClearAll: () -> Unit
) {
    val colors = listOf(Color.Red, Color.Blue, Color(0xFFFF9800), Color.Green, Color.Black)

    Surface(tonalElevation = 3.dp, shadowElevation = 8.dp) {
        Column {
            // 工具模式切换
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // 手绘模式
                FilterChip(
                    selected = annotationMode == AnnotationMode.DRAW,
                    onClick = { onModeChange(AnnotationMode.DRAW) },
                    label = { Text("手绘", style = MaterialTheme.typography.bodySmall) },
                    leadingIcon = {
                        Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    modifier = Modifier.height(32.dp)
                )
                // 文字模式
                FilterChip(
                    selected = annotationMode == AnnotationMode.TEXT,
                    onClick = { onModeChange(AnnotationMode.TEXT) },
                    label = { Text("文字", style = MaterialTheme.typography.bodySmall) },
                    leadingIcon = {
                        Icon(Icons.Default.TextFields, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    modifier = Modifier.height(32.dp)
                )
                // 橡皮擦
                FilterChip(
                    selected = annotationMode == AnnotationMode.ERASER,
                    onClick = { onModeChange(AnnotationMode.ERASER) },
                    label = { Text("橡皮擦", style = MaterialTheme.typography.bodySmall) },
                    leadingIcon = {
                        Icon(Icons.Default.AutoFixNormal, contentDescription = null, modifier = Modifier.size(16.dp))
                    },
                    modifier = Modifier.height(32.dp)
                )
            }
            // 颜色和线宽
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // 颜色选择
                colors.forEach { color ->
                    val isSelected = selectedColor == color
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .then(
                                if (isSelected) Modifier.background(
                                    MaterialTheme.colorScheme.outline,
                                    CircleShape
                                ) else Modifier
                            )
                            .padding(if (isSelected) 2.dp else 0.dp)
                            .clip(CircleShape)
                            .background(color)
                            .clickable { onColorChange(color) }
                    )
                }
                // 线宽/字号
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { onStrokeWidthChange((strokeWidth - 1f).coerceAtLeast(2f)) }) {
                        Icon(Icons.Default.Remove, contentDescription = "小", modifier = Modifier.size(16.dp))
                    }
                    Text(
                        if (annotationMode == AnnotationMode.TEXT) "${strokeWidth.toInt()}号" else "${strokeWidth.toInt()}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    IconButton(onClick = { onStrokeWidthChange((strokeWidth + 1f).coerceAtMost(30f)) }) {
                        Icon(Icons.Default.Add, contentDescription = "大", modifier = Modifier.size(16.dp))
                    }
                }
                // 清除全部
                IconButton(onClick = onClearAll) {
                    Icon(Icons.Default.DeleteSweep, contentDescription = "清除标注")
                }
            }
        }
    }
}

@Composable
fun PdfContinuousScroll(
    uri: Uri,
    isAnnotating: Boolean,
    annotationMode: AnnotationMode,
    annotationColor: Color,
    strokeWidth: Float,
    savedAnnotations: Map<Int, List<DrawnPath>>,
    onAnnotationAdded: (Int, DrawnPath) -> Unit,
    onTextAnnotationAdded: (Int, String, Offset, Color, Float) -> Unit,
    onEraserPositioned: (Int, Offset) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var pageBitmaps by remember { mutableStateOf(listOf<Bitmap>()) }
    var errorMsg by remember { mutableStateOf<String?>(null) }
    var totalPages by remember { mutableIntStateOf(0) }

    // 缩放状态
    var scale by remember { mutableFloatStateOf(1f) }
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }

    // 文字输入对话框状态
    var showTextDialog by remember { mutableStateOf(false) }
    var textDialogPageIndex by remember { mutableIntStateOf(0) }
    var textDialogPosition by remember { mutableStateOf(Offset.Zero) }
    var textDialogColor by remember { mutableStateOf(Color.Red) }
    var textDialogFontSize by remember { mutableFloatStateOf(14f) }
    var textInput by remember { mutableStateOf("") }

    // 渲染所有页面
    LaunchedEffect(uri) {
        try {
            val pfd = context.contentResolver.openFileDescriptor(uri, "r")
            if (pfd != null) {
                val renderer = PdfRenderer(pfd)
                totalPages = renderer.pageCount
                val bitmaps = mutableListOf<Bitmap>()
                for (i in 0 until totalPages) {
                    val page = renderer.openPage(i)
                    val bmp = Bitmap.createBitmap(
                        page.width * 2, page.height * 2,
                        Bitmap.Config.ARGB_8888
                    )
                    val matrix = android.graphics.Matrix().apply { postScale(2f, 2f) }
                    page.render(bmp, null, matrix, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                    page.close()
                    bitmaps.add(bmp)
                }
                renderer.close()
                pfd.close()
                pageBitmaps = bitmaps
            }
        } catch (e: Exception) {
            errorMsg = "无法预览此PDF: ${e.localizedMessage}"
        }
    }

    // 缩放重置
    LaunchedEffect(isAnnotating) {
        if (isAnnotating) {
            scale = 1f; offsetX = 0f; offsetY = 0f
        }
    }

    val transformableState = rememberTransformableState { zoomChange, panChange, _ ->
        scale = (scale * zoomChange).coerceIn(1f, 5f)
        if (scale > 1f) {
            offsetX += panChange.x
            offsetY += panChange.y
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        if (errorMsg != null) {
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(Icons.Default.Warning, contentDescription = null, modifier = Modifier.size(64.dp))
                Spacer(modifier = Modifier.height(16.dp))
                Text(errorMsg!!, color = MaterialTheme.colorScheme.error)
            }
        } else if (pageBitmaps.isEmpty()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .transformable(
                        state = transformableState,
                        enabled = !isAnnotating
                    )
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        translationX = offsetX
                        translationY = offsetY
                    }
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    userScrollEnabled = !isAnnotating
                ) {
                    itemsIndexed(pageBitmaps) { pageIndex, bitmap ->
                        PdfPageWithAnnotation(
                            bitmap = bitmap,
                            pageIndex = pageIndex,
                            isAnnotating = isAnnotating,
                            annotationMode = annotationMode,
                            annotationColor = annotationColor,
                            strokeWidth = strokeWidth,
                            savedPaths = savedAnnotations[pageIndex] ?: emptyList(),
                            onPathCompleted = { drawnPath ->
                                onAnnotationAdded(pageIndex, drawnPath)
                            },
                            onEraserUsed = { position ->
                                onEraserPositioned(pageIndex, position)
                            },
                            onTextTapped = { position, color, fontSize ->
                                textDialogPageIndex = pageIndex
                                textDialogPosition = position
                                textDialogColor = color
                                textDialogFontSize = fontSize
                                textInput = ""
                                showTextDialog = true
                            }
                        )
                        Text(
                            text = "第 ${pageIndex + 1} / $totalPages 页",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = 4.dp)
                        )
                        if (pageIndex < pageBitmaps.lastIndex) {
                            @Suppress("DEPRECATION")
                            Divider(
                                modifier = Modifier.padding(horizontal = 32.dp),
                                color = MaterialTheme.colorScheme.outlineVariant
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }

            // 缩放提示
            if (scale > 1f) {
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 8.dp),
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.inverseSurface.copy(alpha = 0.7f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            "${(scale * 100).toInt()}%",
                            color = MaterialTheme.colorScheme.inverseOnSurface,
                            style = MaterialTheme.typography.bodySmall
                        )
                        IconButton(
                            onClick = { scale = 1f; offsetX = 0f; offsetY = 0f },
                            modifier = Modifier.size(20.dp)
                        ) {
                            Icon(
                                Icons.Default.Close,
                                contentDescription = "重置",
                                modifier = Modifier.size(14.dp),
                                tint = MaterialTheme.colorScheme.inverseOnSurface
                            )
                        }
                    }
                }
            }
        }
    }

    // 文字输入对话框
    if (showTextDialog) {
        AlertDialog(
            onDismissRequest = { showTextDialog = false },
            title = { Text("添加文字标注") },
            text = {
                OutlinedTextField(
                    value = textInput,
                    onValueChange = { textInput = it },
                    label = { Text("输入文字") },
                    minLines = 2,
                    maxLines = 5,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (textInput.isNotBlank()) {
                            onTextAnnotationAdded(
                                textDialogPageIndex,
                                textInput,
                                textDialogPosition,
                                textDialogColor,
                                textDialogFontSize
                            )
                        }
                        showTextDialog = false
                    },
                    enabled = textInput.isNotBlank()
                ) {
                    Text("确定")
                }
            },
            dismissButton = {
                TextButton(onClick = { showTextDialog = false }) {
                    Text("取消")
                }
            }
        )
    }
}

@Composable
fun PdfPageWithAnnotation(
    bitmap: Bitmap,
    pageIndex: Int,
    isAnnotating: Boolean,
    annotationMode: AnnotationMode,
    annotationColor: Color,
    strokeWidth: Float,
    savedPaths: List<DrawnPath>,
    onPathCompleted: (DrawnPath) -> Unit,
    onEraserUsed: (Offset) -> Unit,
    onTextTapped: (Offset, Color, Float) -> Unit
) {
    val imageBitmap = remember(bitmap) { bitmap.asImageBitmap() }
    val bitmapWidth = bitmap.width
    val bitmapHeight = bitmap.height

    // 当前正在画的路径点
    var currentPoints by remember { mutableStateOf<List<Offset>>(emptyList()) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        // PDF 页面图片
        Image(
            bitmap = imageBitmap,
            contentDescription = "PDF第${pageIndex + 1}页",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.fillMaxWidth()
        )
        // 标注层
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(bitmapWidth.toFloat() / bitmapHeight.toFloat())
                .pointerInput(isAnnotating, annotationMode, annotationColor, strokeWidth) {
                    if (!isAnnotating) return@pointerInput
                    when (annotationMode) {
                        AnnotationMode.DRAW -> {
                            detectDragGestures(
                                onDragStart = { offset ->
                                    currentPoints = listOf(offset)
                                },
                                onDrag = { change, _ ->
                                    change.consume()
                                    currentPoints = currentPoints + change.position
                                },
                                onDragEnd = {
                                    if (currentPoints.size >= 2) {
                                        onPathCompleted(
                                            DrawnPath(
                                                points = currentPoints,
                                                color = annotationColor,
                                                strokeWidth = strokeWidth * (size.width / bitmapWidth)
                                            )
                                        )
                                    }
                                    currentPoints = emptyList()
                                }
                            )
                        }
                        AnnotationMode.TEXT -> {
                            // 点击放置文字
                            detectTapGestures { offset ->
                                onTextTapped(offset, annotationColor, strokeWidth * (size.width / bitmapWidth))
                            }
                        }
                        AnnotationMode.ERASER -> {
                            var lastEraserPos = Offset.Zero
                            detectDragGestures(
                                onDragStart = { offset -> lastEraserPos = offset },
                                onDrag = { change, _ ->
                                    change.consume()
                                    lastEraserPos = change.position
                                },
                                onDragEnd = { onEraserUsed(lastEraserPos) }
                            )
                        }
                    }
                }
        ) {
            val scaleX = size.width / bitmapWidth

            fun pointsToPath(points: List<Offset>): Path {
                return Path().apply {
                    if (points.isNotEmpty()) {
                        moveTo(points[0].x, points[0].y)
                        for (i in 1 until points.size) {
                            lineTo(points[i].x, points[i].y)
                        }
                    }
                }
            }

            // 绘制已保存的标注
            savedPaths.forEach { drawnPath ->
                if (drawnPath.isText) {
                    // 文字标注
                    val textPaint = Paint().apply {
                        color = drawnPath.color.toArgb()
                        textSize = drawnPath.strokeWidth
                        typeface = Typeface.DEFAULT
                        isAntiAlias = true
                    }
                    val lines = drawnPath.text.split("\n")
                    val lineHeight = drawnPath.strokeWidth * 1.3f
                    drawIntoCanvas { canvas ->
                        lines.forEachIndexed { index, line ->
                            canvas.nativeCanvas.drawText(
                                line,
                                drawnPath.textPosition.x,
                                drawnPath.textPosition.y + lineHeight * (index + 1),
                                textPaint
                            )
                        }
                    }
                } else {
                    // 手绘标注
                    drawPath(
                        path = pointsToPath(drawnPath.points),
                        color = drawnPath.color,
                        style = Stroke(
                            width = drawnPath.strokeWidth,
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round
                        )
                    )
                }
            }
            // 绘制当前正在画的路径
            if (currentPoints.size >= 2) {
                drawPath(
                    path = pointsToPath(currentPoints),
                    color = annotationColor,
                    style = Stroke(
                        width = strokeWidth * scaleX,
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )
            }
        }
    }
}

@Composable
fun ImagePreviewContent(uri: Uri, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var bitmap by remember { mutableStateOf<Bitmap?>(null) }
    var errorMsg by remember { mutableStateOf<String?>(null) }
    var scale by remember { mutableFloatStateOf(1f) }
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(uri) {
        try {
            val inputStream = context.contentResolver.openInputStream(uri)
            bitmap = BitmapFactory.decodeStream(inputStream)
            inputStream?.close()
            if (bitmap == null) {
                errorMsg = "无法加载此图片"
            }
        } catch (e: Exception) {
            errorMsg = "无法预览此图片: ${e.localizedMessage}"
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        if (errorMsg != null) {
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(Icons.Default.Warning, contentDescription = null, modifier = Modifier.size(64.dp))
                Spacer(modifier = Modifier.height(16.dp))
                Text(errorMsg!!, color = MaterialTheme.colorScheme.error)
            }
        } else if (bitmap != null) {
            Image(
                bitmap = bitmap!!.asImageBitmap(),
                contentDescription = "图片预览",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectTransformGestures { _, pan, zoom, _ ->
                            scale = (scale * zoom).coerceIn(0.5f, 5f)
                            offsetX += pan.x
                            offsetY += pan.y
                        }
                    }
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        translationX = offsetX
                        translationY = offsetY
                    }
            )
        } else {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }
}
