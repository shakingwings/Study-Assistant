package com.example.studyassistant.ui.resource

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import com.example.studyassistant.data.local.entity.StudyResource
import com.example.studyassistant.ui.navigation.Screen

// 全局 URI 存储，用于导航传递 URI
object UriStore {
    private val map = mutableMapOf<String, Uri>()
    fun put(key: String, uri: Uri) { map[key] = uri }
    fun get(key: String): Uri? = map[key]
    fun generateKey(): String = "uri_${System.nanoTime()}"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResourceScreen(
    navController: NavController,
    viewModel: ResourceViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current

    // Reload items when screen becomes visible (e.g., returning from NoteEditor)
    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            viewModel.reload()
        }
    }

    var showAddMenu by remember { mutableStateOf(false) }
    var showNewFolderDialog by remember { mutableStateOf(false) }
    var showMoveDialog by remember { mutableStateOf<StudyResource?>(null) }
    var showSearch by remember { mutableStateOf(false) }
    var localSearchQuery by remember { mutableStateOf("") }

    // 文件选择器
    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let {
            try {
                context.contentResolver.takePersistableUriPermission(
                    it, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: Exception) {}

            val cursor = context.contentResolver.query(it, null, null, null, null)
            val name = cursor?.use { c ->
                val nameIndex = c.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
                c.moveToFirst()
                if (nameIndex >= 0) c.getString(nameIndex) else "未命名文件"
            } ?: "未命名文件"

            val mimeType = context.contentResolver.getType(it)
            val type = when {
                name.endsWith(".pdf", true) || mimeType?.contains("pdf") == true -> "pdf"
                name.endsWith(".jpg", true) || name.endsWith(".jpeg", true) ||
                name.endsWith(".png", true) || name.endsWith(".gif", true) ||
                mimeType?.startsWith("image") == true -> "image"
                else -> "file"
            }

            viewModel.importFile(it, name, type)
        }
    }

    val displayItems = if (localSearchQuery.isBlank()) uiState.items
    else uiState.items.filter { it.fileName.contains(localSearchQuery, ignoreCase = true) }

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
                    if (uiState.currentFolderId != null || showSearch) {
                        IconButton(onClick = {
                            if (showSearch) {
                                showSearch = false
                                localSearchQuery = ""
                            } else {
                                viewModel.navigateBack()
                            }
                        }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                        }
                    }
                    if (showSearch) {
                        OutlinedTextField(
                            value = localSearchQuery,
                            onValueChange = { localSearchQuery = it },
                            placeholder = { Text("搜索资料...") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    } else {
                        Text(
                            text = uiState.currentFolderName,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(start = 12.dp).weight(1f)
                        )
                    }
                    IconButton(onClick = {
                        showSearch = !showSearch
                        if (!showSearch) localSearchQuery = ""
                    }) {
                        Icon(
                            if (showSearch) Icons.Default.Close else Icons.Default.Search,
                            contentDescription = "搜索"
                        )
                    }
                    Box {
                        IconButton(onClick = { showAddMenu = true }) {
                            Icon(Icons.Default.Add, contentDescription = "添加")
                        }
                        DropdownMenu(
                            expanded = showAddMenu,
                            onDismissRequest = { showAddMenu = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("新建文件夹") },
                                onClick = {
                                    showAddMenu = false
                                    showNewFolderDialog = true
                                },
                                leadingIcon = { Icon(Icons.Default.Folder, contentDescription = null) }
                            )
                            DropdownMenuItem(
                                text = { Text("新建笔记") },
                                onClick = {
                                    showAddMenu = false
                                    navController.navigate(Screen.NoteEditor.createRoute(0))
                                },
                                leadingIcon = { Icon(Icons.Default.Note, contentDescription = null) }
                            )
                            DropdownMenuItem(
                                text = { Text("导入文件") },
                                onClick = {
                                    showAddMenu = false
                                    filePickerLauncher.launch(arrayOf(
                                        "application/pdf",
                                        "image/*",
                                        "application/msword",
                                        "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                                        "text/plain",
                                        "*/*"
                                    ))
                                },
                                leadingIcon = { Icon(Icons.Default.UploadFile, contentDescription = null) }
                            )
                        }
                    }
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Spacer(modifier = Modifier.height(12.dp))
            if (displayItems.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.FolderOpen,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "暂无资料",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            "点击右上角 + 添加",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    itemsIndexed(displayItems) { _, item ->
                        ResourceItemCard(
                            item = item,
                            onClick = {
                                when (item.fileType) {
                                    "folder" -> viewModel.navigateToFolder(item.id, item.fileName)
                                    "note" -> navController.navigate(Screen.NoteEditor.createRoute(item.id))
                                    else -> {
                                        if (item.uri.isNotBlank()) {
                                            val key = UriStore.generateKey()
                                            UriStore.put(key, Uri.parse(item.uri))
                                            navController.navigate(Screen.FilePreview.createRoute(key))
                                        } else if (item.filePath.isNotBlank()) {
                                            val key = UriStore.generateKey()
                                            UriStore.put(key, Uri.parse("file://${item.filePath}"))
                                            navController.navigate(Screen.FilePreview.createRoute(key))
                                        }
                                    }
                                }
                            },
                            onMove = { showMoveDialog = item },
                            onMoveUp = { viewModel.moveUp(item) },
                            onMoveDown = { viewModel.moveDown(item) },
                            onDelete = { viewModel.deleteItem(item) }
                        )
                    }
                }
            }
        }
    }

    // 新建文件夹对话框
    if (showNewFolderDialog) {
        var name by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showNewFolderDialog = false },
            title = { Text("新建文件夹") },
            text = {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("文件夹名称") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (name.isNotBlank()) {
                            viewModel.addFolder(name)
                            showNewFolderDialog = false
                        }
                    },
                    enabled = name.isNotBlank()
                ) { Text("创建") }
            },
            dismissButton = {
                TextButton(onClick = { showNewFolderDialog = false }) { Text("取消") }
            }
        )
    }

    // 移动到文件夹对话框
    showMoveDialog?.let { itemToMove ->
        val folders = uiState.items.filter { it.fileType == "folder" && it.id != itemToMove.id }
        AlertDialog(
            onDismissRequest = { showMoveDialog = null },
            title = { Text("移动到文件夹") },
            text = {
                if (folders.isEmpty()) {
                    Text("暂无文件夹，请先创建文件夹")
                } else {
                    Column {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.moveItem(itemToMove, null)
                                    showMoveDialog = null
                                }
                        ) {
                            Text("根目录", modifier = Modifier.padding(16.dp))
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        folders.forEach { folder ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        viewModel.moveItem(itemToMove, folder.id)
                                        showMoveDialog = null
                                    }
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Default.Folder, contentDescription = null, modifier = Modifier.size(20.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(folder.fileName)
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showMoveDialog = null }) { Text("取消") }
            }
        )
    }
}

