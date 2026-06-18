package com.example.employeerights.ui.screens.details
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.navigation.NavController
import com.example.employeerights.ui.AppColors
import com.example.employeerights.ui.AppSpacing
import com.example.employeerights.ui.AppTypography
import com.example.employeerights.ui.components.AppBottomNavigationBar
@Composable
fun DetailsScreen(navController: NavController) {
    // Enforce RTL Layout
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        val scrollState = rememberScrollState()

        val scrollProgress by remember {
            derivedStateOf {
                if (scrollState.maxValue > 0) {
                    scrollState.value.toFloat() / scrollState.maxValue.toFloat()
                } else 0f
            }
        }

        Scaffold(
            containerColor = AppColors.surface,
            contentColor = AppColors.onSurface,
            topBar = {
                TopNavigationBar(
                    scrollProgress = scrollProgress,
                    navController = navController
                )
            },
            bottomBar = {
                AppBottomNavigationBar(
                    navController = navController,
                    currentRoute = "details"
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(scrollState)
                    .padding(horizontal = AppSpacing.marginMobile)
                    .padding(bottom = 100.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(modifier = Modifier.widthIn(max = 768.dp)) {
                    HeroSection()
                    FeaturedImage()
                    ArticleContent()
                }
            }
        }
    }
}

@Composable
private fun TopNavigationBar(
    scrollProgress: Float,
    navController: NavController
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.surface.copy(alpha = 0.9f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacing.marginMobile, vertical = AppSpacing.md),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically

        ) {
            Text(
                text = "حقوق الموظف",
                style = AppTypography.headlineMdMobile,
                color = AppColors.primary,

            )
            IconButton(
                onClick = {  navController.popBackStack() },
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Color.Transparent)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                    contentDescription = "Forward",
                    tint = AppColors.primary
                )
            }
        }

        // Reading Progress Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(AppColors.surfaceVariant)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction = scrollProgress)
                    .fillMaxHeight()
                    .background(AppColors.secondary)
            )
        }
    }
}

