/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║        AI-POWERED PERSONALIZED EDUCATION PLATFORM                   ║
 * ║        High-Fidelity Jetpack Compose Prototype                       ║
 * ║        Target: Android (Material 3, Kotlin, Compose BOM 2024.x)     ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 *
 * Paste this entire file into your project's MainActivity.kt.
 *
 * Required dependencies in build.gradle.kts (app):
 * ─────────────────────────────────────────────────
 * val composeBom = platform("androidx.compose:compose-bom:2024.06.00")
 * implementation(composeBom)
 * implementation("androidx.compose.ui:ui")
 * implementation("androidx.compose.ui:ui-tooling-preview")
 * implementation("androidx.compose.material3:material3")
 * implementation("androidx.compose.material:material-icons-extended")
 * implementation("androidx.activity:activity-compose:1.9.0")
 * implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.2")
 * implementation("androidx.navigation:navigation-compose:2.7.7")
 * debugImplementation("androidx.compose.ui:ui-tooling")
 */

package com.example.edubase

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.CalendarContract
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.automirrored.outlined.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.material3.DrawerValue
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.*
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.*
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import androidx.core.content.ContextCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.compose.ui.Modifier
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle as JTextStyle
import java.util.Locale

// ══════════════════════════════════════════════════════════════
//  ENTRY POINT
// ══════════════════════════════════════════════════════════════

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EduAIApp()
        }
    }
}

// ══════════════════════════════════════════════════════════════
//  COLOR PALETTE — Light & Dark
// ══════════════════════════════════════════════════════════════

private val EduBlue        = Color(0xFF1A73E8)
private val EduBlueDark    = Color(0xFF4A9EFF)
private val EduGreen       = Color(0xFF34A853)
private val EduGreenDark   = Color(0xFF4CAF82)
private val EduTeal        = Color(0xFF00ACC1)
private val EduAmber       = Color(0xFFFB8C00)
private val EduPurple      = Color(0xFF7C4DFF)
private val EduSurface     = Color(0xFFF8FAFF)
private val EduSurfaceDark = Color(0xFF0E1621)
private val EduCard        = Color(0xFFFFFFFF)
private val EduCardDark    = Color(0xFF1A2332)

private val LightColorScheme = lightColorScheme(
    primary          = EduBlue,
    onPrimary        = Color.White,
    primaryContainer = Color(0xFFD2E3FC),
    secondary        = EduGreen,
    onSecondary      = Color.White,
    secondaryContainer = Color(0xFFCCF0DC),
    tertiary         = EduTeal,
    background       = EduSurface,
    surface          = EduCard,
    surfaceVariant   = Color(0xFFECF1FB),
    onBackground     = Color(0xFF0D1B2A),
    onSurface        = Color(0xFF0D1B2A),
    onSurfaceVariant = Color(0xFF4A5568),
    outline          = Color(0xFFBDC7DC),
    error            = Color(0xFFE53935),
)

private val DarkColorScheme = darkColorScheme(
    primary          = EduBlueDark,
    onPrimary        = Color(0xFF001D36),
    primaryContainer = Color(0xFF004881),
    secondary        = EduGreenDark,
    onSecondary      = Color(0xFF003820),
    secondaryContainer = Color(0xFF1B5E3A),
    tertiary         = Color(0xFF4DD0E1),
    background       = EduSurfaceDark,
    surface          = EduCardDark,
    surfaceVariant   = Color(0xFF16202E),
    onBackground     = Color(0xFFE2EAF4),
    onSurface        = Color(0xFFE2EAF4),
    onSurfaceVariant = Color(0xFF94A3B8),
    outline          = Color(0xFF2D3E55),
    error            = Color(0xFFEF5350),
)

// ══════════════════════════════════════════════════════════════
//  THEME WRAPPER
// ══════════════════════════════════════════════════════════════

@Composable
fun EduAITheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = EduTypography,
        content     = content
    )
}

val EduTypography = Typography(
    displayLarge  = TextStyle(fontWeight = FontWeight.Bold,   fontSize = 32.sp, letterSpacing = (-0.5).sp),
    headlineLarge = TextStyle(fontWeight = FontWeight.Bold,   fontSize = 26.sp, letterSpacing = 0.sp),
    headlineMedium= TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 22.sp),
    titleLarge    = TextStyle(fontWeight = FontWeight.SemiBold, fontSize = 18.sp),
    titleMedium   = TextStyle(fontWeight = FontWeight.Medium, fontSize = 15.sp, letterSpacing = 0.1.sp),
    bodyLarge     = TextStyle(fontWeight = FontWeight.Normal, fontSize = 15.sp, lineHeight = 23.sp),
    bodyMedium    = TextStyle(fontWeight = FontWeight.Normal, fontSize = 13.sp, lineHeight = 20.sp),
    labelLarge    = TextStyle(fontWeight = FontWeight.Medium, fontSize = 13.sp, letterSpacing = 0.1.sp),
    labelMedium   = TextStyle(fontWeight = FontWeight.Medium, fontSize = 11.sp, letterSpacing = 0.5.sp),
)

// ══════════════════════════════════════════════════════════════
//  NAVIGATION MODEL
// ══════════════════════════════════════════════════════════════

enum class BottomNavDest(
    val label: String,
    val icon: ImageVector,
    val iconSelected: ImageVector
) {
    Home      ("Home",        Icons.Outlined.Home,           Icons.Filled.Home),
    Classroom ("Classroom",   Icons.Outlined.Tv,             Icons.Filled.Tv),
    Tutor     ("Tutor",       Icons.Outlined.Psychology,     Icons.Filled.Psychology),
    Subjects  ("Subjects",    Icons.AutoMirrored.Outlined.LibraryBooks, Icons.AutoMirrored.Filled.LibraryBooks),
    Streak    ("Streak",      Icons.Outlined.LocalFireDepartment, Icons.Filled.LocalFireDepartment),
    Labs      ("Labs",        Icons.Outlined.Science,        Icons.Filled.Science),
}

data class DrawerItem(val label: String, val icon: ImageVector, val badge: String? = null)

val drawerItems = listOf(
    DrawerItem("My Progress",    Icons.AutoMirrored.Outlined.TrendingUp, "New"),
    DrawerItem("Question Bank",  Icons.Outlined.Quiz),
    DrawerItem("Leaderboard",    Icons.Outlined.EmojiEvents),
    DrawerItem("Downloads",      Icons.Outlined.Download),
    DrawerItem("Notifications",  Icons.Outlined.Notifications, "3"),
    DrawerItem("Settings",       Icons.Outlined.Settings),
    DrawerItem("Help & Support", Icons.AutoMirrored.Outlined.HelpOutline),
)

// ══════════════════════════════════════════════════════════════
//  ROOT APP COMPOSABLE
// ══════════════════════════════════════════════════════════════

