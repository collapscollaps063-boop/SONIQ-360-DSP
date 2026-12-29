
package com.soniq360.dsp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
            SoniqApp()
        }
    }
}

@Composable
fun SoniqApp() {
    var mode by remember { mutableStateOf("CAR AUDIO") }
    var bass by remember { mutableFloatStateOf(5f) }
    var clarity by remember { mutableFloatStateOf(5f) }
    var spatial by remember { mutableFloatStateOf(5f) }
    var enabled by remember { mutableStateOf(true) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFF00BFFF),
            background = Color(0xFF080B12),
            surface = Color(0xFF151B27)
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFF080B12)
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Text(
                    "SONIQ 360",
                    fontSize = 30.sp,
                    color = Color(0xFF00BFFF)
                )

                Text(
                    "PROFESSIONAL DSP AUDIO ENGINE",
                    color = Color.LightGray
                )

                HorizontalDivider()

                Text("AUDIO PROFILE", fontSize = 18.sp)

                listOf(
                    "PHONE HI-FI",
                    "CAR AUDIO",
                    "HEADPHONE 360"
                ).forEach { item ->
                    Button(
                        onClick = { mode = item },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                if (mode == item)
                                    Color(0xFF087EAD)
                                else Color(0xFF202A39)
                        )
                    ) {
                        Text(item)
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement =
                            Arrangement.spacedBy(12.dp)
                    ) {
                        Text("DSP MASTER CONTROL")

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("DSP ENGINE")
                            Spacer(Modifier.weight(1f))
                            Switch(
                                checked = enabled,
                                onCheckedChange = { enabled = it }
                            )
                        }

                        Text("Bass Impact: ${bass.toInt()}")
                        Slider(
                            value = bass,
                            onValueChange = { bass = it },
                            valueRange = 0f..10f
                        )

                        Text("Vocal Clarity: ${clarity.toInt()}")
                        Slider(
                            value = clarity,
                            onValueChange = { clarity = it },
                            valueRange = 0f..10f
                        )

                        Text("Spatial 360: ${spatial.toInt()}")
                        Slider(
                            value = spatial,
                            onValueChange = { spatial = it },
                            valueRange = 0f..10f
                        )
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("ADVANCED MODULES")
                        Text("Graphic Equalizer")
                        Text("Parametric Equalizer")
                        Text("Arbitrary Response EQ")
                        Text("HRTF Spatial Audio")
                        Text("Dynamic Bass Engine")
                        Text("Phase & Time Alignment")
                        Text("Audio Spectrum Analyzer")
                    }
                }

                Text(
                    "SONIQ 360 DSP • Android Audio",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
