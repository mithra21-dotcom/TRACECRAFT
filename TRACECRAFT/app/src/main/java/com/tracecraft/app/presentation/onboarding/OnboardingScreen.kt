package com.tracecraft.app.presentation.onboarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Pets
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tracecraft.app.presentation.components.TraceCraftMark
import com.tracecraft.app.ui.theme.TraceBlue
import com.tracecraft.app.ui.theme.TraceBlueTint

private data class OnboardingPage(
    val eyebrow: String,
    val title: String,
    val description: String,
    val artworkLabel: String,
    val icon: ImageVector,
)

private val onboardingPages = listOf(
    OnboardingPage(
        eyebrow = "LOST ITEMS",
        title = "Lost something? Start a trail.",
        description = "Share what went missing and where it was last seen. Your community can help bring it back.",
        artworkLabel = "HELP A LOST ITEM FIND ITS WAY",
        icon = Icons.Outlined.Search,
    ),
    OnboardingPage(
        eyebrow = "FOUND ITEMS",
        title = "Found something? Be the link.",
        description = "Post a helpful description so a lost belonging can find its way back to its owner.",
        artworkLabel = "TURN A FIND INTO A REUNION",
        icon = Icons.Outlined.CheckCircle,
    ),
    OnboardingPage(
        eyebrow = "MISSING PETS",
        title = "Help a missing pet get home.",
        description = "Share a clear alert and last-seen details. Every caring neighbor can make a difference.",
        artworkLabel = "BRING YOUR NEIGHBORHOOD TOGETHER",
        icon = Icons.Outlined.Pets,
    ),
)

@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel,
    onComplete: () -> Unit,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.isComplete) {
        if (state.isComplete) onComplete()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TraceCraftMark(Modifier.size(32.dp))
            Spacer(Modifier.width(10.dp))
            Text(
                text = "TRACECRAFT",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.4.sp,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(Modifier.weight(1f))
            TextButton(
                onClick = viewModel::skip,
                enabled = !state.isCompleting,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            ) {
                Text("Skip")
            }
        }

        Spacer(Modifier.height(8.dp))
        AnimatedContent(
            targetState = state.currentPage,
            modifier = Modifier.weight(1f),
            transitionSpec = {
                (slideInHorizontally(
                    animationSpec = tween(360),
                    initialOffsetX = { it / 6 },
                ) + fadeIn(tween(360))) togetherWith
                    (slideOutHorizontally(
                        animationSpec = tween(260),
                        targetOffsetX = { -it / 8 },
                    ) + fadeOut(tween(260)))
            },
            label = "onboarding-page",
        ) { pageIndex ->
            OnboardingPageContent(
                page = onboardingPages[pageIndex],
                modifier = Modifier.fillMaxSize(),
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            onboardingPages.indices.forEach { index ->
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(width = if (index == state.currentPage) 24.dp else 7.dp, height = 7.dp)
                        .clip(CircleShape)
                        .background(
                            if (index == state.currentPage) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.outline
                            },
                        ),
                )
            }
        }

        state.errorMessage?.let { message ->
            Text(
                text = message,
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
            )
        }

        Button(
            onClick = { viewModel.next(onboardingPages.size) },
            enabled = !state.isCompleting,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(18.dp),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = TraceBlue),
        ) {
            Text(
                text = when {
                    state.isCompleting -> "One moment…"
                    state.currentPage == onboardingPages.lastIndex -> "Get started"
                    else -> "Next"
                },
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
            )
        }
    }
}

@Composable
private fun OnboardingPageContent(
    page: OnboardingPage,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        OnboardingArtwork(page)
        Spacer(Modifier.height(28.dp))
        Text(
            text = page.eyebrow,
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp,
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = page.title,
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.onBackground,
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = page.description,
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            lineHeight = 25.sp,
        )
    }
}

@Composable
private fun OnboardingArtwork(page: OnboardingPage) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(230.dp)
            .clip(RoundedCornerShape(32.dp))
            .background(TraceBlueTint),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 32.dp, top = 26.dp)
                .size(40.dp)
                .background(Color.White.copy(alpha = 0.7f), CircleShape),
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 26.dp, bottom = 38.dp)
                .size(70.dp)
                .background(Color.White.copy(alpha = 0.55f), CircleShape),
        )
        Surface(
            modifier = Modifier.size(124.dp),
            shape = RoundedCornerShape(38.dp),
            color = Color.White,
            shadowElevation = 8.dp,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = page.icon,
                    contentDescription = null,
                    modifier = Modifier.size(58.dp),
                    tint = TraceBlue,
                )
            }
        }
        Surface(
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 18.dp),
            shape = RoundedCornerShape(50),
            color = Color.White,
            contentColor = TraceBlue,
            shadowElevation = 2.dp,
        ) {
            Text(
                text = page.artworkLabel,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp,
            )
        }
    }
}
