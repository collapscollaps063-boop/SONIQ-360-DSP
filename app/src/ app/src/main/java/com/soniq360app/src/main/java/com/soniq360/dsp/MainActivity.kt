
package com.soniq360.dsp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF080B12)
private val Panel = Color(0xFF151B27)
private val Accent = Color(0xFF00BFFF)

private val frequencies = listOf(
    "20", "25", "31.5", "40", "50", "63", "80",
    "100", "125", "160", "200", "250", "315",
    "400", "500", "630", "800", "1k", "1.25k",
    "1.6k", "2k", "2.5k", "3.15k", "4k",
    "5k", "6.3k", "8k", "10k", "12.5k",
    "16k", "20k"
)

data class DSPControl(
    val name: String,
    val min: Float,
    val max: Float,
    val initial: Float
)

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
    var enabled by remember { mutableStateOf(true) }
    var selected by remember { mutableStateOf<String?>(null) }

    var bass by remember { mutableFloatStateOf(5f) }
    var vocal by remember { mutableFloatStateOf(5f) }
    var spatial by remember { mutableFloatStateOf(5f) }

    val eq = remember {
        mutableStateListOf<Float>().apply {
            repeat(31) { add(0f) }
        }
    }

    val values = remember {
        mutableStateMapOf<String, Float>()
    }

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
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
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

                HorizontalDivider(color = Accent)

                if (selected == null) {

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
                            verticalArrangement =
                                Arrangement.spacedBy(12.dp)
                        ) {
                            Text("DSP MASTER ENGINE")

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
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
                                valueRange = 0f..10f,
                                enabled = enabled
                            )

                            Text("Vocal Clarity: ${vocal.toInt()}")
                            Slider(
                                value = vocal,
                                onValueChange = { vocal = it },
                                valueRange = 0f..10f,
                                enabled = enabled
                            )

                            Text("Spatial 360: ${spatial.toInt()}")
                            Slider(
                                value = spatial,
                                onValueChange = { spatial = it },
                                valueRange = 0f..10f,
                                enabled = enabled
                            )
                        }
                    }

                    Text("ADVANCED DSP MODULES", fontSize = 20.sp)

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

                    modules.forEach { module ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = Panel
                            )
                        ) {
                            TextButton(
                                onClick = { selected = module },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(5.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment =
                                        Alignment.CenterVertically
                                ) {
                                    Text(
                                        module,
                                        color = Color.White,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Text("›", color = Accent, fontSize = 25.sp)
                                }
                            }
                        }
                    }

                    Text(
                        "Profile: $mode",
                        color = Accent
                    )

                } else {

                    ModuleScreen(
                        module = selected!!,
                        values = values,
                        eq = eq,
                        onBack = { selected = null }
                    )
                }

                Text(
                    "SONIQ 360 DSP | Version 1.1",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun ModuleScreen(
    module: String,
    values: SnapshotStateMap<String, Float>,
    eq: androidx.compose.runtime.snapshots.SnapshotStateList<Float>,
    onBack: () -> Unit
) {
    val controls = when (module) {

        "Parametric Equalizer" -> listOf(
            DSPControl("Frequency (Hz)", 20f, 20000f, 1000f),
            DSPControl("Gain (dB)", -15f, 15f, 0f),
            DSPControl("Q Factor", 0.1f, 10f, 1f)
        )

        "Arbitrary Response EQ" -> listOf(
            DSPControl("Low Frequency (Hz)", 20f, 1000f, 80f),
            DSPControl("High Frequency (Hz)", 1000f, 20000f, 12000f),
            DSPControl("Gain (dB)", -15f, 15f, 0f),
            DSPControl("Response Shape", 0f, 10f, 5f)
        )

        "FIR / IIR Filters" -> listOf(
            DSPControl("Cutoff Frequency", 20f, 20000f, 1000f),
            DSPControl("Filter Order", 1f, 12f, 4f),
            DSPControl("Resonance", 0.1f, 10f, 1f)
        )

        "Dynamic EQ" -> listOf(
            DSPControl("Threshold (dB)", -60f, 0f, -20f),
            DSPControl("Ratio", 1f, 20f, 2f),
            DSPControl("Attack (ms)", 1f, 200f, 20f),
            DSPControl("Release (ms)", 10f, 1000f, 150f)
        )

        "Multiband Compressor" -> listOf(
            DSPControl("Low Band", 0f, 10f, 5f),
            DSPControl("Mid Band", 0f, 10f, 5f),
            DSPControl("High Band", 0f, 10f, 5f),
            DSPControl("Compression", 0f, 10f, 3f)
        )

        "Bass Enhancement" -> listOf(
            DSPControl("Sub Bass", 0f, 12f, 3f),
            DSPControl("Bass Punch", 0f, 12f, 5f),
            DSPControl("Harmonic Bass", 0f, 12f, 3f),
            DSPControl("Bass Frequency", 20f, 250f, 55f)
        )

        "Harmonic Exciter" -> listOf(
            DSPControl("Intensity", 0f, 10f, 3f),
            DSPControl("Harmonics", 0f, 10f, 4f),
            DSPControl("Brightness", 0f, 10f, 3f)
        )

        "HRTF Spatial Audio" -> listOf(
            DSPControl("Spatial Width", 0f, 10f, 5f),
            DSPControl("Virtual Elevation", 0f, 10f, 5f),
            DSPControl("Depth", 0f, 10f, 5f),
            DSPControl("HRTF Intensity", 0f, 10f, 5f)
        )

        "360 Surround Engine" -> listOf(
            DSPControl("Surround Width", 0f, 10f, 5f),
            DSPControl("Room Size", 0f, 10f, 4f),
            DSPControl("Early Reflections", 0f, 10f, 3f)
        )

        "Phase Correction" -> listOf(
            DSPControl("Phase Shift", -180f, 180f, 0f),
            DSPControl("Correction Amount", 0f, 100f, 0f)
        )

        "Time Alignment" -> listOf(
            DSPControl("Left Delay (ms)", 0f, 30f, 0f),
            DSPControl("Right Delay (ms)", 0f, 30f, 0f),
            DSPControl("Center Delay (ms)", 0f, 30f, 0f)
        )

        else -> emptyList()
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        OutlinedButton(onClick = onBack) {
            Text("‹ BACK TO DSP")
        }

        Text(
            module,
            color = Accent,
            fontSize = 23.sp
        )

        HorizontalDivider(color = Accent)

        if (module == "31 Band Graphic EQ") {

            Text("31 FREQUENCY BANDS")
            Text("Gain range: -15 dB to +15 dB")

            frequencies.forEachIndexed { index, frequency ->
                Column {
                    Text(
                        "$frequency Hz  |  ${"%.1f".format(java.util.Locale.US, eq[index])} dB",
                        color = Color.White
                    )
                    Slider(
                        value = eq[index],
                        onValueChange = { eq[index] = it },
                        valueRange = -15f..15f
                    )
                }
            }

            OutlinedButton(
                onClick = {
                    for (i in 0 until 31) eq[i] = 0f
                }
            ) {
                Text("RESET ALL BANDS")
            }

        } else if (module == "FFT Spectrum Analyzer") {

            Text("AUDIO SPECTRUM ANALYZER")
            Text(
                "Live FFT visualization requires an audio capture and analysis engine.",
                color = Color.LightGray
            )

            Text("Frequency analysis: not connected")
            Text("FFT size: 2048")
            Text("Sample rate: 48000 Hz")

        } else {

            controls.forEach { control ->
                val key = "$module:${control.name}"
                val current = values[key] ?: control.initial

                Column {
                    Text(
                        "${control.name}: ${
                            "%.2f".format(java.util.Locale.US, current)
                        }",
                        color = Color.White
                    )

                    Slider(
                        value = current,
                        onValueChange = { values[key] = it },
                        valueRange = control.min..control.max
                    )
                }
            }

            OutlinedButton(
                onClick = {
                    controls.forEach {
                        values["$module:${it.name}"] = it.initial
                    }
                }
            ) {
                Text("RESET MODULE")
            }
        }

        Text(
            "Settings are currently interface-level controls.",
            color = Color.Gray,
            fontSize = 12.sp
        )
    }
}

