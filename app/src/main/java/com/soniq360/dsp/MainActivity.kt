
package com.soniq360.dsp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF080B12)
private val Panel = Color(0xFF151B27)
private val Accent = Color(0xFF00BFFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SoniqApp() }
    }
}

@Composable
fun SoniqApp() {
    var mode by remember { mutableStateOf("CAR AUDIO") }
    var bass by remember { mutableFloatStateOf(5f) }
    var vocal by remember { mutableFloatStateOf(5f) }
    var spatial by remember { mutableFloatStateOf(5f) }
    var enabled by remember { mutableStateOf(true) }
    var selectedModule by remember { mutableStateOf<String?>(null) }

    val modules = listOf(
        "31 Band Graphic EQ",
        "Parametric Equalizer",
        "Arbitrary Response EQ",
        "FIR / IIR Filters",
        "Dynamic EQ",
        "Multiband Compressor",
        "Bass Enhancement",
        "Harmonic Exciter",
        "HRTF Spatial Audio",
        "360 Surround Engine",
        "Phase Correction",
        "Time Alignment",
        "FFT Spectrum Analyzer"
    )

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Background,
            surface = Panel
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Text(
                    "SONIQ 360 DSP",
                    fontSize = 29.sp,
                    color = Accent
                )

                Text(
                    "PROFESSIONAL AUDIO PROCESSOR",
                    color = Color.LightGray
                )

                HorizontalDivider()

                Text("AUDIO PROFILE", fontSize = 18.sp)

                listOf(
                    "PHONE HI-FI",
                    "CAR AUDIO",
                    "HEADPHONE 360"
                ).forEach { profile ->
                    Button(
                        onClick = { mode = profile },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor =
                                if (mode == profile) Accent else Panel
                        )
                    ) {
                        Text(profile)
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Panel
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("DSP MASTER ENGINE")

                        Row {
                            Text("Master Enable")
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

                        Text("Vocal Clarity: ${vocal.toInt()}")
                        Slider(
                            value = vocal,
                            onValueChange = { vocal = it },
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
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Panel
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            "ADVANCED DSP MODULES",
                            fontSize = 19.sp,
                            color = Accent
                        )

                        modules.forEach { module ->
                            OutlinedButton(
                                onClick = {
                                    selectedModule = module
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    "⚙  $module",
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                Text("Profile: $mode", color = Accent)

                Text(
                    "SONIQ 360 DSP | Version 1.0",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }

    selectedModule?.let { module ->
        var value by remember(module) {
            mutableFloatStateOf(5f)
        }

        AlertDialog(
            onDismissRequest = {
                selectedModule = null
            },
            containerColor = Panel,
            title = {
                Text(module, color = Accent)
            },
            text = {
                Column {
                    Text("MODULE CONTROL", color = Color.White)
                    Text("Intensity: ${value.toInt()}")

                    Slider(
                        value = value,
                        onValueChange = { value = it },
                        valueRange = 0f..10f
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    selectedModule = null
                }) {
                    Text("SAVE", color = Accent)
                }
            },
            dismissButton = {
                TextButton(onClick = {
                    selectedModule = null
                }) {
                    Text("CLOSE", color = Color.White)
                }
            }
        )
    }
}

