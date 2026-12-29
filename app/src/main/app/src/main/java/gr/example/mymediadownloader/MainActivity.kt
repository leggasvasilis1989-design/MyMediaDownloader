package gr.example.mymediadownloader

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var url by remember { mutableStateOf("") }
            var format by remember { mutableStateOf("MP3") }
            var message by remember { mutableStateOf("Επικόλλησε έναν σύνδεσμο") }

            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFF21B879),
                    background = Color(0xFF101218),
                    surface = Color(0xFF1D222C)
                )
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF101218)
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(22.dp)
                    ) {
                        Text(
                            "MY MEDIA DOWNLOADER",
                            color = Color(0xFF21B879),
                            fontSize = 23.sp
                        )

                        Text("YouTube • Instagram • TikTok")

                        OutlinedTextField(
                            value = url,
                            onValueChange = { url = it },
                            label = { Text("Επικόλλησε σύνδεσμο") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Text("Επιλογή μορφής")

                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            listOf("MP3", "MP4").forEach {
                                FilterChip(
                                    selected = format == it,
                                    onClick = { format = it },
                                    label = { Text(it) }
                                )
                            }
                        }

                        Button(
                            onClick = {
                                val uri = runCatching {
                                    Uri.parse(url.trim())
                                }.getOrNull()

                                if (uri != null &&
                                    uri.scheme in listOf("http", "https") &&
                                    !uri.host.isNullOrBlank()
                                ) {
                                    startActivity(
                                        Intent(Intent.ACTION_VIEW, uri)
                                    )
                                    message = "Άνοιγμα συνδέσμου"
                                } else {
                                    message = "Βάλε έναν έγκυρο σύνδεσμο"
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Άνοιγμα συνδέσμου")
                        }

                        Text("📁 Τα αρχεία μου")
                        Text(message, color = Color.LightGray)

                        Spacer(Modifier.weight(1f))

                        Text(
                            "Χωρίς διαφημίσεις • Χωρίς συνδρομή",
                            color = Color(0xFF21B879)
                        )
                    }
                }
            }
        }
    }
}