@Composable
fun EduAIApp() {
    var isDark by remember { mutableStateOf(false) }

    EduAITheme(darkTheme = isDark) {
        var currentDest by remember { mutableStateOf(BottomNavDest.Home) }
        val drawerState  = rememberDrawerState(initialValue = DrawerValue.Closed)
        val scope        = rememberCoroutineScope()

        ModalNavigationDrawer(
            drawerState   = drawerState,
            gesturesEnabled = drawerState.isOpen,
            drawerContent = {
                EduNavigationDrawer(
                    isDark   = isDark,
                    onToggleDark = { isDark = !isDark },
                    onClose  = { scope.launch { drawerState.close() } }
                )
            }
        ) {
            Scaffold(
                topBar    = {
                    EduTopAppBar(
                        onMenuClick = { scope.launch { drawerState.open() } }
                    )
                },
                bottomBar = {
                    EduBottomNavBar(
                        currentDest = currentDest,
                        onDestChange = { currentDest = it }
                    )
                },
                containerColor = MaterialTheme.colorScheme.background
            ) { padding ->
                AnimatedContent(
                    targetState   = currentDest,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(220, delayMillis = 60)) +
                                scaleIn(initialScale = 0.97f, animationSpec = tween(220, delayMillis = 60)) togetherWith
                                fadeOut(animationSpec = tween(160))
                    },
                    modifier = Modifier.padding(padding)
                ) { dest ->
                    when (dest) {
                        BottomNavDest.Home      -> DashboardScreen()
                        BottomNavDest.Classroom -> ClassroomScreen()
                        BottomNavDest.Tutor     -> DeepTutorScreen()
                        BottomNavDest.Subjects  -> SubjectsScreen()
                        BottomNavDest.Streak    -> StreakScreen()
                        BottomNavDest.Labs      -> VirtualLabsScreen()
                    }
                }
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════
//  TOP APP BAR
// ══════════════════════════════════════════════════════════════

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EduTopAppBar(onMenuClick: () -> Unit) {
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Logo mark
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(32.dp)
                        .background(
                            brush = Brush.linearGradient(listOf(EduBlue, EduTeal)),
                            shape = RoundedCornerShape(8.dp)
                        )
                ) {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                }
                Column {
                    Text(
                        text  = "EduAI",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        },
        navigationIcon = {
            IconButton(onClick = onMenuClick) {
                Icon(Icons.Default.Menu, contentDescription = "Menu", tint = MaterialTheme.colorScheme.onSurface)
            }
        },
        actions = {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Search, contentDescription = "Search", tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            IconButton(onClick = {}) {
                Box {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                brush = Brush.linearGradient(listOf(EduGreen, EduTeal)),
                                shape = CircleShape
                            )
                    ) {
                        Text("AK", style = MaterialTheme.typography.labelMedium, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                    // Online indicator
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .align(Alignment.BottomEnd)
                            .background(EduGreen, CircleShape)
                            .border(1.5.dp, MaterialTheme.colorScheme.surface, CircleShape)
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            scrolledContainerColor = MaterialTheme.colorScheme.surface,
        ),
    )
}

// ══════════════════════════════════════════════════════════════
//  BOTTOM NAVIGATION BAR
// ══════════════════════════════════════════════════════════════

@Composable
fun EduBottomNavBar(currentDest: BottomNavDest, onDestChange: (BottomNavDest) -> Unit) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation  = 4.dp
    ) {
        BottomNavDest.entries.forEach { dest ->
            val selected = currentDest == dest
            NavigationBarItem(
                selected  = selected,
                onClick   = { onDestChange(dest) },
                icon      = {
                    Icon(
                        imageVector = if (selected) dest.iconSelected else dest.icon,
                        contentDescription = dest.label,
                        modifier = Modifier.size(22.dp)
                    )
                },
                label     = {
                    Text(dest.label, style = MaterialTheme.typography.labelMedium)
                },
                colors    = NavigationBarItemDefaults.colors(
                    selectedIconColor   = MaterialTheme.colorScheme.primary,
                    selectedTextColor   = MaterialTheme.colorScheme.primary,
                    indicatorColor      = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            )
        }
    }
}

// ══════════════════════════════════════════════════════════════
//  NAVIGATION DRAWER
// ══════════════════════════════════════════════════════════════

@Composable
fun EduNavigationDrawer(isDark: Boolean, onToggleDark: () -> Unit, onClose: () -> Unit) {
    ModalDrawerSheet(
        modifier = Modifier.fillMaxWidth(0.82f),
        drawerContainerColor = MaterialTheme.colorScheme.surface,
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(
                    brush = Brush.verticalGradient(
                        listOf(EduBlue.copy(alpha = 0.9f), EduTeal.copy(alpha = 0.7f))
                    )
                )
                .padding(20.dp)
        ) {
            IconButton(onClick = onClose, modifier = Modifier.align(Alignment.TopEnd)) {
                Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.White)
            }
            Column(modifier = Modifier.align(Alignment.BottomStart), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(56.dp)
                        .background(Color.White.copy(alpha = 0.25f), CircleShape)
                ) {
                    Text("AK", style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.Bold)
                }
                Text("Arjun Kumar", style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.Bold)
                Text("Grade 11 • Science Stream", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.8f))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.LocalFireDepartment, contentDescription = null, tint = Color(0xFFFFCC02), modifier = Modifier.size(14.dp))
                    Text("14-day streak", style = MaterialTheme.typography.labelMedium, color = Color(0xFFFFCC02))
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        // Drawer items
        var selectedDrawer by remember { mutableIntStateOf(0) }
        drawerItems.forEachIndexed { idx, item ->
            NavigationDrawerItem(
                icon   = { Icon(item.icon, contentDescription = null, modifier = Modifier.size(20.dp)) },
                label  = { Text(item.label, style = MaterialTheme.typography.bodyLarge) },
                badge  = item.badge?.let { { DrawerBadge(it) } },
                selected = selectedDrawer == idx,
                onClick  = { selectedDrawer = idx },
                modifier = Modifier.padding(horizontal = 12.dp),
                colors   = NavigationDrawerItemDefaults.colors(
                    selectedContainerColor   = MaterialTheme.colorScheme.primaryContainer,
                    selectedTextColor        = MaterialTheme.colorScheme.primary,
                    selectedIconColor        = MaterialTheme.colorScheme.primary,
                    unselectedTextColor      = MaterialTheme.colorScheme.onSurface,
                    unselectedIconColor      = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            )
        }

        Spacer(Modifier.weight(1f))
        HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(Modifier.height(8.dp))

        // Dark mode toggle
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(if (isDark) Icons.Outlined.DarkMode else Icons.Outlined.LightMode,
                    contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
                Text("Dark Mode", style = MaterialTheme.typography.bodyLarge)
            }
            Switch(checked = isDark, onCheckedChange = { onToggleDark() },
                colors = SwitchDefaults.colors(checkedThumbColor = EduBlue, checkedTrackColor = EduBlue.copy(alpha = 0.3f)))
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun DrawerBadge(text: String) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .defaultMinSize(minWidth = 20.dp, minHeight = 20.dp)
            .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(10.dp))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(text, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onPrimary)
    }
}

// ══════════════════════════════════════════════════════════════
//  SKELETON LOADER UTILITY
// ══════════════════════════════════════════════════════════════

@Composable
fun SkeletonBox(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(12.dp)
) {
    val baseColor = MaterialTheme.colorScheme.surfaceVariant
    val shimmerColor = MaterialTheme.colorScheme.surface

    val transition = rememberInfiniteTransition(label = "shimmer")
    val shimmerOffset by transition.animateFloat(
        initialValue = -1f, targetValue = 2f,
        animationSpec = infiniteRepeatable(tween(1200, easing = LinearEasing)),
        label = "shimmerOffset"
    )

    Box(
        modifier = modifier
            .clip(shape)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(baseColor, shimmerColor, baseColor),
                    start  = Offset(shimmerOffset * 300f, 0f),
                    end    = Offset((shimmerOffset + 1) * 300f, 0f)
                )
            )
    )
}

// ══════════════════════════════════════════════════════════════
//  SCREEN 1 — DASHBOARD
// ══════════════════════════════════════════════════════════════

