package io.github.stonecaper1lab.chit.ui.about

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.stonecaper1lab.chit.ui.NotesViewModel
import io.github.stonecaper1lab.chit.ui.Screen
import io.github.stonecaper1lab.chit.ui.components.AppMark
import io.github.stonecaper1lab.chit.ui.components.Group
import io.github.stonecaper1lab.chit.ui.components.Header
import io.github.stonecaper1lab.chit.ui.components.SectionTitle

private const val REPO = "https://github.com/stonecaper1-lab/Chit"

@Composable
fun AboutScreen(vm: NotesViewModel) {
    BackHandler { vm.go(Screen.Notes) }
    val context = LocalContext.current
    val version = remember {
        runCatching { context.packageManager.getPackageInfo(context.packageName, 0).versionName }.getOrNull() ?: ""
    }
    fun openUrl(url: String) {
        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
    }

    Scaffold { pad ->
        Column(
            Modifier
                .padding(pad)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
        ) {
            Header("About", onBack = { vm.go(Screen.Notes) })

            Column(
                Modifier.fillMaxWidth().padding(vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                AppMark(Modifier.size(112.dp))
                Spacer(Modifier.height(16.dp))
                Text("Chit", style = MaterialTheme.typography.displaySmall)
                Spacer(Modifier.height(8.dp))
                Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                    Text(
                        "Version $version",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    )
                }
                Text(
                    "A tiny note-taking app that takes notes.\nRevolutionary, we know.",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                )
            }

            SectionTitle("Principles")
            Group {
                Text(
                    "• No ads, no trackers, no accounts, no \"engagement metrics\".\n" +
                        "• Your notes live on this phone as plain Markdown you can export any time.\n" +
                        "• The only network use is the optional update check, off by default.\n" +
                        "• Free software under GPL-3.0-or-later. Read it, fork it, fix it.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp),
                )
            }

            SectionTitle("Source")
            Group {
                Row(
                    Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Button(onClick = { openUrl(REPO) }) { Text("Source code") }
                    FilledTonalButton(onClick = { openUrl("$REPO/issues") }) { Text("Report a bug") }
                }
                Row(
                    Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilledTonalButton(onClick = { openUrl("$REPO/releases") }) { Text("Releases") }
                    FilledTonalButton(onClick = { openUrl("$REPO/blob/main/LICENSE") }) { Text("Licence") }
                }
            }

            SectionTitle("Built with")
            Group {
                Text(
                    "Kotlin (Apache-2.0)\n" +
                        "Jetpack Compose and Material 3 (Apache-2.0)\n" +
                        "AndroidX Room, Lifecycle and Activity (Apache-2.0)\n" +
                        "Material Design 3 Expressive by Google, used as a design guide",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp),
                )
            }

            SectionTitle("Made with AI")
            Group {
                Text(
                    "Built with AI assistance (Claude), then tested and published by a human.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(16.dp),
                )
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}
