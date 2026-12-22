package com.ios27.shell.ui

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.drawable.toBitmap
import com.ios27.shell.data.AppInfo
import com.ios27.shell.data.IconStyle
import com.ios27.shell.data.ShellState
import com.ios27.shell.ui.components.ControlCenterOverlay
import com.ios27.shell.ui.theme.iosBackdropBlur
import com.ios27.shell.ui.theme.liquidGlassSurface

@Composable
fun HomeScreen(
    apps: List<AppInfo>,
    state: ShellState
) {
    val context = LocalContext.current
    var showControlCenter by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF0E1B3A), Color(0xFF28173F), Color(0xFF0B1020))
                )
            )
            .pointerInput(Unit) {
                detectVerticalDragGestures { _, dragAmount ->
                    if (dragAmount > 25f) showControlCenter = true
                    if (dragAmount < -25f) showControlCenter = false
                }
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .iosBackdropBlur(state.liquidGlassLevel, state.reduceTransparency, active = showControlCenter)
                .padding(top = 56.dp, bottom = 24.dp, start = 16.dp, end = 16.dp)
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(apps.take(24), key = { it.packageName }) { app ->
                    AppIconItem(app = app, style = state.iconStyle, glassLevel = state.liquidGlassLevel) {
                        val launchIntent: Intent? = context.packageManager.getLaunchIntentForPackage(app.packageName)
                        if (launchIntent != null) context.startActivity(launchIntent)
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(84.dp)
                    .liquidGlassSurface(state.liquidGlassLevel, state.reduceTransparency, 32.dp)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                apps.take(4).forEach { app ->
                    Image(
                        bitmap = app.icon.toBitmap(128, 128).asImageBitmap(),
                        contentDescription = app.label,
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable {
                                val intent = context.packageManager.getLaunchIntentForPackage(app.packageName)
                                if (intent != null) context.startActivity(intent)
                            }
                    )
                }
            }
        }

        AnimatedVisibility(
            visible = showControlCenter,
            enter = fadeIn() + slideInVertically { -it / 4 },
            exit = fadeOut() + slideOutVertically { -it / 4 }
        ) {
            ControlCenterOverlay(
                state = state,
                onDismiss = { showControlCenter = false }
            )
        }
    }
}

@Composable
private fun AppIconItem(
    app: AppInfo,
    style: IconStyle,
    glassLevel: Float,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier.clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        val alpha = when (style) {
            IconStyle.CLEAR -> 0.72f + glassLevel * 0.2f
            else -> 1f
        }
        Image(
            bitmap = app.icon.toBitmap(128, 128).asImageBitmap(),
            contentDescription = app.label,
            alpha = alpha,
            modifier = Modifier
                .size(58.dp)
                .clip(RoundedCornerShape(15.dp))
        )
        Text(
            text = app.label,
            color = Color.White,
            fontSize = 11.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}
