package io.github.stonecaper1lab.chit.ui.editor

import android.content.Context
import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import io.github.stonecaper1lab.chit.ui.NotesViewModel
import io.github.stonecaper1lab.chit.ui.components.ActionButton
import io.github.stonecaper1lab.chit.ui.components.Header
import io.github.stonecaper1lab.chit.ui.components.noteColorNames
import io.github.stonecaper1lab.chit.ui.components.noteColors
import io.github.stonecaper1lab.chit.ui.markdown.MarkdownView

private fun share(context: Context, title: String, body: String) {
    val send = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, title)
        putExtra(Intent.EXTRA_TEXT, body)
    }
    context.startActivity(Intent.createChooser(send, null))
}

/** Floating pill toolbar, expressive-style, instead of a row of header buttons. */
@Composable
private fun ColumnScope.EditorToolbar(vm: NotesViewModel) {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.secondaryContainer,
        tonalElevation = 3.dp,
        modifier = Modifier.align(Alignment.CenterHorizontally).padding(12.dp),
    ) {
        Row(Modifier.padding(4.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            if (!vm.preview) {
                TextButton(
                    onClick = vm::insertChecklist,
                    modifier = Modifier.semantics { contentDescription = "Add checklist item" },
                ) { Text("☐ Checklist") }
            }
            if (vm.preview) {
                Button(
                    onClick = vm::togglePreview,
                    modifier = Modifier.semantics { contentDescription = "Switch to editing" },
                ) { Text("Edit") }
            } else {
                TextButton(
                    onClick = vm::togglePreview,
                    modifier = Modifier.semantics { contentDescription = "Switch to preview" },
                ) { Text("Preview") }
            }
        }
    }
}

@Composable
fun EditorScreen(vm: NotesViewModel) {
    BackHandler { vm.closeEditor() }
    val context = LocalContext.current
    var menu by remember { mutableStateOf(false) }
    var colors by remember { mutableStateOf(false) }
    val transparent = TextFieldDefaults.colors(
        focusedContainerColor = Color.Transparent,
        unfocusedContainerColor = Color.Transparent,
        focusedIndicatorColor = Color.Transparent,
        unfocusedIndicatorColor = Color.Transparent,
    )

    Scaffold { pad ->
        Column(Modifier.padding(pad).fillMaxSize().imePadding()) {
            Header(title = "", onBack = { vm.closeEditor() }) {
                Box {
                    ActionButton("⋮", "More options") { menu = true }
                    DropdownMenu(expanded = menu, onDismissRequest = { menu = false }) {
                        DropdownMenuItem(
                            text = { Text(if (vm.current.pinned) "Unpin" else "Pin") },
                            onClick = { menu = false; vm.togglePin() },
                        )
                        DropdownMenuItem(
                            text = { Text("Colour") },
                            onClick = { menu = false; colors = true },
                        )
                        DropdownMenuItem(
                            text = { Text("Share") },
                            onClick = { menu = false; share(context, vm.title, vm.body.text) },
                        )
                        DropdownMenuItem(
                            text = { Text(if (vm.current.archived) "Unarchive" else "Archive") },
                            onClick = { menu = false; vm.toggleArchive() },
                        )
                        DropdownMenuItem(
                            text = { Text("Move to trash") },
                            onClick = { menu = false; vm.trashCurrent() },
                        )
                    }
                }
            }

            if (!vm.editorReady) {
                Spacer(Modifier.weight(1f))
            } else if (vm.preview) {
                Column(
                    Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp),
                ) {
                    if (vm.title.isNotBlank()) {
                        Text(
                            vm.title,
                            style = MaterialTheme.typography.headlineMedium,
                            modifier = Modifier.padding(bottom = 12.dp),
                        )
                    }
                    MarkdownView(vm.body.text, onToggle = vm::toggleCheck)
                }
            } else {
                TextField(
                    value = vm.title,
                    onValueChange = vm::onTitle,
                    placeholder = { Text("Title", style = MaterialTheme.typography.headlineSmall) },
                    textStyle = MaterialTheme.typography.headlineSmall,
                    colors = transparent,
                    modifier = Modifier.fillMaxWidth(),
                )
                TextField(
                    value = vm.body,
                    onValueChange = vm::onBody,
                    placeholder = { Text("Note (Markdown supported)") },
                    textStyle = MaterialTheme.typography.bodyLarge,
                    colors = transparent,
                    modifier = Modifier.fillMaxWidth().weight(1f),
                )
            }

            if (vm.editorReady) EditorToolbar(vm)
        }
    }

    if (colors) {
        AlertDialog(
            onDismissRequest = { colors = false },
            confirmButton = { TextButton(onClick = { colors = false }) { Text("Close") } },
            title = { Text("Colour") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    noteColors.indices.chunked(4).forEach { rowIdx ->
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            rowIdx.forEach { i ->
                                val selected = vm.current.color == i
                                Box(
                                    Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(noteColors[i] ?: MaterialTheme.colorScheme.surfaceContainerHigh)
                                        .border(
                                            if (selected) 3.dp else 1.dp,
                                            if (selected) MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.outline,
                                            CircleShape,
                                        )
                                        .clickable(onClickLabel = noteColorNames[i]) {
                                            vm.setColor(i)
                                            colors = false
                                        }
                                        .semantics { contentDescription = noteColorNames[i] },
                                )
                            }
                        }
                    }
                }
            },
        )
    }
}
