package com.hoods.nexusai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import com.hoods.nexusai.domain.Note
import com.hoods.nexusai.ui.NoteViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditNoteScreen(
    viewModel: NoteViewModel,
    noteId: Long? = null,
    onNavigateBack: () -> Unit
) {
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var tagsInput by remember { mutableStateOf("") }
    
    val predefinedColors = listOf(
        Color(0xFFFFFFFF), 
        Color(0xFFFFCDD2), 
        Color(0xFFF8BBD0), 
        Color(0xFFE1BEE7), 
        Color(0xFFD1C4E9), 
        Color(0xFFC5CAE9), 
        Color(0xFFBBDEFB), 
        Color(0xFFB3E5FC), 
        Color(0xFFB2EBF2), 
        Color(0xFFB2DFDB), 
        Color(0xFFC8E6C9), 
        Color(0xFFDCEDC8), 
        Color(0xFFF0F4C3), 
        Color(0xFFFFF9C4), 
        Color(0xFFFFECB3), 
        Color(0xFFFFE0B2), 
        Color(0xFFFFCCBC), 
        Color(0xFFD7CCC8)
    )
    
    var selectedColor by remember { mutableIntStateOf(predefinedColors[0].toArgb()) }

    LaunchedEffect(noteId) {
        if (noteId != null) {
            val note = viewModel.getNoteById(noteId)
            note?.let {
                title = it.title
                content = it.content
                tagsInput = it.tags.joinToString(", ")
                selectedColor = it.color
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (noteId == null) "Add Note" else "Edit Note") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            val tagsList = tagsInput.split(",")
                                .map { it.trim() }
                                .filter { it.isNotEmpty() }
                            
                            val updatedNote = Note(
                                id = noteId ?: 0L,
                                title = title.ifBlank { "Untitled" },
                                content = content,
                                color = selectedColor,
                                tags = tagsList,
                                timestamp = System.currentTimeMillis(),
                                embedding = ByteArray(0) 
                            )
                            viewModel.saveNote(updatedNote)
                            onNavigateBack()
                        }
                    ) {
                        Icon(Icons.Default.Check, contentDescription = "Save Note")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("Content") },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = tagsInput,
                onValueChange = { tagsInput = it },
                label = { Text("Tags (comma separated)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))
            
            Text("Note Color", style = MaterialTheme.typography.bodyMedium)
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                predefinedColors.take(6).forEach { color ->
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(color)
                            .border(
                                width = if (selectedColor == color.toArgb()) 2.dp else 1.dp,
                                color = if (selectedColor == color.toArgb()) MaterialTheme.colorScheme.primary else Color.Gray.copy(alpha = 0.5f),
                                shape = CircleShape
                            )
                            .clickable {
                                selectedColor = color.toArgb()
                            }
                    )
                }
            }
        }
    }
}
