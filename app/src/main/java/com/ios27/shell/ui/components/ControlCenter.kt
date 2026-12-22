package com.ios27.shell.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ios27.shell.data.IconStyle
import com.ios27.shell.data.ShellState
import com.ios27.shell.ui.theme.liquidGlassSurface

@Composable
fun ControlCenterOverlay(
    state: ShellState,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 48.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Control Center",
                color = Color.White,
                fontSize = 22.sp
            )
            TextButton(onClick = onDismiss) {
                Text("Gata", color = Color.White.copy(alpha = 0.9f))
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            GlassToggleTile(
                icon = Icons.Rounded.Wifi,
                label = "Wi-Fi",
                state = state,
                modifier = Modifier.weight(1f)
            )
            GlassToggleTile(
                icon = Icons.Rounded.Bluetooth,
                label = "Bluetooth",
                state = state,
                modifier = Modifier.weight(1f)
            )
            GlassToggleTile(
                icon = Icons.Rounded.FlashlightOn,
                label = "Lanternă",
                state = state,
                modifier = Modifier.weight(1f)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .liquidGlassSurface(state.liquidGlassLevel, state.reduceTransparency, 26.dp)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Liquid Glass (Clear ↔ Tinted)", color = Color.White, fontSize = 15.sp)
            Slider(
                value = state.liquidGlassLevel,
                onValueChange = { state.updateGlassLevel(it) },
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = Color.White.copy(alpha = 0.85f),
                    inactiveTrackColor = Color.White.copy(alpha = 0.25f)
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Reduce Transparency", color = Color.White.copy(alpha = 0.9f), fontSize = 14.sp)
                Switch(
                    checked = state.reduceTransparency,
                    onCheckedChange = { state.toggleReduceTransparency(it) }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconStyle.entries.forEach { style ->
                    FilterChip(
                        selected = state.iconStyle == style,
                        onClick = { state.updateIconStyle(style) },
                        label = { Text(style.name.lowercase().replaceFirstChar { it.uppercase() }, fontSize = 11.sp) }
                    )
                }
            }
        }
    }
}

@Composable
private fun GlassToggleTile(
    icon: ImageVector,
    label: String,
    state: ShellState,
    modifier: Modifier = Modifier
) {
    var active by remember { mutableStateOf(false) }
    Column(
        modifier = modifier
            .height(92.dp)
            .liquidGlassSurface(state.liquidGlassLevel, state.reduceTransparency, 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        IconButton(onClick = { active = !active }) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (active) Color(0xFF0A84FF) else Color.White
            )
        }
        Text(label, color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp)
    }
}