data class CourseItem(val title: String, val subject: String, val progress: Float, val color: Color, val emoji: String)
data class StatItem(val label: String, val value: String, val icon: ImageVector, val color: Color)

@Composable
fun DashboardScreen() {
    val courses = listOf(
        CourseItem("Calculus & Integrals",  "Mathematics", 0.72f, EduBlue, "∫"),
        CourseItem("Organic Chemistry",      "Chemistry",   0.45f, EduPurple, "⚗"),
        CourseItem("Quantum Mechanics",      "Physics",     0.31f, EduTeal, "⚛"),
        CourseItem("Cell Biology",           "Biology",     0.88f, EduGreen, "🔬"),
        CourseItem("English Literature",     "Language",    0.55f, EduAmber, "📖"),
    )
    val stats = listOf(
        StatItem("Study Hours", "4.2h", Icons.Filled.Schedule, EduBlue),
        StatItem("Topics Done", "12",   Icons.Filled.CheckCircle, EduGreen),
        StatItem("Accuracy",    "87%",  Icons.Filled.GpsFixed, EduAmber),
        StatItem("Rank",        "#3",   Icons.Filled.EmojiEvents, EduPurple),
    )

    LazyColumn(
        modifier            = Modifier.fillMaxSize(),
        contentPadding      = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        // Welcome header
        item {
            DashboardHeader()
        }

        // Daily streak card
        item {
            StreakCard(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))
        }

        // Quick stats grid
        item {
            Text(
                text     = "Today's Stats",
                style    = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 16.dp, top = 12.dp, bottom = 8.dp)
            )
            LazyVerticalGrid(
                columns         = GridCells.Fixed(2),
                modifier        = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement   = Arrangement.spacedBy(10.dp),
                userScrollEnabled = false
            ) {
                items(stats) { stat ->
                    StatCard(stat)
                }
            }
        }

        // AI Recommendation banner
        item {
            AiRecommendationBanner(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp))
        }

        // Continue learning carousel
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text("Continue Learning", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                TextButton(onClick = {}) { Text("See all", style = MaterialTheme.typography.labelLarge) }
            }
        }
        item {
            LazyRow(
                contentPadding      = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(courses) { course ->
                    CourseContinueCard(course)
                }
            }
        }

        // Recent activity
        item {
            Text("Recent Activity", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp))
        }
        items(3) { idx ->
            RecentActivityRow(idx, modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp))
        }
    }
}

@Composable
fun DashboardHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 24.dp)
    ) {
        Column {
            Text(
                text  = "Good Morning, Arjun! 👋",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text  = "Ready to ace today's goals? You're on track!",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(16.dp))
            // XP progress bar
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                    Text("Daily Goal", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    Text("650 / 1000 XP", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                }
                LinearProgressIndicator(
                    progress          = { 0.65f },
                    modifier          = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                    color             = MaterialTheme.colorScheme.primary,
                    trackColor        = MaterialTheme.colorScheme.surfaceVariant,
                    strokeCap         = StrokeCap.Round,
                )
            }
        }
    }
}

