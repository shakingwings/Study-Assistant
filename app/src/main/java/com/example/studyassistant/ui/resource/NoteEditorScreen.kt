package com.example.studyassistant.ui.resource

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.studyassistant.data.repository.ResourceRepository
import com.example.studyassistant.data.repository.UserRepository
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteEditorScreen(
    navController: NavController,
    noteId: Long = 0,
    resourceRepository: ResourceRepository,
    userRepository: UserRepository
) {
    val scope = rememberCoroutineScope()
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var textFieldValue by remember { mutableStateOf(TextFieldValue("")) }
    var isPreview by remember { mutableStateOf(false) }
    var showColorPicker by remember { mutableStateOf(false) }
    var showSizePicker by remember { mutableStateOf(false) }
    var showUnsavedDialog by remember { mutableStateOf(false) }
    var isLoaded by remember { mutableStateOf(false) }
    var examMode by remember { mutableStateOf("考研") }

    // Load existing note and exam mode
    LaunchedEffect(noteId) {
        try {
            val settings = userRepository.getUserSettingsOnce()
            examMode = settings?.examMode ?: "考研"
        } catch (_: Exception) {}
        if (noteId > 0) {
            val resource = resourceRepository.getResourceById(noteId)
            if (resource != null) {
                title = resource.fileName
                content = resource.content
                textFieldValue = TextFieldValue(content)
                isLoaded = true
            }
        } else {
            isLoaded = true
        }
    }

    fun insertTag(tag: String, value: String = "") {
        val selection = textFieldValue.selection
        val (newText, newCursor) = RichTextParser.insertTag(
            content, selection.start, selection.end, tag, value
        )
        content = newText
        textFieldValue = TextFieldValue(
            text = newText,
            selection = TextRange(newCursor)
        )
    }

    fun saveNote() {
        if (title.isBlank()) return
        scope.launch {
            try {
                if (noteId > 0) {
                    resourceRepository.updateNoteContent(noteId, content)
                } else {
                    resourceRepository.addNote(examMode, title, content, null)
                }
            } catch (_: Exception) {}
        }
        navController.popBackStack()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(onClick = {
                        if (content.isNotBlank() || title.isNotBlank()) {
                            showUnsavedDialog = true
                        } else {
                            navController.popBackStack()
                        }
                    }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                },
                actions = {
                    TextButton(onClick = { saveNote() }) {
                        Text("保存", fontWeight = FontWeight.Bold)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Title input
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                placeholder = { Text("输入标题...") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                textStyle = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Format toolbar
            FormatToolbar(
                onBold = { insertTag("b") },
                onItalic = { insertTag("italic") },
                onH1 = { insertTag("h1") },
                onH2 = { insertTag("h2") },
                onCenter = { insertTag("center") },
                onColor = { showColorPicker = true },
                onSize = { showSizePicker = true }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Content area
            if (isPreview) {
                // Preview mode
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp)
                ) {
                    Text(
                        text = RichTextParser.toAnnotatedString(content),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else {
                // Edit mode
                BasicTextField(
                    value = textFieldValue,
                    onValueChange = { newValue ->
                        content = newValue.text
                        textFieldValue = newValue
                    },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    textStyle = MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    ),
                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                    decorationBox = { innerTextField ->
                        Box {
                            if (content.isEmpty()) {
                                Text(
                                    "输入笔记内容...\n支持格式: [b]加粗[/b] [h1]标题[/h1] [center]居中[/center]",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            innerTextField()
                        }
                    }
                )
            }

            // Bottom bar
            Surface(
                tonalElevation = 3.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Preview toggle
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { isPreview = !isPreview }
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            if (isPreview) Icons.Default.Edit else Icons.Default.Visibility,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            if (isPreview) "编辑" else "预览",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    // Character count
                    Text(
                        text = "${content.length} 字",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    // Color picker dialog
    if (showColorPicker) {
        ColorPickerDialog(
            onDismiss = { showColorPicker = false },
            onColorSelected = { hex ->
                showColorPicker = false
                insertTag("color", hex)
            }
        )
    }

    // Size picker dialog
    if (showSizePicker) {
        SizePickerDialog(
            onDismiss = { showSizePicker = false },
            onSizeSelected = { size ->
                showSizePicker = false
                insertTag("size", size.toString())
            }
        )
    }

    // Unsaved changes dialog
    if (showUnsavedDialog) {
        AlertDialog(
            onDismissRequest = { showUnsavedDialog = false },
            title = { Text("未保存的更改") },
            text = { Text("您有未保存的更改，确定要离开吗？") },
            confirmButton = {
                TextButton(onClick = {
                    showUnsavedDialog = false
                    navController.popBackStack()
                }) {
                    Text("离开", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showUnsavedDialog = false }) {
                    Text("取消")
                }
            }
        )
    }
}

@Composable
fun FormatToolbar(
    onBold: () -> Unit,
    onItalic: () -> Unit,
    onH1: () -> Unit,
    onH2: () -> Unit,
    onCenter: () -> Unit,
    onColor: () -> Unit,
    onSize: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        FormatButton("B", onBold, bold = true)
        FormatButton("I", onItalic, italic = true)
        FormatButton("H1", onH1)
        FormatButton("H2", onH2)
        FormatButton("≡", onCenter)
        FormatButton("A", onColor, tint = MaterialTheme.colorScheme.error)
        FormatButton("Aa", onSize)
    }
}

@Composable
fun FormatButton(
    text: String,
    onClick: () -> Unit,
    bold: Boolean = false,
    italic: Boolean = false,
    tint: Color = MaterialTheme.colorScheme.onSurface
) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick),
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
                fontStyle = if (italic) androidx.compose.ui.text.font.FontStyle.Italic else androidx.compose.ui.text.font.FontStyle.Normal
            ),
            color = tint
        )
    }
}

@Composable
fun ColorPickerDialog(
    onDismiss: () -> Unit,
    onColorSelected: (String) -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("选择颜色") },
        text = {
            Column {
                val colors = RichTextParser.presetColors
                for (row in colors.chunked(4)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        for ((hex, name) in row) {
                            val color = try {
                                Color(android.graphics.Color.parseColor("#$hex"))
                            } catch (_: Exception) {
                                Color.Gray
                            }
                            Surface(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .clickable { onColorSelected(hex) },
                                color = color,
                                shape = CircleShape
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        name,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("取消")
            }
        }
    )
}

@Composable
fun SizePickerDialog(
    onDismiss: () -> Unit,
    onSizeSelected: (Int) -> Unit
) {
    val sizes = listOf(12 to "小", 16 to "中", 20 to "大", 24 to "特大", 32 to "超大")

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("选择字号") },
        text = {
            Column {
                for ((size, name) in sizes) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onSizeSelected(size) }
                            .padding(vertical = 4.dp),
                    ) {
                        Text(
                            "$name (${size}sp)",
                            modifier = Modifier.padding(12.dp),
                            fontSize = size.sp
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("取消")
            }
        }
    )
}