@Composable
private fun HeroSection() {
    Column(modifier = Modifier.padding(vertical = AppSpacing.xl)) {
        Text(
            text = "نظام العمل الأساسي",
            style = AppTypography.labelMd,
            color = AppColors.secondary,
            modifier = Modifier.padding(bottom = AppSpacing.sm)
        )
        Text(
            text = "دليل حقوق وواجبات الموظف في القطاع الخاص",
            style = AppTypography.displayLg,
            color = AppColors.primary,
            modifier = Modifier.padding(bottom = AppSpacing.md)
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(AppSpacing.md),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.CalendarToday,
                    contentDescription = null,
                    tint = AppColors.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "تم التحديث: أكتوبر ٢٠٢٣",
                    style = AppTypography.bodySm,
                    color = AppColors.onSurfaceVariant
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = AppColors.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "٨ دقائق قراءة",
                    style = AppTypography.bodySm,
                    color = AppColors.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun FeaturedImage() {
    AsyncImage(
        model = "https://lh3.googleusercontent.com/aida-public/AB6AXuBjlYgSh9oVjRQK4pF_vOZBGoN3Xq6PTivqNoIMWBOrDB2Ja4Dbg_l65lqFMgHKJRU4OUUdGbIvkB50Axk1A_Q-CDpyMqyCZy_DkWK_dsWNlBC__p3YOf0ph6Utopt35JBkZx8xN6QJOjEOEq0UgIxEngFqAgdN30b6ncxAsbSYCAPCOJkx7lWwMcSH9b4RK98eu1jLErFZgX62fQYzd7ECjgZ0bY2dGr57_DF5arjAbGJl94XOvG4miAwDUo_Rf9K7a0-PSKdFfNc",
        contentDescription = "Document",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = AppSpacing.xxl)
            .aspectRatio(16f / 9f)
            .clip(RoundedCornerShape(12.dp))
    )
}

@Composable
private fun ArticleContent() {
    Column(verticalArrangement = Arrangement.spacedBy(AppSpacing.xxl)) {
        Text(
            text = "يهدف نظام العمل إلى تنظيم العلاقة التعاقدية بين صاحب العمل والعامل، بما يضمن حقوق الطرفين ويحقق الاستقرار في بيئة العمل. إن وعيك بحقوقك هو الخطوة الأولى نحو مستقبل مهني آمن.",
            style = AppTypography.bodyLg,
            color = AppColors.onSurface,
            modifier = Modifier.padding(bottom = AppSpacing.lg)
        )

        Column {
            SectionHeader(title = "عقد العمل")
            Spacer(modifier = Modifier.height(AppSpacing.md))
            Text(
                text = "يُعد عقد العمل هو المرجع الأساسي الذي يحدد العلاقة بينك وبين المنشأة. يجب أن يكون العقد مكتوباً، ويُسلم للعامل نسخة منه. في حال عدم وجود عقد مكتوب، يحق للعامل إثبات حقوقه بكافة طرق الإثبات.",
                style = AppTypography.bodyMd,
                color = AppColors.onSurfaceVariant,
                modifier = Modifier.padding(bottom = AppSpacing.md)
            )
            Column(
                verticalArrangement = Arrangement.spacedBy(AppSpacing.sm),
                modifier = Modifier.padding(end = AppSpacing.md)
            ) {
                ChecklistItem("يجب أن يتضمن العقد الراتب الأساسي، البدلات، ومدة العقد.")
                ChecklistItem("فترة التجربة لا تتجاوز ٩٠ يوماً، ما لم يتفق الطرفان كتابة على تمديدها.")
            }
        }

        // Section: Working Hours
        Column {
            SectionHeader(title = "ساعات العمل")
            Spacer(modifier = Modifier.height(AppSpacing.md))
            Text(
                text = "حدد النظام الحد الأقصى لساعات العمل الفعلية بـ ٨ ساعات يومياً أو ٤٨ ساعة أسبوعياً. وفي شهر رمضان المبارك، تنخفض هذه الساعات للمسلمين لتصبح ٦ ساعات يومياً أو ٣٦ ساعة أسبوعياً.",
                style = AppTypography.bodyMd,
                color = AppColors.onSurfaceVariant,
                modifier = Modifier.padding(bottom = AppSpacing.md)
            )

            // Sub-card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(AppColors.secondaryContainer.copy(alpha = 0.05f))
                    .border(1.dp, AppColors.secondaryContainer.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                    .padding(AppSpacing.lg)
            ) {
                Column {
                    Text(
                        text = "العمل الإضافي",
                        style = AppTypography.headlineMdMobile,
                        color = AppColors.secondary,
                        modifier = Modifier.padding(bottom = AppSpacing.sm)
                    )
                    Text(
                        text = "في حال تكليف العامل بساعات إضافية، يجب أن يتقاضى أجراً يعادل أجر الساعة مضافاً إليه ٥٠٪ من أجره الأساسي.",
                        style = AppTypography.bodyMd,
                        color = AppColors.onSurfaceVariant
                    )
                }
            }
        }

        // Section: Leave
        Column {
            SectionHeader(title = "الإجازات والعطلات")
            Spacer(modifier = Modifier.height(AppSpacing.md))
            Text(
                text = "للعامل الحق في إجازة سنوية لا تقل عن ٢١ يوماً مدفوعة الأجر، تزداد لتصل إلى ٣٠ يوماً إذا أمضى العامل في خدمة صاحب العمل ٥ سنوات متصلة.",
                style = AppTypography.bodyMd,
                color = AppColors.onSurfaceVariant,
                modifier = Modifier.padding(bottom = AppSpacing.md)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(AppSpacing.md)
            ) {
                LeaveCard(
                    modifier = Modifier.weight(1f),
                    title = "إجازة الأعياد",
                    description = "٤ أيام مدفوعة الأجر لكل من عيد الفطر وعيد الأضحى."
                )
                LeaveCard(
                    modifier = Modifier.weight(1f),
                    title = "الإجازة المرضية",
                    description = "حق العامل في إجازة مرضية مدفوعة الأجر بالكامل لأول ٣٠ يوماً."
                )
            }
        }

        InteractiveSummaryCard()

        Text(
            text = "هذا الدليل لأغراض إرشادية فقط ولا يحل محل الاستشارة القانونية الرسمية.",
            style = AppTypography.bodySm.copy(fontStyle = FontStyle.Italic),
            color = AppColors.onSurface.copy(alpha = 0.6f),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = AppSpacing.xl, bottom = AppSpacing.lg)
                .wrapContentWidth(Alignment.CenterHorizontally)
        )
    }
}

@Composable
private fun SectionHeader(title: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .width(4.dp)
                .height(28.dp)
                .background(AppColors.secondary)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            style = AppTypography.headlineLg,
            color = AppColors.primary
        )
    }
}