@Composable
fun StreakCard(modifier: Modifier = Modifier, currentStreak: Int = 14, bestStreak: Int = 21) {
    val streakColor = streakTierColor(currentStreak)
    val streakBg    = streakColor.copy(alpha = 0.10f)
    val streakLabel = when {
        currentStreak >= 10 -> "🔥 On fire! $currentStreak-day streak!"
        currentStreak >= 5  -> "⚡ $currentStreak-day streak — keep going!"
        currentStreak >  0  -> "🔥 $currentStreak-day streak — build momentum!"
        else                -> "Start your streak today!"
    }
    val subLabel = when {
        currentStreak >= 10 -> "You've hit the green zone — legendary!"
        currentStreak >= 5  -> "5 more days to reach the green zone!"
        currentStreak >  0  -> "${5 - currentStreak} more days to reach yellow!"
        else                -> "Study today and build a habit."
    }
    Card(
        modifier  = modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(containerColor = streakBg),
        elevation = CardDefaults.cardElevation(0.dp),
        border    = BorderStroke(1.dp, streakColor.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(52.dp)
                    .background(streakColor.copy(alpha = 0.18f), CircleShape)
            ) {
                Icon(Icons.Filled.LocalFireDepartment, contentDescription = null, tint = streakColor, modifier = Modifier.size(30.dp))
            }
            Column(Modifier.weight(1f)) {
                Text(streakLabel, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = streakColor)
                Text(subLabel,   style = MaterialTheme.typography.bodySmall,   color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🏆", fontSize = 22.sp)
                Text("Best: $bestStreak", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun StatCard(stat: StatItem) {
    Card(
        shape  = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(14.dp),
            verticalArrangement   = Arrangement.SpaceBetween
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(36.dp)
                    .background(stat.color.copy(alpha = 0.12f), RoundedCornerShape(10.dp))
            ) {
                Icon(stat.icon, contentDescription = null, tint = stat.color, modifier = Modifier.size(20.dp))
            }
            Column {
                Text(stat.value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, color = stat.color)
                Text(stat.label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun AiRecommendationBanner(modifier: Modifier = Modifier) {
    Card(
        modifier  = modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(
            containerColor = Color.Transparent
        ),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(listOf(EduBlue, EduPurple)),
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
                Column(Modifier.weight(1f)) {
                    Text("AI Recommends", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.8f))
                    Text("Review Integration Techniques before tomorrow's test", style = MaterialTheme.typography.bodyMedium,
                        color = Color.White, fontWeight = FontWeight.SemiBold)
                }
                Button(
                    onClick = {},
                    colors  = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.2f), contentColor = Color.White),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) { Text("Go", style = MaterialTheme.typography.labelLarge) }
            }
        }
    }
}

@Composable
fun CourseContinueCard(course: CourseItem) {
    Card(
        modifier  = Modifier.width(200.dp),
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .background(course.color.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
            ) {
                Text(course.emoji, fontSize = 32.sp)
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(course.subject, style = MaterialTheme.typography.labelMedium, color = course.color, fontWeight = FontWeight.SemiBold)
                Text(course.title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                    Text("Progress", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("${(course.progress * 100).toInt()}%", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = course.color)
                }
                LinearProgressIndicator(
                    progress = { course.progress },
                    modifier = Modifier.fillMaxWidth().height(5.dp).clip(RoundedCornerShape(3.dp)),
                    color    = course.color, trackColor = course.color.copy(alpha = 0.15f), strokeCap = StrokeCap.Round
                )
            }
        }
    }
}

@Composable
fun RecentActivityRow(idx: Int, modifier: Modifier = Modifier) {
    val activities = listOf(
        Triple("Completed Quiz: Thermodynamics", "2 hours ago", EduGreen),
        Triple("Watched: Organic Reactions Pt.3", "Yesterday", EduBlue),
        Triple("Asked AI Tutor: Integration by Parts", "Yesterday", EduPurple),
    )
    val (title, time, color) = activities[idx]
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(Modifier.size(8.dp).background(color, CircleShape))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            Text(time, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Icon(Icons.Outlined.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(16.dp))
    }
}

// ══════════════════════════════════════════════════════════════
//  SCREEN 2 — AI CLASSROOM (OpenMAIC)
// ══════════════════════════════════════════════════════════════

@Composable
fun ClassroomScreen() {
    var isLoading by remember { mutableStateOf(true) }
    var chatText  by remember { mutableStateOf("") }
    val chatMessages = remember { mutableStateListOf(
        "Welcome, Arjun! Today we'll cover Newton's Laws of Motion.",
        "Let's start with the First Law — the Law of Inertia. Who can explain it?",
        "Great question! Inertia is the tendency of an object to resist changes to its state of motion."
    ) }

    LaunchedEffect(Unit) {
        delay(1800)
        isLoading = false
    }

    Column(modifier = Modifier.fillMaxSize()) {

        // ── Video / Avatar area ──────────────────────────────
        if (isLoading) {
            SkeletonBox(modifier = Modifier.fillMaxWidth().height(220.dp).padding(16.dp), shape = RoundedCornerShape(20.dp))
        } else {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .background(Color(0xFF0A1628), RoundedCornerShape(20.dp))
            ) {
                // Simulated video feed grid pattern
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val step = 40f
                    for (x in 0..size.width.toInt() step step.toInt()) {
                        drawLine(Color.White.copy(alpha = 0.03f), Offset(x.toFloat(), 0f), Offset(x.toFloat(), size.height), 1f)
                    }
                    for (y in 0..size.height.toInt() step step.toInt()) {
                        drawLine(Color.White.copy(alpha = 0.03f), Offset(0f, y.toFloat()), Offset(size.width, y.toFloat()), 1f)
                    }
                }
                // AI Teacher avatar
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(72.dp)
                            .background(
                                brush = Brush.radialGradient(listOf(EduBlue.copy(0.7f), EduTeal.copy(0.4f))),
                                shape = CircleShape
                            )
                    ) {
                        Icon(Icons.Filled.SmartToy, contentDescription = null, tint = Color.White, modifier = Modifier.size(40.dp))
                    }
                    Text("Prof. ARIA — AI Instructor", style = MaterialTheme.typography.labelLarge, color = Color.White)
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(7.dp).background(EduGreen, CircleShape))
                        Text("LIVE • Physics - Newton's Laws", style = MaterialTheme.typography.labelMedium, color = Color.White.copy(0.7f))
                    }
                }
                // Student count badge
                Row(
                    modifier = Modifier.align(Alignment.TopEnd).padding(12.dp)
                        .background(Color.Black.copy(0.5f), RoundedCornerShape(20.dp)).padding(horizontal = 10.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.People, null, tint = Color.White, modifier = Modifier.size(14.dp))
                    Text("247 students", style = MaterialTheme.typography.labelSmall, color = Color.White)
                }
                // Controls overlay at bottom
                Row(
                    modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
                ) {
                    listOf(Icons.Filled.Mic, Icons.Filled.VideocamOff, Icons.Filled.PanTool, Icons.AutoMirrored.Filled.ScreenShare).forEach { icon ->
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White.copy(0.15f), CircleShape)
                        ) {
                            Icon(icon, null, tint = Color.White, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }

        // ── Whiteboard area ──────────────────────────────────
        if (isLoading) {
            SkeletonBox(modifier = Modifier.fillMaxWidth().height(160.dp).padding(horizontal = 16.dp, vertical = 4.dp), shape = RoundedCornerShape(16.dp))
        } else {
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
                shape    = RoundedCornerShape(16.dp),
                colors   = CardDefaults.cardColors(containerColor = Color(0xFFFFFDE7)),
                elevation = CardDefaults.cardElevation(0.dp),
                border   = BorderStroke(1.dp, Color(0xFFFFEE58).copy(alpha = 0.6f))
            ) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.Edit, null, tint = Color(0xFF795548), modifier = Modifier.size(16.dp))
                            Text("AI Whiteboard", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, color = Color(0xFF5D4037))
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            listOf("✏️", "⬜", "📐", "🔵").forEach { emoji ->
                                Text(emoji, fontSize = 18.sp, modifier = Modifier
                                    .background(Color.White.copy(0.7f), RoundedCornerShape(6.dp)).padding(4.dp))
                            }
                        }
                    }
                    // LaTeX-style formula rendering (placeholder)
                    Box(
                        modifier = Modifier.fillMaxWidth().height(80.dp)
                            .background(Color.White.copy(0.8f), RoundedCornerShape(10.dp)).padding(12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("F = ma", style = TextStyle(fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, fontFamily = FontFamily.Serif), color = Color(0xFF212121))
                            Text("Newton's Second Law of Motion", style = MaterialTheme.typography.labelMedium, color = Color(0xFF757575))
                        }
                    }
                }
            }
        }

        // ── Class Chat ───────────────────────────────────────
        Card(
            modifier  = Modifier.fillMaxWidth().weight(1f).padding(horizontal = 16.dp, vertical = 4.dp),
            shape     = RoundedCornerShape(16.dp),
            colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(1.dp)
        ) {
            Column(Modifier.fillMaxSize()) {
                Row(Modifier.fillMaxWidth().padding(10.dp), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                    Text("Class Chat", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("${chatMessages.size} messages", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                HorizontalDivider()
                LazyColumn(Modifier.weight(1f).padding(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    itemsIndexed(chatMessages) { idx, msg ->
                        val isAi = idx < 3
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            if (isAi) {
                                Box(Modifier.size(24.dp).background(EduBlue, CircleShape), Alignment.Center) {
                                    Icon(Icons.Filled.SmartToy, null, tint = Color.White, modifier = Modifier.size(14.dp))
                                }
                            }
                            Box(
                                modifier = Modifier
                                    .background(
                                        if (isAi) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                                        RoundedCornerShape(12.dp)
                                    ).padding(8.dp)
                            ) {
                                Text(msg, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
                // Chat input
                HorizontalDivider()
                Row(Modifier.padding(8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    TextField(
                        value = chatText, onValueChange = { chatText = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Ask the class…", style = MaterialTheme.typography.bodyMedium) },
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                            focusedContainerColor   = MaterialTheme.colorScheme.surfaceVariant,
                            unfocusedIndicatorColor = Color.Transparent,
                            focusedIndicatorColor   = Color.Transparent,
                        ),
                        shape = RoundedCornerShape(24.dp),
                        singleLine = true
                    )
                    IconButton(onClick = {
                        if (chatText.isNotBlank()) { chatMessages.add(chatText); chatText = "" }
                    }, modifier = Modifier.size(40.dp).background(MaterialTheme.colorScheme.primary, CircleShape)) {
                        Icon(Icons.AutoMirrored.Filled.Send, null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
    }
}

// ══════════════════════════════════════════════════════════════
//  SCREEN 3 — DEEP TUTOR (Personal AI Tutor)
// ══════════════════════════════════════════════════════════════

data class ChatMessage(val text: String, val isUser: Boolean, val isStreaming: Boolean = false, val latex: String? = null)

@Composable
fun DeepTutorScreen() {
    val messages = remember {
        mutableStateListOf(
            ChatMessage("Hello Arjun! I'm your personal AI tutor. What would you like to learn today? I can help with any subject, solve problems, or quiz you on any topic.", isUser = false),
            ChatMessage("Can you explain integration by parts? I keep getting confused.", isUser = true),
            ChatMessage("Absolutely! Integration by parts is based on the product rule for differentiation. The formula is:", isUser = false, latex = "∫ u dv = uv - ∫ v du"),
            ChatMessage("A great mnemonic is **LIATE** — choose *u* in this order: Logarithmic → Inverse trig → Algebraic → Trigonometric → Exponential.\n\nWant me to walk through an example?", isUser = false),
            ChatMessage("Yes please! Show me ∫ x·eˣ dx", isUser = true),
            ChatMessage("Let's solve ∫ x·eˣ dx step by step!", isUser = false, latex = "u = x  →  du = dx\ndv = eˣdx  →  v = eˣ\n∫ x·eˣ dx = x·eˣ - ∫ eˣ dx = x·eˣ - eˣ + C"),
        )
    }
    var inputText  by remember { mutableStateOf("") }
    var showTools  by remember { mutableStateOf(false) }
    var isStreaming by remember { mutableStateOf(false) }
    val listState  = rememberLazyListState()
    val scope      = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize()) {

        // Subject & session header
        Card(
            modifier  = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            shape     = RoundedCornerShape(14.dp),
            colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
            elevation = CardDefaults.cardElevation(0.dp)
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(40.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape)
                ) {
                    Icon(Icons.Filled.Psychology, null, tint = Color.White, modifier = Modifier.size(22.dp))
                }
                Column(Modifier.weight(1f)) {
                    Text("Deep Tutor • Mathematics", style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                    Text("Session: Integration Techniques", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Adaptive Mode", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    Text("★ Expert level", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        // Messages list
        LazyColumn(
            state           = listState,
            modifier        = Modifier.weight(1f).padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding  = PaddingValues(vertical = 8.dp)
        ) {
            items(messages) { msg ->
                TutorChatBubble(msg)
            }
            if (isStreaming) {
                item { StreamingIndicator() }
            }
        }

        // Tool tray (expandable)
        AnimatedVisibility(visible = showTools, enter = expandVertically() + fadeIn(), exit = shrinkVertically() + fadeOut()) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 4.dp),
                shape    = RoundedCornerShape(14.dp),
                colors   = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    TutorToolButton(Icons.Outlined.PictureAsPdf, "Upload PDF", EduBlue)
                    TutorToolButton(Icons.Outlined.Image, "Upload Image", EduGreen)
                    TutorToolButton(Icons.Outlined.Mic, "Voice Input", EduAmber)
                    TutorToolButton(Icons.Outlined.Quiz, "Generate Quiz", EduPurple)
                    TutorToolButton(Icons.Outlined.Calculate, "Formula", EduTeal)
                }
            }
        }

        // Bottom input bar
        Surface(
            shadowElevation = 4.dp,
            color = MaterialTheme.colorScheme.surface
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment     = Alignment.Bottom
            ) {
                IconButton(
                    onClick  = { showTools = !showTools },
                    modifier = Modifier.size(40.dp)
                        .background(
                            if (showTools) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                            CircleShape
                        )
                ) {
                    Icon(if (showTools) Icons.Filled.Close else Icons.Filled.Add, null,
                        tint = if (showTools) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp))
                }
                TextField(
                    value      = inputText,
                    onValueChange = { inputText = it },
                    modifier   = Modifier.weight(1f),
                    placeholder = { Text("Ask anything… (e.g., solve x² + 5x = 0)", style = MaterialTheme.typography.bodyMedium) },
                    colors     = TextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        focusedContainerColor   = MaterialTheme.colorScheme.surfaceVariant,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedIndicatorColor   = Color.Transparent,
                    ),
                    shape     = RoundedCornerShape(20.dp),
                    maxLines  = 4,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(onSend = {
                        if (inputText.isNotBlank()) {
                            messages.add(ChatMessage(inputText, isUser = true))
                            inputText = ""
                            isStreaming = true
                            scope.launch {
                                delay(1500)
                                isStreaming = false
                                messages.add(ChatMessage("Great question! Let me work through this step by step for you…", isUser = false))
                                listState.animateScrollToItem(messages.size - 1)
                            }
                        }
                    })
                )
                IconButton(
                    onClick  = {
                        if (inputText.isNotBlank()) {
                            messages.add(ChatMessage(inputText, isUser = true))
                            inputText = ""
                            isStreaming = true
                            scope.launch {
                                delay(1500); isStreaming = false
                                messages.add(ChatMessage("Let me explain that concept carefully…", isUser = false))
                                listState.animateScrollToItem(messages.size - 1)
                            }
                        }
                    },
                    modifier = Modifier.size(44.dp)
                        .background(MaterialTheme.colorScheme.primary, CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, null, tint = Color.White, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
fun TutorChatBubble(msg: ChatMessage) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (msg.isUser) Alignment.End else Alignment.Start
    ) {
        if (!msg.isUser) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(22.dp).background(EduBlue, CircleShape), Alignment.Center) {
                    Icon(Icons.Filled.Psychology, null, tint = Color.White, modifier = Modifier.size(13.dp))
                }
                Text("ARIA Tutor", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(Modifier.height(2.dp))
        }
        Box(
            modifier = Modifier
                .widthIn(max = 290.dp)
                .background(
                    color = if (msg.isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(
                        topStart = 16.dp, topEnd = 16.dp,
                        bottomStart = if (msg.isUser) 16.dp else 4.dp,
                        bottomEnd   = if (msg.isUser) 4.dp else 16.dp
                    )
                )
                .padding(12.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                if (msg.text.isNotBlank()) {
                    Text(
                        text  = msg.text,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (msg.isUser) Color.White else MaterialTheme.colorScheme.onSurface
                    )
                }
                // LaTeX / formula block
                msg.latex?.let { latex ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                if (msg.isUser) Color.White.copy(0.15f) else MaterialTheme.colorScheme.surface,
                                RoundedCornerShape(10.dp)
                            )
                            .padding(10.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            // LaTeX placeholder — integrate with KaTeX/MathJax WebView in production
                            Text("[ LaTeX Formula ]", style = MaterialTheme.typography.labelSmall,
                                color = (if (msg.isUser) Color.White else MaterialTheme.colorScheme.primary).copy(0.6f))
                            Text(latex, style = TextStyle(fontFamily = FontFamily.Monospace, fontSize = 13.sp, lineHeight = 20.sp),
                                color = if (msg.isUser) Color.White else MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StreamingIndicator() {
    val transition = rememberInfiniteTransition(label = "dots")
    val phase by transition.animateFloat(0f, 1f, infiniteRepeatable(tween(900, easing = LinearEasing)), "phase")

    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(Modifier.size(22.dp).background(EduBlue, CircleShape), Alignment.Center) {
            Icon(Icons.Filled.Psychology, null, tint = Color.White, modifier = Modifier.size(13.dp))
        }
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(16.dp))
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp), verticalAlignment = Alignment.CenterVertically) {
                repeat(3) { i ->
                    val scale by animateFloatAsState(
                        targetValue = if (((phase * 3).toInt() % 3) == i) 1.4f else 0.8f,
                        animationSpec = tween(150), label = "dot$i"
                    )
                    Box(Modifier.size(7.dp).scale(scale).background(MaterialTheme.colorScheme.primary, CircleShape))
                }
            }
        }
    }
}

@Composable
fun TutorToolButton(icon: ImageVector, label: String, color: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.clickable {}
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(44.dp)
                .background(color.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
        ) {
            Icon(icon, contentDescription = label, tint = color, modifier = Modifier.size(22.dp))
        }
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center, maxLines = 1)
    }
}

// ══════════════════════════════════════════════════════════════
//  SCREEN 4 — SUBJECTS
// ══════════════════════════════════════════════════════════════

data class Subject(val name: String, val topics: Int, val progress: Float, val icon: String, val color: Color, val nextLesson: String)

@Composable
fun SubjectsScreen() {
    val subjects = listOf(
        Subject("Mathematics",   48, 0.72f, "∑",  EduBlue,   "Integration by Parts"),
        Subject("Physics",       36, 0.45f, "⚛",  EduPurple, "Thermodynamics – Heat Engines"),
        Subject("Chemistry",     52, 0.31f, "⚗",  EduGreen,  "Organic Reactions & Mechanisms"),
        Subject("Biology",       40, 0.88f, "🔬", EduTeal,   "Cell Division & Mitosis"),
        Subject("English",       28, 0.55f, "📖", EduAmber,  "Shakespeare – Hamlet Analysis"),
        Subject("Computer Sci.", 35, 0.63f, "💻", Color(0xFF6750A4), "Data Structures: Trees"),
    )
    var searchQuery by remember { mutableStateOf("") }
    val filtered    = subjects.filter { it.name.contains(searchQuery, ignoreCase = true) }

    Column(modifier = Modifier.fillMaxSize()) {
        // Search bar
        OutlinedTextField(
            value    = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            placeholder = { Text("Search subjects…") },
            leadingIcon = { Icon(Icons.Default.Search, null) },
            trailingIcon = if (searchQuery.isNotEmpty()) { { IconButton({ searchQuery = "" }) { Icon(Icons.Default.Close, null) } } } else null,
            shape = RoundedCornerShape(14.dp),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
            )
        )

        // Filter chips
        LazyRow(contentPadding = PaddingValues(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            val filters = listOf("All", "In Progress", "Completed", "Not Started")
            var sel by mutableIntStateOf(0)
            items(filters.size) { idx ->
                FilterChip(
                    selected = sel == idx, onClick = { sel = idx },
                    label    = { Text(filters[idx], style = MaterialTheme.typography.labelMedium) },
                    leadingIcon = if (sel == idx) { { Icon(Icons.Filled.Check, null, Modifier.size(14.dp)) } } else null
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        LazyColumn(
            contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier            = Modifier.fillMaxSize()
        ) {
            items(filtered) { subject ->
                SubjectCard(subject)
            }
        }
    }
}

@Composable
fun SubjectCard(s: Subject) {
    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
            // Icon
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(56.dp)
                    .background(s.color.copy(alpha = 0.12f), RoundedCornerShape(14.dp))
            ) {
                Text(s.icon, fontSize = 26.sp)
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                    Text(s.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("${(s.progress * 100).toInt()}%", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = s.color)
                }
                LinearProgressIndicator(
                    progress = { s.progress }, modifier = Modifier.fillMaxWidth().height(5.dp).clip(RoundedCornerShape(3.dp)),
                    color = s.color, trackColor = s.color.copy(0.15f), strokeCap = StrokeCap.Round
                )
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(3.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Outlined.MenuBook, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(12.dp))
                        Text("${s.topics} topics", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(3.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.PlayCircle, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(12.dp))
                        Text("Next: ${s.nextLesson}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.widthIn(max = 180.dp))
                    }
                }
            }
            Icon(Icons.Outlined.ChevronRight, null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

// ══════════════════════════════════════════════════════════════
//  SCREEN 5 — VIRTUAL LABS
// ══════════════════════════════════════════════════════════════

@Composable
fun VirtualLabsScreen() {
    var isLoading  by remember { mutableStateOf(true) }
    var currentStep by remember { mutableIntStateOf(0) }
    var isRunning   by remember { mutableStateOf(false) }

    val steps = listOf(
        "Set up the apparatus with beaker, Bunsen burner, and thermometer.",
        "Add 200mL of distilled water into the beaker.",
        "Turn on the Bunsen burner to medium heat.",
        "Record temperature every 60 seconds in the observation table.",
        "Observe the boiling point and record the final temperature.",
        "Turn off the burner and let the apparatus cool safely."
    )

    val observations = listOf(
        Triple("0 min", "24°C", "Initial state — clear water"),
        Triple("1 min", "45°C", "Slight warming, no visible change"),
        Triple("2 min", "72°C", "Small bubbles forming at base"),
        Triple("3 min", "89°C", "Vigorous bubbling, steam rising"),
        Triple("4 min", "100°C", "Full boil — water vaporizing"),
    )

    LaunchedEffect(Unit) {
        delay(2000)
        isLoading = false
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isTablet = maxWidth > 600.dp

        if (isTablet) {
            // Tablet: side-by-side layout
            Row(Modifier.fillMaxSize()) {
                Column(Modifier.weight(1.5f).fillMaxHeight()) {
                    LabCanvas(isLoading, isRunning, onToggle = { isRunning = !isRunning }, modifier = Modifier.weight(1f))
                    ObservationTable(observations, modifier = Modifier.fillMaxWidth())
                }
                AiLabSidebar(steps, currentStep, onNext = { if (currentStep < steps.size - 1) currentStep++ },
                    modifier = Modifier.width(280.dp).fillMaxHeight())
            }
        } else {
            // Phone: stacked layout
            Column(Modifier.fillMaxSize()) {
                LabCanvas(isLoading, isRunning, onToggle = { isRunning = !isRunning },
                    modifier = Modifier.fillMaxWidth().height(240.dp))
                // Tabs for observation/guidance
                var selectedTab by remember { mutableIntStateOf(0) }
                TabRow(selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor   = MaterialTheme.colorScheme.primary) {
                    listOf("Observations", "AI Guide").forEachIndexed { idx, title ->
                        Tab(selected = selectedTab == idx, onClick = { selectedTab = idx },
                            text = { Text(title, style = MaterialTheme.typography.labelLarge) })
                    }
                }
                when (selectedTab) {
                    0 -> ObservationTable(observations, modifier = Modifier.fillMaxWidth().weight(1f))
                    1 -> AiLabSidebar(steps, currentStep, onNext = { if (currentStep < steps.size - 1) currentStep++ },
                        modifier = Modifier.fillMaxWidth().weight(1f))
                }
            }
        }
    }
}

@Composable
fun LabCanvas(isLoading: Boolean, isRunning: Boolean, onToggle: () -> Unit, modifier: Modifier = Modifier) {
    if (isLoading) {
        SkeletonBox(modifier = modifier.padding(16.dp), shape = RoundedCornerShape(16.dp))
    } else {
        Box(
            modifier = modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .background(Color(0xFF101C2C), RoundedCornerShape(16.dp))
                .border(1.dp, EduBlue.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
        ) {
            // Simulation canvas with animated elements
            Canvas(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                val w = size.width; val h = size.height

                // Beaker outline
                val beakerLeft  = w * 0.3f; val beakerRight = w * 0.7f
                val beakerTop   = h * 0.25f; val beakerBot   = h * 0.85f
                drawLine(Color.Cyan.copy(0.6f), Offset(beakerLeft, beakerTop), Offset(beakerLeft, beakerBot), 3f)
                drawLine(Color.Cyan.copy(0.6f), Offset(beakerRight, beakerTop), Offset(beakerRight, beakerBot), 3f)
                drawLine(Color.Cyan.copy(0.6f), Offset(beakerLeft, beakerBot), Offset(beakerRight, beakerBot), 3f)
                // Water fill
                drawRect(Color(0xFF0288D1).copy(0.3f), topLeft = Offset(beakerLeft + 2f, h * 0.5f), size = androidx.compose.ui.geometry.Size(beakerRight - beakerLeft - 4f, beakerBot - h * 0.5f - 2f))
                // Thermometer
                drawLine(Color.Red.copy(0.8f), Offset(w * 0.72f, h * 0.2f), Offset(w * 0.72f, h * 0.8f), 4f)
                drawCircle(Color.Red, 8f, Offset(w * 0.72f, h * 0.8f))
                // Bunsen burner base
                drawRect(Color.Gray.copy(0.6f), topLeft = Offset(w * 0.4f, h * 0.87f), size = androidx.compose.ui.geometry.Size(w * 0.2f, h * 0.1f))
                // Flame
                if (isRunning) {
                    drawOval(Color(0xFFFF6F00).copy(0.8f), topLeft = Offset(w * 0.43f, h * 0.78f), size = androidx.compose.ui.geometry.Size(w * 0.14f, h * 0.12f))
                    drawOval(Color(0xFFFFEB3B).copy(0.6f), topLeft = Offset(w * 0.45f, h * 0.80f), size = androidx.compose.ui.geometry.Size(w * 0.10f, h * 0.08f))
                }
                // Labels
                drawContext.canvas.nativeCanvas.drawText("H₂O", (w * 0.5f - 20f), h * 0.7f, android.graphics.Paint().apply {
                    color = android.graphics.Color.argb(180, 100, 180, 255)
                    textSize = 32f
                })
            }

            // Lab header
            Row(
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("🧪 Water Boiling Experiment", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Physics – Thermodynamics", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(0.6f))
                }
                ElevatedButton(
                    onClick = onToggle,
                    colors  = ButtonDefaults.elevatedButtonColors(
                        containerColor = if (isRunning) Color(0xFFE53935) else EduGreen,
                        contentColor   = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Icon(if (isRunning) Icons.Filled.Stop else Icons.Filled.PlayArrow, null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isRunning) "Stop" else "Run Sim", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

@Composable
fun ObservationTable(data: List<Triple<String, String, String>>, modifier: Modifier = Modifier) {
    Card(
        modifier  = modifier.padding(horizontal = 16.dp, vertical = 4.dp),
        shape     = RoundedCornerShape(14.dp),
        colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                Text("Observation Table", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Icon(Icons.Outlined.TableChart, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
            }
            Spacer(Modifier.height(8.dp))
            // Header row
            Row(
                modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(8.dp)).padding(vertical = 6.dp, horizontal = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Time",        style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, modifier = Modifier.width(48.dp))
                Text("Temp",        style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, modifier = Modifier.width(48.dp))
                Text("Observation", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            }
            Spacer(Modifier.height(4.dp))
            data.forEachIndexed { idx, (time, temp, obs) ->
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .background(if (idx % 2 == 0) MaterialTheme.colorScheme.surfaceVariant.copy(0.4f) else Color.Transparent, RoundedCornerShape(6.dp))
                        .padding(vertical = 6.dp, horizontal = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(time, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium, modifier = Modifier.width(48.dp))
                    Text(temp, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.width(48.dp))
                    Text(obs,  style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun AiLabSidebar(steps: List<String>, currentStep: Int, onNext: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier  = modifier.padding(start = 4.dp, end = 16.dp, top = 4.dp, bottom = 8.dp),
        shape     = RoundedCornerShape(14.dp),
        colors    = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(1.dp)
    ) {
        Column(modifier = Modifier.fillMaxHeight().padding(12.dp)) {
            // AI Header
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(28.dp).background(EduBlue, CircleShape), Alignment.Center) {
                    Icon(Icons.Filled.AutoAwesome, null, tint = Color.White, modifier = Modifier.size(15.dp))
                }
                Text("AI Lab Guide", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(4.dp))
            Text("Step ${currentStep + 1} of ${steps.size}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Steps list
            LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                itemsIndexed(steps) { idx, step ->
                    val isDone    = idx < currentStep
                    val isCurrent = idx == currentStep
                    Row(
                        modifier = Modifier.fillMaxWidth()
                            .background(
                                when { isCurrent -> MaterialTheme.colorScheme.primaryContainer; isDone -> MaterialTheme.colorScheme.secondaryContainer; else -> Color.Transparent },
                                RoundedCornerShape(10.dp)
                            )
                            .border(
                                width = if (isCurrent) 1.5.dp else 0.dp,
                                color = if (isCurrent) MaterialTheme.colorScheme.primary else Color.Transparent,
                                shape = RoundedCornerShape(10.dp)
                            )
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.size(22.dp)
                                .background(
                                    when { isCurrent -> MaterialTheme.colorScheme.primary; isDone -> MaterialTheme.colorScheme.secondary; else -> MaterialTheme.colorScheme.surfaceVariant },
                                    CircleShape
                                )
                        ) {
                            if (isDone) {
                                Icon(Icons.Filled.Check, null, tint = Color.White, modifier = Modifier.size(13.dp))
                            } else {
                                Text("${idx + 1}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold,
                                    color = if (isCurrent) Color.White else MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Text(
                            step,
                            style = MaterialTheme.typography.bodySmall,
                            color = when { isCurrent -> MaterialTheme.colorScheme.onSurface; isDone -> MaterialTheme.colorScheme.onSurfaceVariant; else -> MaterialTheme.colorScheme.onSurfaceVariant },
                            fontWeight = if (isCurrent) FontWeight.SemiBold else FontWeight.Normal,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Button(
                onClick  = onNext,
                enabled  = currentStep < steps.size - 1,
                modifier = Modifier.fillMaxWidth(),
                colors   = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text(if (currentStep < steps.size - 1) "Next Step →" else "✓ Complete!", style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

// ══════════════════════════════════════════════════════════════
//  STREAK SYSTEM — DUOLINGO-STYLE HEATMAP WITH GOOGLE CALENDAR SYNC
// ══════════════════════════════════════════════════════════════

data class StreakDay(val date: LocalDate, val isActive: Boolean)

/**
 * Determine streak color based on current consecutive days:
 * - Red: 0-4 days (motivation needed)
 * - Yellow: 5-9 days (good momentum)
 * - Green: 10+ days (legendary!)
 */
fun streakTierColor(consecutiveDays: Int): Color = when {
    consecutiveDays >= 10 -> Color(0xFF34A853) // EduGreen
    consecutiveDays >= 5  -> Color(0xFFFB8C00) // EduAmber
    else                   -> Color(0xFFE53935) // Red
}

@Composable
fun StreakScreen() {
    val context = LocalContext.current
    var currentStreak by remember { mutableIntStateOf(14) }
    var bestStreak by remember { mutableIntStateOf(21) }
    var streakDays by remember { mutableStateOf(generateMockStreakData()) }
    var lastSyncTime by remember { mutableStateOf("Never synced") }
    var hasCalendarPermission by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val calendarPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasCalendarPermission = isGranted
        if (isGranted) {
            scope.launch {
                val newDays = readCalendarEvents(context)
                streakDays = newDays
                lastSyncTime = "Just now"
                currentStreak = calculateConsecutiveStreak(newDays)
                bestStreak = calculateBestStreak(newDays)
            }
        }
    }

    LaunchedEffect(Unit) {
        hasCalendarPermission = ContextCompat.checkSelfPermission(
            context, Manifest.permission.READ_CALENDAR
        ) == PackageManager.PERMISSION_GRANTED
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        // Header with stats
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.primaryContainer,
                            MaterialTheme.colorScheme.background
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                // Title & fire icon
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Filled.LocalFireDepartment, contentDescription = null,
                        tint = streakTierColor(currentStreak), modifier = Modifier.size(32.dp))
                    Column {
                        Text("Your Learning Streak", style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)
                        Text("Stay consistent, build habits!", style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }

                // Streak stats
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Current streak
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("$currentStreak", style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.ExtraBold, color = streakTierColor(currentStreak))
                            Text("Current", style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    // Best streak
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("🏆", fontSize = 24.sp)
                            Text("$bestStreak", style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.ExtraBold, color = EduBlue)
                            Text("Best", style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    // Streak tier
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = streakTierColor(currentStreak).copy(alpha = 0.12f)
                        ),
                        elevation = CardDefaults.cardElevation(0.dp),
                        border = BorderStroke(1.dp, streakTierColor(currentStreak).copy(alpha = 0.5f))
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                when {
                                    currentStreak >= 10 -> "🟢"
                                    currentStreak >= 5  -> "🟡"
                                    else                -> "🔴"
                                },
                                fontSize = 24.sp
                            )
                            Text(
                                when {
                                    currentStreak >= 10 -> "Legend"
                                    currentStreak >= 5  -> "Rising"
                                    else                -> "Starter"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Calendar sync section
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(1.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Google Calendar Sync", style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
                                Text(lastSyncTime, style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Button(
                                onClick = {
                                    if (hasCalendarPermission) {
                                        scope.launch {
                                            val newDays = readCalendarEvents(context)
                                            streakDays = newDays
                                            lastSyncTime = "Just now"
                                            currentStreak = calculateConsecutiveStreak(newDays)
                                            bestStreak = calculateBestStreak(newDays)
                                        }
                                    } else {
                                        calendarPermissionLauncher.launch(Manifest.permission.READ_CALENDAR)
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Icon(Icons.Filled.Sync, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Sync", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            }

            // Heatmap section
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Activity Heatmap", style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    StreakHeatmap(streakDays)
                }
            }

            // Streak breakdown
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Recent Days", style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(4),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth().height(280.dp),
                        userScrollEnabled = false
                    ) {
                        val recentDays = streakDays.takeLast(16)
                        items(recentDays) { day ->
                            StreakDayCell(day)
                        }
                    }
                }
            }

            // Milestone section
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = EduPurple.copy(alpha = 0.1f)
                    ),
                    border = BorderStroke(1.dp, EduPurple.copy(alpha = 0.5f)),
                    elevation = CardDefaults.cardElevation(0.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Filled.EmojiEvents, contentDescription = null,
                                tint = EduPurple, modifier = Modifier.size(20.dp))
                            Text("Next Milestone", style = MaterialTheme.typography.labelLarge,
                                color = EduPurple, fontWeight = FontWeight.SemiBold)
                        }
                        if (currentStreak < 10) {
                            Text(
                                "${10 - currentStreak} more days to reach Green tier (10-day streak)!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        } else {
                            Text(
                                "🎉 You're in Green tier! Keep the momentum going to reach 30 days!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StreakHeatmap(streakDays: List<StreakDay>) {
    val weeks = streakDays.chunked(7)
    val dayLabels = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")

    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        // Day labels
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            dayLabels.forEach { day ->
                Text(
                    day,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
            }
        }

        // Heatmap rows
        weeks.forEach { week ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                week.forEach { day ->
                    StreakDayCell(day, size = 44.dp)
                }
                // Padding for incomplete weeks
                repeat(7 - week.size) {
                    Box(modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f))
                }
            }
        }
    }
}

@Composable
fun StreakDayCell(day: StreakDay, size: Dp = 36.dp) {
    val backgroundColor = if (day.isActive) {
        when {
            daysSinceDate(day.date) == 0L -> streakTierColor(14) // Today's green/yellow/red
            else -> streakTierColor(14).copy(alpha = 0.6f)
        }
    } else {
        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
    }

    Box(
        modifier = Modifier
            .size(size)
            .background(backgroundColor, RoundedCornerShape(6.dp))
            .border(
                width = 1.dp,
                color = if (day.isActive) backgroundColor else Color.Transparent,
                shape = RoundedCornerShape(6.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            day.date.dayOfMonth.toString(),
            style = MaterialTheme.typography.labelSmall,
            color = if (day.isActive) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = if (day.isActive) FontWeight.Bold else FontWeight.Normal
        )
    }
}

// ════ Helper Functions ════

fun daysSinceDate(date: LocalDate): Long {
    return java.time.temporal.ChronoUnit.DAYS.between(date, LocalDate.now())
}

fun calculateConsecutiveStreak(streakDays: List<StreakDay>): Int {
    var streak = 0
    for (i in streakDays.size - 1 downTo 0) {
        if (streakDays[i].isActive) {
            streak++
        } else if (streak > 0) {
            break
        }
    }
    return streak
}

fun calculateBestStreak(streakDays: List<StreakDay>): Int {
    var currentStreak = 0
    var bestStreak = 0
    for (day in streakDays) {
        if (day.isActive) {
            currentStreak++
            bestStreak = maxOf(bestStreak, currentStreak)
        } else {
            currentStreak = 0
        }
    }
    return bestStreak
}

suspend fun readCalendarEvents(context: Context): List<StreakDay> = withContext(Dispatchers.IO) {
    val streakDays = mutableListOf<StreakDay>()
    val resolver = context.contentResolver

    try {
        // Query calendar for study events in the past 90 days
        val startDate = LocalDate.now().minusDays(90)
        val endDate = LocalDate.now()
        val startMillis = startDate.atStartOfDay().atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli()
        val endMillis = endDate.atStartOfDay().atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli() + 86400000L

        val projection = arrayOf(CalendarContract.Events.DTSTART)
        val selection = "(${CalendarContract.Events.DTSTART} >= ? AND ${CalendarContract.Events.DTSTART} < ?) AND (${CalendarContract.Events.TITLE} LIKE ?)"
        val selectionArgs = arrayOf(startMillis.toString(), endMillis.toString(), "%study%")

        val cursor = resolver.query(
            CalendarContract.Events.CONTENT_URI,
            projection,
            selection,
            selectionArgs,
            null
        )

        val studyDates = mutableSetOf<LocalDate>()
        cursor?.use {
            val dtStartIndex = it.getColumnIndex(CalendarContract.Events.DTSTART)
            while (it.moveToNext()) {
                val dtStart = it.getLong(dtStartIndex)
                val eventDate = java.time.Instant.ofEpochMilli(dtStart)
                    .atZone(java.time.ZoneId.systemDefault()).toLocalDate()
                studyDates.add(eventDate)
            }
        }

        // Generate daily streak data
        var currentDate = startDate
        while (currentDate <= endDate) {
            streakDays.add(StreakDay(currentDate, studyDates.contains(currentDate)))
            currentDate = currentDate.plusDays(1)
        }
    } catch (_: Exception) {
        // Fallback to mock data if permission or query fails
        return@withContext generateMockStreakData()
    }

    return@withContext streakDays
}

fun generateMockStreakData(): List<StreakDay> {
    val data = mutableListOf<StreakDay>()
    val today = LocalDate.now()
    for (i in 89 downTo 0) {
        val date = today.minusDays(i.toLong())
        // Mock: active on days when dayOfMonth % 2 == 0, plus recent days
        val isActive = date.dayOfMonth % 2 == 0 || i < 14
        data.add(StreakDay(date, isActive))
    }
    return data
}

// ══════════════════════════════════════════════════════════════
//  PREVIEW
// ══════════════════════════════════════════════════════════════

@Preview(showBackground = true, name = "EduAI Light")
@Composable
fun PreviewLight() = EduAITheme(darkTheme = false) { EduAIApp() }

@Preview(showBackground = true, name = "EduAI Dark")
@Composable
fun PreviewDark() = EduAITheme(darkTheme = true) { EduAIApp() }