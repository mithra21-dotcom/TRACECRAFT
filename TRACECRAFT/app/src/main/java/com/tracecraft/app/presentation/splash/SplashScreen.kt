package com.tracecraft.app.presentation.splash

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tracecraft.app.presentation.components.TraceCraftMark
import com.tracecraft.app.ui.theme.TraceBlue
import com.tracecraft.app.ui.theme.TraceBlueDeep
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val entrance = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        entrance.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        )
        delay(1_050)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(listOf(TraceBlueDeep, TraceBlue))),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawCircle(
                color = Color.White.copy(alpha = 0.045f),
                radius = size.minDimension * 0.38f,
                center = Offset(size.width * 0.97f, size.height * 0.16f),
                style = Stroke(width = 1.5.dp.toPx()),
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.035f),
                radius = size.minDimension * 0.55f,
                center = Offset(size.width * 0.97f, size.height * 0.16f),
                style = Stroke(width = 1.5.dp.toPx()),
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.035f),
                radius = size.minDimension * 0.30f,
                center = Offset(size.width * 0.04f, size.height * 0.88f),
                style = Stroke(width = 1.5.dp.toPx()),
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .graphicsLayer {
                    alpha = entrance.value
                    val scale = 0.86f + entrance.value * 0.14f
                    scaleX = scale
                    scaleY = scale
                    translationY = (1f - entrance.value) * 28.dp.toPx()
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(116.dp)
                    .clip(RoundedCornerShape(34.dp))
                    .background(Color.White.copy(alpha = 0.13f)),
                contentAlignment = Alignment.Center,
            ) {
                TraceCraftMark(
                    modifier = Modifier.padding(27.dp).fillMaxSize(),
                    color = Color.White,
                )
            }
            Spacer(Modifier.height(27.dp))
            Text(
                text = "TRACECRAFT",
                color = Color.White,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 3.2.sp,
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = "Together, we find what matters.",
                color = Color.White.copy(alpha = 0.84f),
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
            )
        }

        Text(
            text = "LOST  ·  FOUND  ·  REUNITED",
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 34.dp),
            color = Color.White.copy(alpha = 0.68f),
            style = MaterialTheme.typography.labelMedium,
            letterSpacing = 1.5.sp,
        )
    }
}
