package com.bt.aiphotoeditor.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Blue = Color(0xFF2563EB)
private val PaleBlue = Color(0xFFEFF6FF)
private val Ink = Color(0xFF14213D)

private data class Tool(val title: String, val subtitle: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditorApp() {
    var selectedImage by remember { mutableStateOf<Uri?>(null) }
    var activeTool by remember { mutableStateOf<String?>(null) }
    var showAccount by remember { mutableStateOf(false) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { selectedImage = it }
    val tools = listOf(
        Tool("Background Remover", "Remove or replace background", Icons.Default.LayersClear),
        Tool("Photo Enhancer HD", "Improve clarity and detail", Icons.Default.AutoFixHigh),
        Tool("AI Portrait & Beauty", "Portrait retouching tools", Icons.Default.FaceRetouchingNatural),
        Tool("Old Photo Restoration", "Repair faded memories", Icons.Default.History),
        Tool("Object Remover", "Erase unwanted objects", Icons.Default.ContentCut)
    )

    MaterialTheme(colorScheme = lightColorScheme(primary = Blue, background = Color(0xFFF8FAFF), surface = Color.White)) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Column { Text("AI Photo Editor", fontWeight = FontWeight.Bold, color = Ink); Text("by BT Media Tech", fontSize = 12.sp, color = Color.Gray) } },
                    actions = { IconButton(onClick = { showAccount = true }) { Icon(Icons.Default.AccountCircle, contentDescription = "Account", tint = Blue) } },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
                )
            },
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(selected = true, onClick = { activeTool = null }, icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
                    NavigationBarItem(selected = false, onClick = { activeTool = "History" }, icon = { Icon(Icons.Default.History, null) }, label = { Text("History") })
                    NavigationBarItem(selected = false, onClick = { showAccount = true }, icon = { Icon(Icons.Default.Person, null) }, label = { Text("Account") })
                }
            },
            containerColor = Color(0xFFF8FAFF)
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp)) {
                Spacer(Modifier.height(16.dp))
                Text("Make every photo", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Ink)
                Text("look its best.", fontSize = 27.sp, fontWeight = FontWeight.Bold, color = Blue)
                Spacer(Modifier.height(6.dp))
                Text("Edit • Enhance • Restore • Create", color = Color.Gray, fontSize = 14.sp)
                Spacer(Modifier.height(18.dp))
                Surface(color = Blue, shape = RoundedCornerShape(22.dp), modifier = Modifier.fillMaxWidth().clickable { picker.launch("image/*") }) {
                    Column(Modifier.padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.AddPhotoAlternate, contentDescription = null, tint = Color.White, modifier = Modifier.size(38.dp))
                        Spacer(Modifier.height(8.dp))
                        Text("Choose a photo", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text("Select an image from your device", color = Color.White.copy(alpha = .85f), fontSize = 12.sp)
                    }
                }
                selectedImage?.let {
                    Spacer(Modifier.height(10.dp))
                    Text("Photo selected", color = Blue, fontWeight = FontWeight.SemiBold)
                    Text(it.lastPathSegment ?: "Image ready", color = Color.Gray, fontSize = 12.sp)
                }
                Spacer(Modifier.height(22.dp))
                Text("AI TOOLS", fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
                Spacer(Modifier.height(10.dp))
                LazyVerticalGrid(columns = GridCells.Fixed(2), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                    items(tools) { tool ->
                        Surface(shape = RoundedCornerShape(18.dp), color = Color.White, shadowElevation = 1.dp, modifier = Modifier.fillMaxWidth().clickable { activeTool = tool.title }) {
                            Column(Modifier.padding(15.dp)) {
                                Box(Modifier.size(42.dp).clip(RoundedCornerShape(13.dp)).background(PaleBlue), contentAlignment = Alignment.Center) { Icon(tool.icon, null, tint = Blue) }
                                Spacer(Modifier.height(12.dp))
                                Text(tool.title, fontWeight = FontWeight.Bold, color = Ink, fontSize = 14.sp)
                                Spacer(Modifier.height(4.dp))
                                Text(tool.subtitle, color = Color.Gray, fontSize = 11.sp, lineHeight = 15.sp)
                            }
                        }
                    }
                }
                Text("Free tools • Premium features coming soon", color = Color.Gray, fontSize = 11.sp, modifier = Modifier.align(Alignment.CenterHorizontally).padding(bottom = 8.dp))
            }
        }

        if (activeTool != null) {
            AlertDialog(onDismissRequest = { activeTool = null },
                title = { Text(activeTool ?: "") },
                text = { Text(if (activeTool == "History") "Your edited photos will appear here. Local history is planned for the next build." else "Choose a photo first. AI processing will be connected after the secure API provider is selected. This preview does not yet modify photos.") },
                confirmButton = { TextButton(onClick = { activeTool = null; if (selectedImage == null) picker.launch("image/*") }) { Text(if (selectedImage == null) "Choose photo" else "OK") } },
                dismissButton = { TextButton(onClick = { activeTool = null }) { Text("Close") } }
            )
        }
        if (showAccount) {
            AlertDialog(onDismissRequest = { showAccount = false }, title = { Text("Your account") },
                text = { Text("Guest mode is available. Google Sign-In, cloud sync and premium account management will be added in a later integration step.") },
                confirmButton = { TextButton(onClick = { showAccount = false }) { Text("Continue as guest") } })
        }
    }
}