@Composable
private fun ChecklistItem(text: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            imageVector = Icons.Outlined.CheckCircle,
            contentDescription = "Check",
            tint = AppColors.secondary,
            modifier = Modifier
                .size(20.dp)
                .padding(top = 2.dp)
        )
        Text(
            text = text,
            style = AppTypography.bodyMd,
            color = AppColors.onSurface
        )
    }
}

@Composable
private fun LeaveCard(modifier: Modifier = Modifier, title: String, description: String) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(AppColors.surfaceContainer)
            .border(1.dp, AppColors.outlineVariant.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
            .padding(AppSpacing.md)
    ) {
        Column {
            Text(
                text = title,
                style = AppTypography.labelMd,
                color = AppColors.secondary,
                modifier = Modifier.padding(bottom = AppSpacing.xs)
            )
            Text(
                text = description,
                style = AppTypography.bodySm,
                color = AppColors.onSurface
            )
        }
    }
}

@Composable
private fun InteractiveSummaryCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(AppColors.primary)
            .padding(AppSpacing.xl)
    ) {
        Box(
            modifier = Modifier
                .size(192.dp)
                .offset(x = (-40).dp, y = 40.dp)
                .clip(CircleShape)
                .background(AppColors.secondaryContainer.copy(alpha = 0.2f))
                .blur(32.dp)
                .align(Alignment.BottomStart)
        )
        Box(
            modifier = Modifier
                .size(128.dp)
                .offset(x = 40.dp, y = (-40).dp)
                .clip(CircleShape)
                .background(AppColors.secondary.copy(alpha = 0.1f))
                .blur(24.dp)
                .align(Alignment.TopEnd)
        )

        Column(
            modifier = Modifier.align(Alignment.CenterStart)
        ) {
            Text(
                text = "هل لديك استفسار قانوني؟",
                style = AppTypography.headlineLg,
                color = AppColors.onPrimary,
                modifier = Modifier.padding(bottom = AppSpacing.md)
            )
            Text(
                text = "يمكنك التواصل مع المستشارين القانونيين عبر التطبيق للحصول على استشارة خاصة بحالتك الوظيفية.",
                style = AppTypography.bodyMd,
                color = AppColors.onPrimary.copy(alpha = 0.9f),
                modifier = Modifier
                    .widthIn(max = 384.dp)
                    .padding(bottom = AppSpacing.lg)
            )

            val context = LocalContext.current
            Button(
                onClick = {

                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://wa.me/201126971714?text=السلام%20عليكم،%20أرغب%20في%20الاستفسار%20عن%20خدماتكم.")
                    )

                    context.startActivity(intent)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppColors.secondary,
                    contentColor = AppColors.onSecondary
                ),
                shape = CircleShape,
                contentPadding = PaddingValues(horizontal = AppSpacing.xl, vertical = AppSpacing.md)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "طلب استشارة فورية",
                        style = AppTypography.headlineMdMobile,
                    )
                    Icon(
                        imageVector = Icons.Outlined.Chat,
                        contentDescription = "Chat",
                        modifier = Modifier.size(24.dp),
                    )
                }
            }
        }
    }
}
