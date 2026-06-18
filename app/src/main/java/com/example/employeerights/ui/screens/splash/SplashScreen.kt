package com.example.employeerights.ui.screens.splash

import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Policy
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import com.example.employeerights.ui.AppColors

val AppBackground: Color @Composable get() = AppColors.background
val PrimaryContainer: Color @Composable get() = AppColors.primary
val OnSurfaceVariant: Color @Composable get() = AppColors.onSurfaceVariant
@Composable
fun EmployeeRightsSplashScreen(
    onTransitionToHome: () -> Unit = {}
) {

    var isVisible by remember { mutableStateOf(false) }

    val alpha by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = tween(
            durationMillis = 700,
            easing = LinearOutSlowInEasing
        ),
        label = "Fade In Alpha"
    )

    val translationY by animateDpAsState(
        targetValue = if (isVisible) 0.dp else 25.dp,
        animationSpec = tween(
            durationMillis = 700,
            easing = LinearOutSlowInEasing
        ),
        label = "Slide Up Y"
    )

    LaunchedEffect(Unit) {
        isVisible = true

        delay(1500)

        onTransitionToHome()
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(AppBackground),
            contentAlignment = Alignment.Center
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(
                        horizontal = 20.dp,
                        vertical = 48.dp
                    )
                    .alpha(alpha)
                    .offset(y = translationY),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                Spacer(
                    modifier = Modifier.weight(0.55f)
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {

                    Box(
                        modifier = Modifier
                            .size(96.dp)
                            .background(
                                color = PrimaryContainer.copy(alpha = 0.05f),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Icon(
                            imageVector = Icons.Outlined.Policy,
                            contentDescription = "Policy Icon",
                            modifier = Modifier.size(64.dp),
                            tint = PrimaryContainer
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        Text(
                            text = "دليل حقوق الموظف",
                            color = PrimaryContainer,
                            style = TextStyle(
                                fontSize = 22.sp,
                                lineHeight = 32.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = (-0.02).em
                            )
                        )

                        Text(
                            text = "افهم حقوقك في العمل بسهولة",
                            color = OnSurfaceVariant.copy(alpha = 0.8f),
                            style = TextStyle(
                                fontSize = 16.sp,
                                lineHeight = 26.sp,
                                fontWeight = FontWeight.Normal
                            )
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.Bottom,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    CircularProgressIndicator(
                        modifier = Modifier.size(40.dp),
                        color = PrimaryContainer,
                        strokeWidth = 3.dp,
                        trackColor = PrimaryContainer.copy(alpha = 0.1f)
                    )

                    Spacer(modifier = Modifier.size(60.dp))
                }
            }
        }
    }
}