@Composable
fun ResourceItemCard(
    item: StudyResource,
    onClick: () -> Unit,
    onMove: () -> Unit,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
    onDelete: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = when (item.fileType) {
                    "folder" -> Icons.Default.Folder
                    "note" -> Icons.Default.Note
                    "pdf" -> Icons.Default.PictureAsPdf
                    "image" -> Icons.Default.Image
                    else -> Icons.Default.InsertDriveFile
                },
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = when (item.fileType) {
                    "folder" -> MaterialTheme.colorScheme.primary
                    "note" -> MaterialTheme.colorScheme.tertiary
                    else -> MaterialTheme.colorScheme.secondary
                }
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = item.fileName, fontWeight = FontWeight.Bold)
                Text(
                    text = when (item.fileType) {
                        "folder" -> "文件夹"
                        "note" -> if (item.content.isNotBlank()) item.content.take(30) else "空笔记"
                        "pdf" -> "PDF文档"
                        "image" -> "图片"
                        else -> "文件"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
            Box {
                IconButton(onClick = { showMenu = true }) {
                    Icon(Icons.Default.MoreVert, contentDescription = "更多")
                }
                DropdownMenu(
                    expanded = showMenu,
                    onDismissRequest = { showMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("上移") },
                        onClick = { showMenu = false; onMoveUp() },
                        leadingIcon = { Icon(Icons.Default.ArrowUpward, contentDescription = null) }
                    )
                    DropdownMenuItem(
                        text = { Text("下移") },
                        onClick = { showMenu = false; onMoveDown() },
                        leadingIcon = { Icon(Icons.Default.ArrowDownward, contentDescription = null) }
                    )
                    if (item.fileType != "folder") {
                        DropdownMenuItem(
                            text = { Text("移动到...") },
                            onClick = { showMenu = false; onMove() },
                            leadingIcon = { Icon(Icons.Default.DriveFileMove, contentDescription = null) }
                        )
                    }
                    DropdownMenuItem(
                        text = { Text("删除") },
                        onClick = { showMenu = false; showDeleteConfirm = true },
                        leadingIcon = { Icon(Icons.Default.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.error) }
                    )
                }
            }
        }
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("确认删除") },
            text = { Text("确定要删除「${item.fileName}」吗？") },
            confirmButton = {
                TextButton(onClick = {
                    onDelete()
                    showDeleteConfirm = false
                }) { Text("删除", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) { Text("取消") }
            }
        )
    }
}
