package com.example.employeerights.ui.screens.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import com.example.employeerights.ui.LemonadaFontFamily
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.employeerights.R
import com.example.employeerights.ui.components.AppBottomNavigationBar
import com.example.employeerights.ui.navigation.Screen
import com.example.employeerights.ui.AppColors
val PrimaryDark: Color @Composable get() = AppColors.primary
val BackgroundColor: Color @Composable get() = AppColors.background
val CardBackground: Color @Composable get() = AppColors.surface
val TextGray: Color @Composable get() = AppColors.onSurfaceVariant
val IconBgBlue: Color @Composable get() = AppColors.surfaceContainerHigh
val CalculatorBlue: Color @Composable get() = AppColors.secondary
val CalculatorBgBlue: Color @Composable get() = AppColors.secondaryContainer.copy(alpha = 0.15f)
val ShieldGray: Color @Composable get() = AppColors.outlineVariant
val CairoFontFamily = FontFamily(
    Font(R.font.lemonada)
)
val AppTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = LemonadaFontFamily,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 32.sp,
        letterSpacing = 0.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = LemonadaFontFamily,
        fontSize = 15.sp,
        fontWeight = FontWeight.SemiBold,
        lineHeight = 22.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = LemonadaFontFamily,
        fontSize = 13.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 18.sp
    ),
    bodySmall = TextStyle(
        fontFamily = LemonadaFontFamily,
        fontSize = 12.sp,
        fontWeight = FontWeight.Normal,
        lineHeight = 18.sp
    ),
    labelMedium = TextStyle(
        fontFamily = LemonadaFontFamily,
        fontSize = 10.sp,
        fontWeight = FontWeight.Medium
    )
)
@Composable
fun EmployeeRightsHomeScreen(
    navController: NavController,
    onNavigate: (String) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        containerColor = BackgroundColor,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            AppBottomNavigationBar(
                navController = navController,
                currentRoute = "home"
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val isDark = com.example.employeerights.ui.LocalDarkTheme.current
                val toggleTheme = com.example.employeerights.ui.LocalThemeToggle.current

                androidx.compose.material3.IconButton(onClick = { toggleTheme() }) {
                    Icon(
                        imageVector = if (isDark) androidx.compose.material.icons.Icons.Outlined.LightMode else androidx.compose.material.icons.Icons.Outlined.DarkMode,
                        contentDescription = "Toggle Theme",
                        tint = PrimaryDark
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HeroSection()
            Spacer(modifier = Modifier.height(32.dp))
            NavigationSections(
                onNavigate = onNavigate
            )

            Spacer(modifier = Modifier.height(24.dp))
            MoodArea()
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun NavigationSections(
    onNavigate: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        NavigationCard(
            title = "نظام العمل الأساسي",
            subtitle = "الحقوق والواجبات الأساسية للموظف",
            icon = Icons.Default.Gavel,
            iconTint = PrimaryDark,
            iconBgColor = IconBgBlue,
            titleColor = PrimaryDark,
            onClick = {
                onNavigate(Screen.Details.route)
            }
        )

        NavigationCard(
            title = "أنواع الإجازات",
            subtitle = "السنوية، المرضية، وإجازات الأمومة",
            icon = Icons.Default.DateRange,
            iconTint = PrimaryDark,
            iconBgColor = IconBgBlue,
            titleColor = PrimaryDark,
            onClick = {
                onNavigate(Screen.Leaves.route)
            }
        )

        NavigationCard(
            title = "الاستقالة ونهاية الخدمة",
            subtitle = "إجراءات إنهاء التعاقد ومستحقاتك",
            icon = Icons.AutoMirrored.Filled.ExitToApp,
            iconTint = PrimaryDark,
            iconBgColor = IconBgBlue,
            titleColor = PrimaryDark,
            onClick = {
                onNavigate(Screen.Resignation.route)
            }
        )

        NavigationCard(
            title = "حاسبة نهاية الخدمة",
            subtitle = "احسب مكافأة نهاية الخدمة بدقة",
            icon = Icons.Default.Calculate,
            iconTint = CalculatorBlue,
            iconBgColor = CalculatorBgBlue,
            titleColor = CalculatorBlue,
            border = BorderStroke(1.dp, CalculatorBlue.copy(alpha = 0.15f)),
            onClick = {
                onNavigate(Screen.Calculator.route)
            }
        )
    }
}

@Composable
fun NavigationCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconTint: Color,
    iconBgColor: Color,
    titleColor: Color,
    border: BorderStroke? = null,
    trailingIcon: ImageVector = Icons.Default.KeyboardArrowLeft,
    onClick: () -> Unit = {}
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 1.dp,
                shape = RoundedCornerShape(12.dp),
                spotColor = Color(0x08000000),
                ambientColor = Color(0x04000000)
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(color = Color.LightGray),
                onClick = onClick
            ),
        color = CardBackground,
        shape = RoundedCornerShape(12.dp),
        border = border
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 14.dp, vertical = 12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
              Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(iconBgColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = title,
                        style = AppTypography.headlineMedium,
                        color = titleColor,
                        textAlign = TextAlign.End,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = subtitle,
                        style = AppTypography.bodySmall,
                        color = TextGray,
                        textAlign = TextAlign.End,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            Icon(
                imageVector = trailingIcon,
                contentDescription = null,
                tint = if (trailingIcon == Icons.Default.Calculate) CalculatorBlue else Color(0xFFC4C4C4),
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun HeroSection() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.End
    ) {
        Text(
            text = "دليل حقوق الموظف",
            style = AppTypography.displayLarge,
            color = PrimaryDark,
            textAlign = TextAlign.End,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "اختر قسماً للاستكشاف",
            style = AppTypography.bodyMedium,
            color = TextGray,
            textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun MoodArea() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 120.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(AppColors.surfaceContainerLow)
            .padding(vertical = 16.dp, horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.VerifiedUser,
                contentDescription = null,
                tint = ShieldGray,
                modifier = Modifier.size(30.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "نحن هنا لضمان معرفتك الكاملة بحقوقك المهنية\nوفقاً لأنظمة العمل المعتمدة.",
                style = AppTypography.bodySmall,
                color = ShieldGray,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )
        }
    }
}
