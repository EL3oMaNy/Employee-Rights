package com.example.employeerights.ui.screens.calculator

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.employeerights.ui.AppColors
import com.example.employeerights.ui.AppSpacing
import com.example.employeerights.ui.AppTypography
import com.example.employeerights.ui.components.AppBottomNavigationBar
import java.text.NumberFormat
import java.util.Locale
@Composable
fun EndOfServiceCalculatorScreen( navController: NavController) {
    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
    val scrollState = rememberScrollState()
    val focusManager = LocalFocusManager.current

        Scaffold(
            bottomBar = {
                AppBottomNavigationBar(
                    navController = navController,
                    currentRoute = "calculator"
                )
            },
            containerColor = AppColors.background,
            topBar = {
            TopNavigationBar(
                title = "الحاسبة",
                navController = navController
            )
        }    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { focusManager.clearFocus() }
                .verticalScroll(scrollState)
                .padding(horizontal = AppSpacing.marginMobile)
                .padding(bottom = AppSpacing.xl),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(modifier = Modifier.widthIn(max = 448.dp)) {
                HeroSection(
                    title = "حاسبة مكافأة نهاية الخدمة",
                    subtitle = "أدخل بياناتك لتقدير مكافأتك بناءً على اللوائح الحالية"
                )
                CalculatorForm()
            }
        }
    }
}
}
@Composable
private fun TopNavigationBar(
    title: String,
    navController: NavController
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = AppSpacing.marginMobile,
                vertical = AppSpacing.md
            ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = title,
            style = AppTypography.headlineMdMobile,
            color = AppColors.primary
        )

        IconButton(
            onClick = {
                navController.popBackStack()
            },
            modifier = Modifier
                .clip(CircleShape)
                .background(Color.Transparent)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                contentDescription = "Back",
                tint = AppColors.primary
            )
        }
    }
}

@Composable
private fun HeroSection(title: String, subtitle: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = AppSpacing.xl, bottom = AppSpacing.xxl),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = title,
            style = AppTypography.headlineLgMobile,
            color = AppColors.primary,
            modifier = Modifier.padding(bottom = AppSpacing.sm)
        )
        Text(
            text = subtitle,
            style = AppTypography.bodyMd,
            color = AppColors.onSurfaceVariant
        )
    }
}

@Composable
private fun DetailCard(title: String, icon: ImageVector) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = AppColors.surfaceContainerLow,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(AppSpacing.md),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = AppColors.secondary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(AppSpacing.md))
            Text(
                text = title,
                style = AppTypography.headlineMd,
                color = AppColors.onSurface
            )
        }
    }
}

@Composable
private fun CalculatorForm() {
    var yearsInput by rememberSaveable { mutableStateOf("") }
    var salaryInput by rememberSaveable { mutableStateOf("") }
    var calculatedReward by rememberSaveable { mutableStateOf<Double?>(null) }
    var showError by rememberSaveable { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.lg)) {
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = AppColors.surface,
            shadowElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(AppSpacing.lg),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.lg)
            ) {
                InputField(
                    label = "عدد سنوات الخدمة",
                    placeholder = "مثلاً: 5",
                    icon = Icons.Outlined.EventAvailable,
                    value = yearsInput,
                    onValueChange = {
                        yearsInput = it
                        showError = false
                    }
                )

                InputField(
                    label = "الراتب الأساسي",
                    placeholder = "مثلاً: 6000 ريال",
                    icon = Icons.Outlined.Payments,
                    value = salaryInput,
                    onValueChange = {
                        salaryInput = it
                        showError = false
                    }
                )

                if (showError) {
                    Text(
                        text = "يرجى إدخال قيم صحيحة للسنوات والراتب",
                        color = Color(0xFFEF4444),
                        style = AppTypography.labelMd
                    )
                }

                Button(
                    onClick = {
                        val years = yearsInput.toDoubleOrNull()
                        val salary = salaryInput.toDoubleOrNull()
                        if (years != null && salary != null && years > 0 && salary > 0) {
                            calculatedReward = if (years <= 5) {
                                years * (salary / 2.0)
                            } else {
                                (5 * (salary / 2.0)) + ((years - 5) * salary)
                            }
                            showError = false
                        } else {
                            showError = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppColors.primary,
                        contentColor = AppColors.onPrimary
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "احسب المكافأة",
                            style = AppTypography.headlineMd
                        )
                        Icon(
                            imageVector = Icons.Outlined.Calculate,
                            contentDescription = null
                        )
                    }
                }
            }
        }

        AnimatedVisibility(
            visible = calculatedReward != null,
            enter = fadeIn(animationSpec = tween(400)) + slideInVertically(
                initialOffsetY = { 40 },
                animationSpec = tween(400)
            )
        ) {
            calculatedReward?.let { reward ->
                ResultCard(rewardAmount = reward)
            }
        }
    }
}

@Composable
private fun InputField(
    label: String,
    placeholder: String,
    icon: ImageVector,
    value: String,
    onValueChange: (String) -> Unit
) {
    var isFocused by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.xs)) {
        Text(
            text = label,
            style = AppTypography.labelMd,
            color = AppColors.onSurfaceVariant
        )

        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            textStyle = AppTypography.bodyMd.copy(
                color = AppColors.onSurface,
                textAlign = TextAlign.Left
            ),
            cursorBrush = SolidColor(AppColors.primary),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .onFocusChanged {
                    isFocused = it.isFocused
                }
                .clip(RoundedCornerShape(12.dp))
                .background(AppColors.surfaceContainerLow)
                .border(
                    width = if (isFocused) 2.dp else 0.dp,
                    color = if (isFocused)
                        AppColors.primary
                    else
                        Color.Transparent,
                    shape = RoundedCornerShape(12.dp)
                ),
            decorationBox = { innerTextField ->

                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = AppSpacing.lg),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.CenterEnd
                    ) {

                        if (value.isEmpty()) {
                            Text(
                                text = placeholder,
                                style = AppTypography.bodyMd,
                                color = AppColors.outlineVariant,
                                textAlign = TextAlign.Right
                            )
                        }

                        innerTextField()
                    }

                    Spacer(
                        modifier = Modifier.width(16.dp)
                    )

                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (isFocused)
                            AppColors.primary
                        else
                            AppColors.outlineVariant,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        )
    }
}

@Composable
private fun ResultCard(rewardAmount: Double) {
    val formattedAmount = remember(rewardAmount) {
        val formatter = NumberFormat.getNumberInstance(Locale.US).apply {
            minimumFractionDigits = 2
            maximumFractionDigits = 2
        }
        formatter.format(rewardAmount)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(AppColors.secondaryContainer.copy(alpha = 0.1f))
            .border(
                width = 1.dp,
                color = AppColors.secondaryContainer.copy(alpha = 0.2f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(AppSpacing.xl)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "إجمالي المكافأة التقديرية",
                style = AppTypography.labelMd,
                color = AppColors.secondary,
                modifier = Modifier.padding(bottom = AppSpacing.sm)
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.sm)
            ) {
                Text(
                    text = formattedAmount,
                    style = AppTypography.displayLg,
                    color = AppColors.primary
                )
                Text(
                    text = "ريال",
                    style = AppTypography.bodyLg,
                    color = AppColors.primary
                )
            }
            Text(
                text = "تم الحساب بناءً على نظام العمل السعودي (نصف شهر لأول 5 سنوات، وشهر لكل سنة تالية)",
                style = AppTypography.bodySm,
                color = AppColors.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = AppSpacing.md)
            )
        }
    }
}