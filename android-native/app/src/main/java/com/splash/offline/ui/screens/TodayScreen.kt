package com.splash.offline.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.RotateRight
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Terrain
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import com.splash.offline.R
import com.splash.offline.data.AppLanguage
import com.splash.offline.data.BiomeCelebrationEvent
import com.splash.offline.data.DailyPriority
import com.splash.offline.data.GoalCategory
import com.splash.offline.ui.theme.GoalCardPalettes
import com.splash.offline.data.GoalItem
import com.splash.offline.data.SplashCatalogData
import com.splash.offline.data.SplashStrings
import com.splash.offline.data.SplashUiState
import com.splash.offline.data.TimeBucket
import com.splash.offline.ui.components.BiomeDioramaCanvas
import java.time.LocalDate
import java.time.LocalTime
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun SplashLeafMark(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(id = R.drawable.ic_splash_brand),
        contentDescription = "Splash",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(34.dp)
            .clip(RoundedCornerShape(10.dp))
    )
}

@Composable
fun TodayScreen(
    state: SplashUiState,
    onOpenSettings: () -> Unit,
    onOpen3D: () -> Unit,
    onSwitchBiome: (Int) -> Unit,
    onAddPriority: (String, Boolean, Int) -> Unit,
    onConfirmDailyGoals: (List<Triple<String, Boolean, Int>>, String) -> Unit = { _, _ -> },
    onRerollDailyDiscovery: (Int) -> Unit = {},
    onConfirmDailyDiscovery: (List<Triple<String, Boolean, Int>>, List<GoalItem>, String) -> Unit = { _, _, _ -> },
    onRemoveSavedPersonalGoal: (String) -> Unit = {},
    onTogglePriority: (Long) -> Unit,
    onDeletePriority: (Long) -> Unit,
    onStartPriorityTimer: (DailyPriority) -> Unit,
    onSelectBucket: (TimeBucket) -> Unit,
    onReroll: () -> Unit,
    onRequestExtraGoal: (TimeBucket) -> Unit,
    onDismissExtraGoal: (TimeBucket) -> Unit,
    onDismissNotifiedGoal: () -> Unit,
    onStartGoal: (GoalItem, Boolean, Boolean, Boolean) -> Unit,
    onPhotoGoal: (GoalItem, Boolean, Boolean) -> Unit = { _, _, _ -> },
    onClearCelebration: (Long) -> Unit = {},
    onOpenCatalog: () -> Unit,
    onOpenBiomes: () -> Unit
) {
    val maxBiomeIdx = if (state.betaMode) SplashCatalogData.BIOMES.lastIndex else state.unlockedBiomeCount - 1
    val canPrev = state.activeBiomeIndex > 0
    val canNext = state.activeBiomeIndex < maxBiomeIdx
    val scrollState = rememberScrollState()

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 16.dp)
            .padding(top = 8.dp, bottom = 96.dp)
    ) {
        // Minimalist M3 Expressive Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SplashLeafMark()
                Text(
                    text = "Splash",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.tertiaryContainer
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFireDepartment,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = SplashStrings.streakLabel(state.lang, state.streakDays),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.clickable { onOpenBiomes() }
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Terrain,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = "${state.unlockedBiomeCount}/10",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }

                FilledTonalIconButton(
                    onClick = onOpenSettings,
                    modifier = Modifier.size(38.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Settings,
                        contentDescription = SplashStrings.t(state.lang, "Ajustes", "Settings"),
                        modifier = Modifier.size(19.dp)
                    )
                }
            }
        }

        // Isolated 3D Biome Hero Stage Card (prevents full-screen recomposition during 120Hz animations)
        BiomeHeroStageCard(
            state = state,
            canPrev = canPrev,
            canNext = canNext,
            onOpen3D = onOpen3D,
            onSwitchBiome = onSwitchBiome,
            onRequestScrollTop = {
                if (scrollState.value > 0) {
                    scrollState.animateScrollTo(0)
                }
            },
            onClearCelebration = onClearCelebration
        )

        // Daily 06:00 AM Check-In state & Multi-Select Goals Picker
        val effectiveGoalDayIso = remember(state.todayDateIso) {
            val nowTime = LocalTime.now()
            if (nowTime.hour < 6) LocalDate.now().minusDays(1).toString()
            else LocalDate.now().toString()
        }
        val needsDailyGoalsCheckIn = state.dailyGoalsConfirmedDayIso != effectiveGoalDayIso
        var showGoalsPicker by remember { mutableStateOf(false) }

        val isDark = GoalCardPalettes.isSplashDarkTheme()
        val notifiedGoal = state.notifiedGoalId?.let { nid ->
            state.catalog.firstOrNull { it.id == nid && !it.isHidden }
        }
        AnimatedVisibility(
            visible = notifiedGoal != null,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            notifiedGoal?.let { goal ->
                NotifiedGoalCard(
                    state = state,
                    goal = goal,
                    isDark = isDark,
                    onDismiss = onDismissNotifiedGoal,
                    onComplete = { onStartGoal(goal, goal.biomeExclusive != null, false, true) }
                )
            }
        }

        // Single Colorful Material 3 Blur Button ("Descubrir tus objetivos") + Goals Menu ("Hoy · Nombre")
        DiscoverGoalsBlurButton(
            lang = state.lang,
            needsDiscovery = needsDailyGoalsCheckIn,
            rerollsLeft = state.dailyDiscoveryRerollsLeft,
            onOpenDiscovery = { showGoalsPicker = true }
        )

        DailyPrioritiesCard(
            lang = state.lang,
            userName = state.userName,
            todayIso = state.todayDateIso.ifBlank { LocalDate.now().toString() },
            priorities = state.dailyPriorities,
            onOpenAdd = { showGoalsPicker = true },
            onQuickAdd = { title, isHabit -> onAddPriority(title, isHabit, 25) },
            onToggle = onTogglePriority,
            onDelete = onDeletePriority,
            onStartTimer = onStartPriorityTimer
        )

        if (showGoalsPicker) {
            DailyDiscoveryDialog(
                state = state,
                onDismiss = { showGoalsPicker = false },
                onRerollSlot = onRerollDailyDiscovery,
                onRemoveSavedPersonalGoal = onRemoveSavedPersonalGoal,
                onConfirm = { personal, appGoals ->
                    onConfirmDailyDiscovery(personal, appGoals, effectiveGoalDayIso)
                    showGoalsPicker = false
                }
            )
        }
    }
}

@Composable
private fun TimeBucketChip(
    selected: Boolean,
    onClick: () -> Unit,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    activeContainer: Color,
    activeContent: Color,
    modifier: Modifier = Modifier
) {
    ToggleButton(
        checked = selected,
        onCheckedChange = { onClick() },
        colors = ToggleButtonDefaults.colors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            checkedContainerColor = activeContainer,
            checkedContentColor = activeContent
        ),
        contentPadding = PaddingValues(horizontal = 6.dp, vertical = 10.dp),
        modifier = modifier
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(15.dp))
        Spacer(Modifier.width(4.dp))
        Text(
            text = label,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold
        )
    }
}

@Composable
private fun TwoMissionDeckRow(
    state: SplashUiState,
    biomeGoal: GoalItem?,
    generalGoal: GoalItem?,
    onStartGoal: (GoalItem, Boolean, Boolean, Boolean) -> Unit
) {
    val isDark = GoalCardPalettes.isSplashDarkTheme()
    val biomeStyle = GoalCardPalettes.biomePostcardStyle(state.activeBiome.id, isDark)
    val isQuick = state.timeBucket == TimeBucket.QUICK_2M
    val density = LocalDensity.current.density

    var mediumGenExpanded by remember(generalGoal?.id, isQuick) { mutableStateOf(false) }

    val biomeWeight by animateFloatAsState(
        targetValue = if (!isQuick && mediumGenExpanded) 0.24f else 1f,
        animationSpec = spring(dampingRatio = 0.84f, stiffness = Spring.StiffnessMediumLow),
        label = "biomeAccordionWeight"
    )
    val generalWeight = 1f

    Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Top,
        modifier = Modifier.fillMaxWidth()
    ) {
        biomeGoal?.let { bg ->
            val shape = RoundedCornerShape(24.dp)
            var flippedQuickBiome by remember(bg.id) { mutableStateOf(false) }
            var flippedMediumBiome by remember(bg.id, isQuick) { mutableStateOf(false) }
            val flipDeg by animateFloatAsState(
                targetValue = if (isQuick && flippedQuickBiome) 180f else 0f,
                animationSpec = spring(dampingRatio = 0.78f, stiffness = Spring.StiffnessMediumLow),
                label = "quickBiomeFlip"
            )
            val flipXDeg by animateFloatAsState(
                targetValue = if (!isQuick && !mediumGenExpanded && flippedMediumBiome) 180f else 0f,
                animationSpec = spring(dampingRatio = 0.78f, stiffness = Spring.StiffnessMediumLow),
                label = "medBiomeFlipX"
            )
            val isQuickBackFace = isQuick && flipDeg > 90f
            val isMedBackFace = !isQuick && !mediumGenExpanded && flipXDeg > 90f
            val isBackFace = isQuickBackFace || isMedBackFace
            val isCompactRail = !isQuick && mediumGenExpanded

            Box(
                modifier = Modifier
                    .weight(biomeWeight)
                    .height(214.dp)
                    .graphicsLayer {
                        rotationY = flipDeg
                        rotationX = flipXDeg
                        cameraDistance = 14f * density
                    }
                    .clip(shape)
                    .background(Brush.linearGradient(listOf(biomeStyle.bg1, biomeStyle.bg2)))
                    .border(BorderStroke(1.5.dp, biomeStyle.border), shape)
                    .clickable {
                        if (isQuick) flippedQuickBiome = !flippedQuickBiome
                        else if (mediumGenExpanded) mediumGenExpanded = false
                        else flippedMediumBiome = !flippedMediumBiome
                    }
            ) {
                AnimatedContent(
                    targetState = isCompactRail,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "biomeRailMode",
                    modifier = Modifier.fillMaxSize()
                ) { compactRail ->
                    if (compactRail) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(vertical = 18.dp, horizontal = 6.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = biomeStyle.accentSoft,
                                border = BorderStroke(1.dp, biomeStyle.border),
                                modifier = Modifier.size(38.dp)
                            ) {
                                Icon(
                                    imageVector = SplashStrings.iconFor(bg.iconName),
                                    contentDescription = null,
                                    tint = biomeStyle.accent,
                                    modifier = Modifier.padding(8.dp)
                                )
                            }
                            Surface(
                                shape = CircleShape,
                                color = biomeStyle.accent.copy(alpha = 0.14f),
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ChevronRight,
                                    contentDescription = null,
                                    tint = biomeStyle.ink,
                                    modifier = Modifier.padding(6.dp)
                                )
                            }
                        }
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    if (isQuickBackFace) rotationY = 180f
                                    if (isMedBackFace) rotationX = 180f
                                }
                        ) {
                            if (!isBackFace) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .offset(x = 22.dp, y = (-22).dp)
                                        .size(74.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isDark) Color.White.copy(alpha = 0.09f)
                                            else biomeStyle.accent.copy(alpha = 0.14f)
                                        )
                                )
                                Icon(
                                    imageVector = SplashStrings.iconFor(bg.iconName),
                                    contentDescription = null,
                                    tint = if (isDark) Color.White.copy(alpha = 0.14f) else biomeStyle.accent.copy(alpha = 0.16f),
                                    modifier = Modifier
                                        .align(Alignment.BottomEnd)
                                        .padding(end = 10.dp, bottom = 46.dp)
                                        .size(56.dp)
                                )
                            }

                            Column(
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(12.dp)
                            ) {
                                if (isBackFace) {
                                    // Back Face (full readable description, scrollable without clipping/overlap)
                                    Column(
                                        verticalArrangement = Arrangement.spacedBy(6.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxWidth()
                                            .verticalScroll(rememberScrollState())
                                    ) {
                                        Row(
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Surface(
                                                shape = CircleShape,
                                                color = biomeStyle.accentSoft,
                                                border = BorderStroke(1.dp, biomeStyle.border)
                                            ) {
                                                Text(
                                                    text = state.activeBiome.shortName(state.lang),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = biomeStyle.accent,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                                )
                                            }
                                            Surface(
                                                shape = CircleShape,
                                                color = biomeStyle.accentSoft,
                                                modifier = Modifier.size(24.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Close,
                                                    contentDescription = SplashStrings.t(state.lang, "Volver", "Back"),
                                                    tint = biomeStyle.ink,
                                                    modifier = Modifier.padding(4.dp)
                                                )
                                            }
                                        }

                                        Text(
                                            text = bg.displayTitle(state.lang),
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                fontSize = 13.sp,
                                                lineHeight = 17.5.sp
                                            ),
                                            fontWeight = FontWeight.Medium,
                                            color = biomeStyle.ink.copy(alpha = 0.96f)
                                        )
                                    }
                                } else {
                                    // Front Face (Quick Biome & Medium Biome)
                                    Column(
                                        verticalArrangement = Arrangement.spacedBy(8.dp),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Row(
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Surface(
                                                shape = CircleShape,
                                                color = biomeStyle.accentSoft,
                                                border = BorderStroke(1.dp, biomeStyle.border)
                                            ) {
                                                Text(
                                                    text = state.activeBiome.shortName(state.lang),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = biomeStyle.accent,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                                )
                                            }
                                            Surface(
                                                shape = CircleShape,
                                                color = biomeStyle.accentSoft
                                            ) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                                ) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(6.dp)
                                                            .clip(CircleShape)
                                                            .background(
                                                                GoalCardPalettes.expressiveTone(
                                                                    if (isQuick) GoalCategory.RAPIDO else GoalCategory.MEDIO,
                                                                    isDark
                                                                ).accent
                                                            )
                                                    )
                                                    Text(
                                                        text = if (isQuick) {
                                                            "Flash"
                                                        } else {
                                                            SplashStrings.t(state.lang, "Medio", "Medium")
                                                        },
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = biomeStyle.ink
                                                    )
                                                }
                                            }
                                        }

                                        Row(
                                            verticalAlignment = Alignment.Top,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(
                                                text = bg.displayShort(state.lang),
                                                style = MaterialTheme.typography.titleMedium.copy(
                                                    fontSize = 17.sp,
                                                    lineHeight = 22.sp
                                                ),
                                                fontWeight = FontWeight.ExtraBold,
                                                color = biomeStyle.ink,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.weight(1f)
                                            )
                                            Icon(
                                                imageVector = Icons.Rounded.RotateRight,
                                                contentDescription = null,
                                                tint = biomeStyle.ink.copy(alpha = 0.78f),
                                                modifier = Modifier
                                                    .padding(top = 2.dp)
                                                    .size(18.dp)
                                            )
                                        }
                                    }
                                }

                                Button(
                                    onClick = { onStartGoal(bg, true, false, false) },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = biomeStyle.accent,
                                        contentColor = biomeStyle.buttonInk
                                    )
                                ) {
                                    Text(SplashStrings.t(state.lang, "Completar", "Complete"), fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }

        generalGoal?.let { gg ->
            val catStyle = GoalCardPalettes.categoryCardStyle(gg.category, isDark)
            val shape = RoundedCornerShape(24.dp)
            var curtainOpen by remember(gg.id) { mutableStateOf(false) }

            Box(
                modifier = Modifier
                    .weight(generalWeight)
                    .height(214.dp)
                    .clip(shape)
                    .background(Brush.linearGradient(listOf(catStyle.bgStart, catStyle.bgMid, catStyle.bgEnd)))
                    .border(BorderStroke(1.dp, catStyle.borderColor), shape)
                    .clickable {
                        if (isQuick) curtainOpen = !curtainOpen
                        else mediumGenExpanded = !mediumGenExpanded
                    }
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .offset(x = 22.dp, y = (-22).dp)
                        .size(74.dp)
                        .clip(CircleShape)
                        .background(
                            if (isDark) Color.White.copy(alpha = 0.09f)
                            else catStyle.buttonBg.copy(alpha = 0.15f)
                        )
                )
                Icon(
                    imageVector = SplashStrings.iconFor(gg.iconName),
                    contentDescription = null,
                    tint = if (isDark) Color.White.copy(alpha = 0.14f) else catStyle.buttonBg.copy(alpha = 0.17f),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 10.dp, bottom = 46.dp)
                        .size(56.dp)
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = catStyle.chipBg,
                                modifier = Modifier.weight(1f, fill = false)
                            ) {
                                Text(
                                    text = gg.displaySub(state.lang),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = catStyle.onCard,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            Spacer(Modifier.width(4.dp))
                            if (!isQuick && mediumGenExpanded) {
                                Surface(
                                    shape = CircleShape,
                                    color = catStyle.chipBg,
                                    modifier = Modifier.size(24.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = SplashStrings.t(state.lang, "Cerrar", "Close"),
                                        tint = catStyle.onCard,
                                        modifier = Modifier.padding(4.dp)
                                    )
                                }
                            } else {
                                Icon(
                                    imageVector = Icons.Rounded.ExpandMore,
                                    contentDescription = null,
                                    tint = catStyle.onCard.copy(alpha = 0.78f),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        Text(
                            text = gg.displayShort(state.lang),
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontSize = 17.sp,
                                lineHeight = 22.sp
                            ),
                            fontWeight = FontWeight.ExtraBold,
                            color = catStyle.onCard,
                            maxLines = if (!isQuick && mediumGenExpanded) 2 else 3,
                            overflow = TextOverflow.Ellipsis
                        )

                        // Prototype D (Medium General): Sideways accordion reveals full description without clipping
                        AnimatedVisibility(
                            visible = !isQuick && mediumGenExpanded,
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {
                            Text(
                                text = gg.displayTitle(state.lang),
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontSize = 13.sp,
                                    lineHeight = 17.5.sp
                                ),
                                fontWeight = FontWeight.Medium,
                                color = catStyle.onCard.copy(alpha = 0.96f)
                            )
                        }
                    }

                    Button(
                        onClick = { onStartGoal(gg, false, false, false) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = catStyle.buttonBg,
                            contentColor = catStyle.buttonInk
                        )
                    ) {
                        Text(SplashStrings.t(state.lang, "Completar", "Complete"), fontWeight = FontWeight.Bold)
                    }
                }

                // Prototype B (Quick General): In-Card Sliding Curtain / Peek Overlay
                if (isQuick) {
                    androidx.compose.animation.AnimatedVisibility(
                        visible = curtainOpen,
                        enter = slideInVertically(
                            spring(dampingRatio = 0.82f, stiffness = Spring.StiffnessMediumLow)
                        ) { it } + fadeIn(),
                        exit = slideOutVertically { it } + fadeOut(),
                        modifier = Modifier.matchParentSize()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            catStyle.bgEnd.copy(alpha = 0.98f),
                                            catStyle.bgStart.copy(alpha = 0.99f)
                                        )
                                    )
                                )
                                .border(BorderStroke(1.dp, catStyle.borderColor), shape)
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(12.dp)
                            ) {
                                Column(
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth()
                                        .verticalScroll(rememberScrollState())
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = catStyle.chipBg,
                                            modifier = Modifier.weight(1f, fill = false)
                                        ) {
                                            Text(
                                                text = gg.displaySub(state.lang),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = catStyle.onCard,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                        Spacer(Modifier.width(4.dp))
                                        Surface(
                                            shape = CircleShape,
                                            color = catStyle.chipBg,
                                            modifier = Modifier.size(24.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Close,
                                                contentDescription = SplashStrings.t(state.lang, "Cerrar", "Close"),
                                                tint = catStyle.onCard,
                                                modifier = Modifier.padding(4.dp)
                                            )
                                        }
                                    }

                                    Text(
                                        text = gg.displayTitle(state.lang),
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            fontSize = 13.sp,
                                            lineHeight = 17.5.sp
                                        ),
                                        fontWeight = FontWeight.SemiBold,
                                        color = catStyle.onCard.copy(alpha = 0.96f)
                                    )
                                }

                                Button(
                                    onClick = { onStartGoal(gg, false, false, false) },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = catStyle.buttonBg,
                                        contentColor = catStyle.buttonInk
                                    )
                                ) {
                                    Text(SplashStrings.t(state.lang, "Completar", "Complete"), fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExtraGoalCard(
    state: SplashUiState,
    goal: GoalItem,
    onRerollExtra: () -> Unit,
    onDismiss: () -> Unit,
    onComplete: () -> Unit
) {
    val isDark = GoalCardPalettes.isSplashDarkTheme()
    val catStyle = GoalCardPalettes.categoryCardStyle(goal.category, isDark)
    val shape = RoundedCornerShape(24.dp)
    var expanded by remember(goal.id) { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Brush.linearGradient(listOf(catStyle.bgStart, catStyle.bgMid, catStyle.bgEnd)))
            .border(BorderStroke(1.dp, catStyle.borderColor), shape)
            .animateContentSize(spring(stiffness = Spring.StiffnessMediumLow))
            .clickable { expanded = !expanded }
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 24.dp, y = (-24).dp)
                .size(84.dp)
                .clip(CircleShape)
                .background(
                    if (isDark) Color.White.copy(alpha = 0.09f)
                    else catStyle.buttonBg.copy(alpha = 0.15f)
                )
        )
        Icon(
            imageVector = SplashStrings.iconFor(goal.iconName),
            contentDescription = null,
            tint = if (isDark) Color.White.copy(alpha = 0.14f) else catStyle.buttonBg.copy(alpha = 0.17f),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 18.dp, bottom = 52.dp)
                .size(64.dp)
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = catStyle.buttonBg
                    ) {
                        Text(
                            text = SplashStrings.t(state.lang, "Extra · +0 pts bioma", "Extra · +0 biome pts"),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = catStyle.buttonInk,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = catStyle.chipBg
                    ) {
                        Text(
                            text = goal.displaySub(state.lang),
                            style = MaterialTheme.typography.labelSmall,
                            color = catStyle.onCard,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = null,
                        tint = catStyle.onCard.copy(alpha = 0.72f),
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(26.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = SplashStrings.t(state.lang, "Cerrar", "Dismiss"),
                            tint = catStyle.onCard.copy(alpha = 0.72f),
                            modifier = Modifier.size(17.dp)
                        )
                    }
                }
            }

            Text(
                text = goal.displayShort(state.lang),
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, lineHeight = 22.sp),
                fontWeight = FontWeight.ExtraBold,
                color = catStyle.onCard
            )

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Text(
                    text = goal.displayTitle(state.lang),
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.5.sp, lineHeight = 20.sp),
                    fontWeight = FontWeight.Medium,
                    color = catStyle.onCard.copy(alpha = 0.96f)
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                FilledTonalButton(
                    onClick = onRerollExtra,
                    shape = CircleShape,
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = catStyle.chipBg,
                        contentColor = catStyle.onCard
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(SplashStrings.t(state.lang, "Otro", "Another"), fontWeight = FontWeight.SemiBold)
                }
                Button(
                    onClick = onComplete,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = catStyle.buttonBg,
                        contentColor = catStyle.buttonInk
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(SplashStrings.t(state.lang, "Completar", "Complete"), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun CompletedDailyBanner(
    state: SplashUiState,
    title: String,
    subtitle: String,
    onDoExtra: () -> Unit,
    onOpenCatalog: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(26.dp),
        color = Color.Transparent,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFF3E7D28), Color(0xFF5C9E3A))
                )
            )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(20.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(34.dp)
            )
            Surface(
                shape = CircleShape,
                color = Color.White.copy(alpha = 0.22f)
            ) {
                Text(
                    text = SplashStrings.t(state.lang, "AVISO · LOS EXTRA NO SUMAN AL BIOMA", "NOTE · EXTRA GOALS DON'T ADD BIOME XP"),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.90f)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = onDoExtra,
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color(0xFF1F4F14)
                    )
                ) {
                    Text(SplashStrings.t(state.lang, "Hacer uno extra", "Do an extra one"))
                }
                OutlinedButton(
                    onClick = onOpenCatalog,
                    shape = CircleShape,
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Text(SplashStrings.t(state.lang, "Catálogo", "Catalog"))
                }
            }
        }
    }
}

@Composable
private fun WeeklyGoalCard(
    state: SplashUiState,
    goal: GoalItem,
    onPhoto: () -> Unit,
    onComplete: () -> Unit
) {
    val isDark = GoalCardPalettes.isSplashDarkTheme()
    val catStyle = GoalCardPalettes.categoryCardStyle(GoalCategory.LARGO, isDark)
    val shape = RoundedCornerShape(24.dp)
    var expanded by remember(goal.id) { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Brush.linearGradient(listOf(catStyle.bgStart, catStyle.bgMid, catStyle.bgEnd)))
            .border(BorderStroke(1.dp, catStyle.borderColor), shape)
            .animateContentSize(spring(stiffness = Spring.StiffnessMediumLow))
            .clickable { expanded = !expanded }
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 24.dp, y = (-24).dp)
                .size(84.dp)
                .clip(CircleShape)
                .background(
                    if (isDark) Color.White.copy(alpha = 0.09f)
                    else catStyle.buttonBg.copy(alpha = 0.15f)
                )
        )
        Icon(
            imageVector = SplashStrings.iconFor(goal.iconName),
            contentDescription = null,
            tint = if (isDark) Color.White.copy(alpha = 0.14f) else catStyle.buttonBg.copy(alpha = 0.17f),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 18.dp, bottom = 52.dp)
                .size(64.dp)
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = CircleShape,
                    color = catStyle.chipBg
                ) {
                    Text(
                        text = goal.displaySub(state.lang),
                        style = MaterialTheme.typography.labelMedium,
                        color = catStyle.onCard,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "+4 pts",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = catStyle.onCard
                    )
                    Icon(
                        imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = null,
                        tint = catStyle.onCard.copy(alpha = 0.72f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Text(
                text = goal.displayShort(state.lang),
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, lineHeight = 22.sp),
                fontWeight = FontWeight.ExtraBold,
                color = catStyle.onCard
            )

            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Text(
                    text = goal.displayTitle(state.lang),
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.5.sp, lineHeight = 20.sp),
                    fontWeight = FontWeight.Medium,
                    color = catStyle.onCard.copy(alpha = 0.96f)
                )
            }

            Button(
                onClick = onComplete,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = catStyle.buttonBg,
                    contentColor = catStyle.buttonInk
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(SplashStrings.t(state.lang, "Completar", "Complete"), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun NotifiedGoalCard(
    state: SplashUiState,
    goal: GoalItem,
    isDark: Boolean,
    onDismiss: () -> Unit,
    onComplete: () -> Unit
) {
    val catStyle = GoalCardPalettes.categoryCardStyle(goal.category, isDark)
    val shape = RoundedCornerShape(24.dp)
    val canEarnSurpriseXp = state.surpriseUsedToday < 5
    val ptsLabel = when {
        !canEarnSurpriseXp -> SplashStrings.t(state.lang, "Muro Real (+0 pts)", "Real Wall (+0 pts)")
        goal.category == GoalCategory.MEDIO -> SplashStrings.t(state.lang, "+2 pts sorpresa", "+2 surprise pts")
        else -> SplashStrings.t(state.lang, "+1 pt sorpresa", "+1 surprise pt")
    }
    val catTag = if (goal.category == GoalCategory.MEDIO) "15 min · $ptsLabel" else "Flash · $ptsLabel"

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(Brush.linearGradient(listOf(catStyle.bgStart, catStyle.bgMid, catStyle.bgEnd)))
            .border(BorderStroke(1.5.dp, catStyle.borderColor), shape)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    shape = CircleShape,
                    color = catStyle.chipBg
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.NotificationsActive,
                            contentDescription = null,
                            tint = catStyle.onCard,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = SplashStrings.t(
                                state.lang,
                                "De tu notificación · $catTag",
                                "From notification · $catTag"
                            ),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = catStyle.onCard
                        )
                    }
                }
                IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp)) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = SplashStrings.t(state.lang, "Descartar", "Dismiss"),
                        tint = catStyle.onCard,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Text(
                text = goal.displayShort(state.lang),
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 17.sp, lineHeight = 22.sp),
                fontWeight = FontWeight.ExtraBold,
                color = catStyle.onCard
            )
            Text(
                text = goal.displayTitle(state.lang),
                style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp, lineHeight = 19.sp),
                color = catStyle.onCard.copy(alpha = 0.94f)
            )
            Button(
                onClick = onComplete,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = catStyle.buttonBg,
                    contentColor = catStyle.buttonInk
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(SplashStrings.t(state.lang, "Completar objetivo", "Complete goal"), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun BiomeHeroStageCard(
    state: SplashUiState,
    canPrev: Boolean,
    canNext: Boolean,
    onOpen3D: () -> Unit,
    onSwitchBiome: (Int) -> Unit,
    onRequestScrollTop: suspend () -> Unit,
    onClearCelebration: (Long) -> Unit
) {
    val biome = state.activeBiome
    val stage = state.effectiveBiomeLevel
    val celebrationProgress = remember { Animatable(1f) }
    var activeCelebration by remember { mutableStateOf<BiomeCelebrationEvent?>(null) }

    LaunchedEffect(state.biomeCelebration?.id) {
        val ev = state.biomeCelebration ?: return@LaunchedEffect
        activeCelebration = ev
        onRequestScrollTop()
        val durationMs = when {
            ev.biomeUnlocked && ev.nextBiomeId != null -> 4600
            ev.biomeUnlocked -> 3400
            ev.category == GoalCategory.RAPIDO -> 1800
            ev.category == GoalCategory.MEDIO -> 2400
            else -> 3000
        }
        celebrationProgress.snapTo(0f)
        celebrationProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = durationMs, easing = LinearEasing)
        )
        activeCelebration = null
        onClearCelebration(ev.id)
    }

    val ev = activeCelebration
    val isSlideUnlock = ev != null && ev.biomeUnlocked && ev.nextBiomeId != null
    val p = if (ev != null) celebrationProgress.value.coerceIn(0f, 1f) else 1f
    val smooth = p * p * (3f - 2f * p)

    val slideProgress = if (isSlideUnlock && p >= 0.76f) {
        FastOutSlowInEasing.transform(((p - 0.76f) / 0.24f).coerceIn(0f, 1f))
    } else 0f

    val celebrationLocalP = if (isSlideUnlock) {
        (p / 0.60f).coerceIn(0f, 1f)
    } else {
        smooth
    }

    val xpInterpT = if (ev != null) {
        val endT = if (isSlideUnlock) 0.36f else 0.58f
        val raw = ((p - 0.08f) / endT).coerceIn(0f, 1f)
        raw * raw * (3f - 2f * raw)
    } else 1f

    val animatedXp = if (ev != null) {
        if (isSlideUnlock && slideProgress >= 0.45f) 0
        else (ev.prevXp + (ev.nextXp - ev.prevXp) * xpInterpT).roundToInt()
    } else state.activeBiomeXp

    val animatedStage = if (ev != null && isSlideUnlock && slideProgress >= 0.45f) 1
    else ((animatedXp * 7) / SplashCatalogData.MAX_BIOME_XP + 1).coerceIn(1, 8)
    val displayStage = if (state.betaStageOverride != null) stage else animatedStage
    val xpFraction = (animatedXp / 100f).coerceIn(0f, 1f)

    val sproutProgress = if (ev != null) {
        val span = if (isSlideUnlock) 0.48f else 0.72f
        ((p - 0.10f) / span).coerceIn(0f, 1f)
    } else 1f

    val displayBiomeId = ev?.completedBiomeId ?: biome.id
    val displayBiomeName = if (isSlideUnlock && slideProgress >= 0.45f) {
        ev?.nextBiomeName ?: biome.name(state.lang)
    } else {
        ev?.completedBiomeName ?: biome.name(state.lang)
    }

    val canvasPoints = when {
        state.betaStageOverride != null -> null
        ev != null -> if (p < 0.10f) ev.prevXp else ev.nextXp
        else -> state.activeBiomeXp
    }
    val canvasPrevPoints = ev?.let { if (p >= 0.10f) it.prevXp else null }

    val celebBell = sin(celebrationLocalP * PI).toFloat().coerceIn(0f, 1f)
    val holdFade = if (isSlideUnlock && p > 0.58f) (1f - ((p - 0.58f) / 0.14f)).coerceIn(0f, 1f) else celebBell
    val cameraYaw = when {
        ev == null -> 45f
        ev.biomeUnlocked -> 45f + 54f * sin(celebrationLocalP * PI).toFloat().coerceIn(0f, 1f)
        ev.category == GoalCategory.RAPIDO -> 45f + 9f * celebBell
        ev.category == GoalCategory.MEDIO -> 45f + 20f * celebBell
        else -> 45f + 36f * celebBell
    }
    val cameraZoom = when {
        ev == null -> 1.04f
        ev.biomeUnlocked -> 1.04f + 0.14f * holdFade
        ev.category == GoalCategory.RAPIDO -> 1.04f + 0.08f * celebBell
        ev.category == GoalCategory.MEDIO -> 1.04f + 0.11f * celebBell
        else -> 1.04f + 0.14f * celebBell
    }
    val celebrationAccent = when {
        ev == null -> MaterialTheme.colorScheme.primary
        ev.biomeUnlocked -> Color(0xFFF59E0B)
        ev.category == GoalCategory.RAPIDO -> Color(0xFF22C55E)
        ev.category == GoalCategory.MEDIO -> Color(0xFF14B8A6)
        else -> Color(0xFFF59E0B)
    }

    Card(
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(385.dp)
                .clickable { onOpen3D() }
        ) {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 52.dp)
                    .clipToBounds()
            ) {
                val widthPx = with(LocalDensity.current) { maxWidth.toPx() }
                BiomeDioramaCanvas(
                    biomeId = displayBiomeId,
                    stage = if (ev != null && ev.biomeUnlocked) 8 else displayStage,
                    yawDeg = cameraYaw,
                    zoom = cameraZoom,
                    points = canvasPoints,
                    prevPoints = canvasPrevPoints,
                    sproutProgress = sproutProgress,
                    sproutAccentColor = celebrationAccent,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            translationX = -widthPx * slideProgress
                        }
                )

                val nextId = ev?.nextBiomeId
                if (isSlideUnlock && slideProgress > 0f && nextId != null) {
                    BiomeDioramaCanvas(
                        biomeId = nextId,
                        stage = 1,
                        yawDeg = 45f,
                        zoom = 1.04f,
                        points = 0,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                translationX = widthPx * (1f - slideProgress)
                            }
                    )
                }
            }

            ev?.let { activeEv ->
                BiomeCelebrationOverlay(
                    event = activeEv,
                    progress = p,
                    slideProgress = slideProgress,
                    lang = state.lang,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 52.dp)
                )
            }

            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.90f),
                tonalElevation = 2.dp,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp)
                    .clickable { onOpen3D() }
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.RotateRight,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "3D",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.92f),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            IconButton(
                                onClick = { onSwitchBiome(state.activeBiomeIndex - 1) },
                                enabled = canPrev && ev == null,
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(Icons.Rounded.ChevronLeft, contentDescription = null)
                            }
                            Text(
                                text = displayBiomeName,
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false)
                            )
                            IconButton(
                                onClick = { onSwitchBiome(state.activeBiomeIndex + 1) },
                                enabled = canNext && ev == null,
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(Icons.Rounded.ChevronRight, contentDescription = null)
                            }
                        }

                        val chipScale = if (ev != null) 1f + 0.09f * holdFade else 1f
                        Surface(
                            shape = CircleShape,
                            color = if (ev != null) celebrationAccent.copy(alpha = 0.24f) else MaterialTheme.colorScheme.secondaryContainer,
                            modifier = Modifier.graphicsLayer {
                                scaleX = chipScale
                                scaleY = chipScale
                            }
                        ) {
                            val lvlPrefix = SplashStrings.t(state.lang, "Nv.", "Lvl.")
                            val mood = SplashStrings.t(state.lang, "En calma", "Serene")
                            Text(
                                text = "$lvlPrefix $displayStage · ${animatedXp}% · $mood",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (ev != null) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }

                    LinearWavyProgressIndicator(
                        progress = { xpFraction },
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceContainerHighest
                    )
                }
            }
        }
    }
}

@Composable
private fun BiomeCelebrationOverlay(
    event: BiomeCelebrationEvent,
    progress: Float,
    slideProgress: Float,
    lang: AppLanguage,
    modifier: Modifier = Modifier
) {
    val rawP = progress.coerceIn(0f, 1f)
    val isUnlock = event.biomeUnlocked
    val effectP = if (isUnlock && event.nextBiomeId != null) {
        (rawP / 0.72f).coerceIn(0f, 1f)
    } else {
        rawP
    }
    val smooth = effectP * effectP * (3f - 2f * effectP)
    val env = sin(smooth * PI).toFloat().coerceIn(0f, 1f)
    val unlockHoldAlpha = if (isUnlock) {
        when {
            rawP < 0.10f -> rawP / 0.10f
            rawP > 0.90f -> (1f - rawP) / 0.10f
            else -> 1f
        }.coerceIn(0f, 1f)
    } else {
        when {
            rawP < 0.14f -> rawP / 0.14f
            rawP > 0.78f -> (1f - rawP) / 0.22f
            else -> 1f
        }.coerceIn(0f, 1f)
    }
    val pillScale = if (rawP < 0.18f) 0.80f + 0.24f * (rawP / 0.18f) else 1f + 0.03f * env

    val primaryColor = when {
        isUnlock && slideProgress >= 0.45f -> Color(0xFF10B981)
        isUnlock -> Color(0xFFF59E0B)
        event.category == GoalCategory.RAPIDO -> Color(0xFF22C55E)
        event.category == GoalCategory.MEDIO -> Color(0xFF14B8A6)
        else -> Color(0xFFF59E0B)
    }
    val secondaryColor = when {
        isUnlock -> Color(0xFFFDE047)
        event.category == GoalCategory.RAPIDO -> Color(0xFFFACC15)
        event.category == GoalCategory.MEDIO -> Color(0xFFFB923C)
        else -> Color(0xFFFB7185)
    }
    val labelText = when {
        isUnlock && slideProgress >= 0.45f && event.nextBiomeName != null ->
            SplashStrings.t(lang, "Nuevo bioma · ${event.nextBiomeName}", "New biome · ${event.nextBiomeName}")
        isUnlock ->
            SplashStrings.t(lang, "Bioma completado · 100%", "Biome completed · 100%")
        event.category == GoalCategory.RAPIDO -> if (event.isSurprise) {
            SplashStrings.t(lang, "+${event.earnedXp}% · Sorpresa Flash", "+${event.earnedXp}% · Surprise Flash")
        } else {
            SplashStrings.t(lang, "+${event.earnedXp}% · Flash", "+${event.earnedXp}% · Flash")
        }
        event.category == GoalCategory.MEDIO ->
            SplashStrings.t(lang, "+${event.earnedXp}% · Enfoque · Tu bioma crece", "+${event.earnedXp}% · Focus · Biome growing")
        else ->
            SplashStrings.t(lang, "+${event.earnedXp}% · Gran Hito Semanal", "+${event.earnedXp}% · Weekly Milestone")
    }

    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w * 0.5f
            val cy = h * 0.50f
            val minDim = minOf(w, h)

            when {
                isUnlock -> {
                    val beamFade = if (slideProgress > 0f) (1f - slideProgress).coerceIn(0f, 1f) else env
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFFEF08A).copy(alpha = 0.48f * beamFade),
                                primaryColor.copy(alpha = 0.30f * beamFade),
                                Color(0xFF34D399).copy(alpha = 0.14f * beamFade),
                                Color.Transparent
                            ),
                            center = Offset(cx, cy),
                            radius = minDim * 0.60f
                        ),
                        radius = minDim * 0.60f,
                        center = Offset(cx, cy)
                    )
                    for (b in 0 until 14) {
                        val angle = b * (2.0 * PI / 14.0) + smooth * 1.6
                        val start = Offset(cx + (cos(angle) * minDim * 0.06f).toFloat(), cy + (sin(angle) * minDim * 0.06f).toFloat())
                        val end = Offset(cx + (cos(angle) * minDim * 0.54f).toFloat(), cy + (sin(angle) * minDim * 0.54f).toFloat())
                        drawLine(
                            color = Color(0xFFFDE047).copy(alpha = 0.30f * beamFade),
                            start = start,
                            end = end,
                            strokeWidth = 7f * beamFade + 1f,
                            cap = StrokeCap.Round
                        )
                    }
                    for (wave in 0..3) {
                        val wp = ((smooth - wave * 0.12f) / 0.64f).coerceIn(0f, 1f)
                        if (wp > 0f && wp < 1f) {
                            val wc = if (wave % 2 == 0) Color(0xFFFDE047) else Color(0xFF34D399)
                            drawCircle(
                                color = wc.copy(alpha = 0.72f * (1f - wp) * beamFade),
                                radius = minDim * (0.05f + wp * 0.56f),
                                center = Offset(cx, cy),
                                style = Stroke(width = 7f * (1f - wp * 0.4f))
                            )
                        }
                    }
                    for (i in 0 until 44) {
                        val theta = (i * (2.0 * PI / 44.0)) + smooth * 3.4
                        val radial = minDim * (0.08f + smooth * (0.38f + (i % 5) * 0.04f))
                        val px = cx + (cos(theta) * radial).toFloat()
                        val py = cy + (sin(theta) * radial * 0.56f).toFloat() - smooth * (76f + (i % 6) * 16f)
                        val c = when (i % 3) {
                            0 -> Color(0xFFFDE047)
                            1 -> Color(0xFF34D399)
                            else -> Color(0xFFFB7185)
                        }
                        drawCircle(
                            color = c.copy(alpha = 0.94f * beamFade),
                            radius = (5.5f + (i % 4) * 2f) * beamFade + 1.5f,
                            center = Offset(px, py)
                        )
                    }
                }

                event.category == GoalCategory.RAPIDO -> {
                    val r = minDim * (0.10f + smooth * 0.44f)
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                secondaryColor.copy(alpha = 0.28f * env),
                                primaryColor.copy(alpha = 0.14f * env),
                                Color.Transparent
                            ),
                            center = Offset(cx, cy),
                            radius = minDim * 0.42f
                        ),
                        radius = minDim * 0.42f,
                        center = Offset(cx, cy)
                    )
                    drawCircle(
                        color = primaryColor.copy(alpha = 0.72f * (1f - smooth)),
                        radius = r,
                        center = Offset(cx, cy),
                        style = Stroke(width = 5f * (1f - smooth * 0.5f))
                    )
                    for (i in 0 until 14) {
                        val angle = -PI / 2.0 + ((i - 6.5) * 0.24)
                        val dist = minDim * (0.08f + smooth * (0.28f + (i % 3) * 0.08f))
                        val px = cx + (cos(angle) * dist * 0.85).toFloat()
                        val py = cy + (sin(angle) * dist * 1.15).toFloat() - smooth * 26f
                        val c = if (i % 2 == 0) secondaryColor else primaryColor
                        drawCircle(
                            color = c.copy(alpha = 0.90f * env),
                            radius = (4.5f + (i % 3) * 2f) * env + 1f,
                            center = Offset(px, py)
                        )
                    }
                }

                event.category == GoalCategory.MEDIO -> {
                    for (wave in 0..1) {
                        val wp = ((smooth - wave * 0.18f) / 0.82f).coerceIn(0f, 1f)
                        if (wp > 0f && wp < 1f) {
                            drawCircle(
                                color = (if (wave == 0) primaryColor else secondaryColor).copy(alpha = 0.65f * (1f - wp)),
                                radius = minDim * (0.08f + wp * 0.48f),
                                center = Offset(cx, cy),
                                style = Stroke(width = 6f * (1f - wp * 0.5f))
                            )
                        }
                    }
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                primaryColor.copy(alpha = 0.30f * env),
                                secondaryColor.copy(alpha = 0.14f * env),
                                Color.Transparent
                            ),
                            center = Offset(cx, cy),
                            radius = minDim * 0.48f
                        ),
                        radius = minDim * 0.48f,
                        center = Offset(cx, cy)
                    )
                    for (i in 0 until 22) {
                        val theta = (i * (2.0 * PI / 22.0)) + smooth * 2.2
                        val radial = minDim * (0.12f + smooth * 0.34f + (i % 4) * 0.03f)
                        val px = cx + (cos(theta) * radial).toFloat()
                        val py = cy + (sin(theta) * radial * 0.52f).toFloat() - smooth * (55f + (i % 5) * 14f)
                        val c = if (i % 3 == 0) secondaryColor else primaryColor
                        drawCircle(
                            color = c.copy(alpha = 0.88f * env),
                            radius = (5f + (i % 3) * 2.2f) * env + 1.2f,
                            center = Offset(px, py)
                        )
                    }
                }

                else -> {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFFDE047).copy(alpha = 0.42f * env),
                                primaryColor.copy(alpha = 0.28f * env),
                                secondaryColor.copy(alpha = 0.12f * env),
                                Color.Transparent
                            ),
                            center = Offset(cx, cy),
                            radius = minDim * 0.56f
                        ),
                        radius = minDim * 0.56f,
                        center = Offset(cx, cy)
                    )
                    for (b in 0 until 10) {
                        val angle = b * (2.0 * PI / 10.0) + smooth * 1.4
                        val start = Offset(cx + (cos(angle) * minDim * 0.08f).toFloat(), cy + (sin(angle) * minDim * 0.08f).toFloat())
                        val end = Offset(cx + (cos(angle) * minDim * 0.50f).toFloat(), cy + (sin(angle) * minDim * 0.50f).toFloat())
                        drawLine(
                            color = Color(0xFFFDE047).copy(alpha = 0.28f * env),
                            start = start,
                            end = end,
                            strokeWidth = 7f * env,
                            cap = StrokeCap.Round
                        )
                    }
                    for (wave in 0..2) {
                        val wp = ((smooth - wave * 0.14f) / 0.72f).coerceIn(0f, 1f)
                        if (wp > 0f && wp < 1f) {
                            val wc = when (wave) {
                                0 -> Color(0xFFFDE047)
                                1 -> primaryColor
                                else -> secondaryColor
                            }
                            drawCircle(
                                color = wc.copy(alpha = 0.72f * (1f - wp)),
                                radius = minDim * (0.06f + wp * 0.52f),
                                center = Offset(cx, cy),
                                style = Stroke(width = 7f * (1f - wp * 0.4f))
                            )
                        }
                    }
                    for (i in 0 until 34) {
                        val theta = (i * (2.0 * PI / 34.0)) + smooth * 3.1
                        val radial = minDim * (0.08f + smooth * (0.36f + (i % 5) * 0.04f))
                        val px = cx + (cos(theta) * radial).toFloat()
                        val py = cy + (sin(theta) * radial * 0.58f).toFloat() - smooth * (72f + (i % 6) * 16f)
                        val c = when (i % 3) {
                            0 -> Color(0xFFFDE047)
                            1 -> primaryColor
                            else -> secondaryColor
                        }
                        drawCircle(
                            color = c.copy(alpha = 0.94f * env),
                            radius = (5.5f + (i % 4) * 2f) * env + 1.5f,
                            center = Offset(px, py)
                        )
                    }
                }
            }
        }

        Surface(
            shape = CircleShape,
            color = primaryColor,
            contentColor = Color.White,
            shadowElevation = 6.dp,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 14.dp)
                .graphicsLayer {
                    alpha = unlockHoldAlpha
                    scaleX = pillScale
                    scaleY = pillScale
                    translationY = if (isUnlock) 0f else -10f * smooth
                }
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = labelText,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}

@Composable
private fun DailyPrioritiesCard(
    lang: AppLanguage,
    userName: String,
    todayIso: String,
    priorities: List<DailyPriority>,
    onOpenAdd: () -> Unit,
    onQuickAdd: (String, Boolean) -> Unit,
    onToggle: (Long) -> Unit,
    onDelete: (Long) -> Unit,
    onStartTimer: (DailyPriority) -> Unit
) {
    val isDark = GoalCardPalettes.isSplashDarkTheme()
    val doneCount = priorities.count { it.isDoneOn(todayIso) }
    val targetTotal = priorities.size.coerceAtLeast(3)
    val allDone = priorities.isNotEmpty() && doneCount == priorities.size
    val cleanName = userName.trim()

    val cardBrush = if (isDark) {
        if (allDone) {
            Brush.linearGradient(listOf(Color(0xFF102A19), Color(0xFF0D2024)))
        } else {
            Brush.linearGradient(listOf(Color(0xFF13221A), Color(0xFF161D2C)))
        }
    } else {
        if (allDone) {
            Brush.linearGradient(listOf(Color(0xFFDFF4DD), Color(0xFFD8F0F2)))
        } else {
            Brush.linearGradient(listOf(Color(0xFFEAF6E3), Color(0xFFEAF0FF)))
        }
    }

    val itemPalettes = if (isDark) {
        listOf(
            Triple(Color(0xFF162D1E), Color(0xFFA7F3B5), Color(0xFF28593A)),
            Triple(Color(0xFF2F2010), Color(0xFFFFD099), Color(0xFF5A3B18)),
            Triple(Color(0xFF12253A), Color(0xFFA8D6FF), Color(0xFF1F456B)),
            Triple(Color(0xFF26183A), Color(0xFFD9C0FF), Color(0xFF472C6E))
        )
    } else {
        listOf(
            Triple(Color(0xFFD6F2D4), Color(0xFF134B22), Color(0xFF247A3C)),
            Triple(Color(0xFFFFE5C7), Color(0xFF5C2F05), Color(0xFFC86A14)),
            Triple(Color(0xFFD8EBFF), Color(0xFF0E3D6B), Color(0xFF1E6BB8)),
            Triple(Color(0xFFECE0FF), Color(0xFF3E1C72), Color(0xFF6B3CC9))
        )
    }

    Surface(
        shape = RoundedCornerShape(28.dp),
        color = Color.Transparent,
        border = BorderStroke(
            width = 1.2.dp,
            color = if (allDone) MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
            else MaterialTheme.colorScheme.primary.copy(alpha = if (isDark) 0.30f else 0.24f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(cardBrush)
            .animateContentSize()
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (cleanName.isNotEmpty()) {
                                SplashStrings.t(lang, "Hoy · $cleanName", "Today · $cleanName")
                            } else {
                                SplashStrings.t(lang, "Tus prioridades de hoy", "Your priorities today")
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            shape = CircleShape,
                            color = if (allDone) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.tertiaryContainer
                        ) {
                            Text(
                                text = "$doneCount/$targetTotal",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (allDone) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Text(
                        text = if (allDone) {
                            SplashStrings.t(lang, "Día encarrilado · tu bioma ha crecido hoy", "Day on track · your biome grew today")
                        } else {
                            SplashStrings.t(lang, "1 toque para completar (+5 pts) o activa el temporizador", "1 tap to complete (+5 pts) or start focus timer")
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (priorities.size < 8) {
                    FilledTonalIconButton(
                        onClick = onOpenAdd,
                        colors = androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier.size(38.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = SplashStrings.t(lang, "Añadir prioridad", "Add priority"),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // Official M3 Expressive Wavy Progress Bar for today's goals
            if (priorities.isNotEmpty()) {
                val goalProgress by animateFloatAsState(
                    targetValue = (doneCount.toFloat() / priorities.size.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f),
                    animationSpec = spring(dampingRatio = 0.76f, stiffness = Spring.StiffnessMediumLow),
                    label = "dailyGoalsWavyProgress"
                )
                LinearWavyProgressIndicator(
                    progress = { goalProgress },
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.65f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(9.dp)
                )
            }

            if (priorities.isEmpty()) {
                Text(
                    text = SplashStrings.t(
                        lang,
                        "¿Qué 3 cosas harán que hoy haya merecido la pena?",
                        "What 3 things will make today feel productive?"
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                val starters = if (lang == AppLanguage.EN) {
                    listOf("Work on my project" to false, "Workout 30 min" to true, "Read 15 min" to true)
                } else {
                    listOf("Avanzar mi proyecto" to false, "Entrenar 30 min" to true, "Leer 15 min" to true)
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    starters.forEach { (label, isHabit) ->
                        ToggleButton(
                            checked = false,
                            onCheckedChange = { onQuickAdd(label, isHabit) },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = null,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(label, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            } else {
                // Material 3 Expressive Segmented List with spring morphing to pill on completion
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    priorities.forEachIndexed { idx, item ->
                        val isDone = item.isDoneOn(todayIso)
                        val isFirst = idx == 0
                        val isLast = idx == priorities.lastIndex
                        val topR by animateDpAsState(
                            targetValue = when {
                                isDone -> 28.dp
                                isFirst -> 24.dp
                                else -> 7.dp
                            },
                            animationSpec = spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessMediumLow),
                            label = "prioTopR"
                        )
                        val botR by animateDpAsState(
                            targetValue = when {
                                isDone -> 28.dp
                                isLast -> 24.dp
                                else -> 7.dp
                            },
                            animationSpec = spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessMediumLow),
                            label = "prioBotR"
                        )
                        val rowShape = RoundedCornerShape(
                            topStart = topR,
                            topEnd = topR,
                            bottomStart = botR,
                            bottomEnd = botR
                        )
                        val (toneBg, toneFg, toneAccent) = itemPalettes[idx % itemPalettes.size]
                        val rowBg = if (isDone) {
                            if (isDark) Color(0xFF102A18) else Color(0xFFCFF0D4)
                        } else {
                            toneBg
                        }
                        val rowFg = if (isDone) {
                            if (isDark) Color(0xFF8BE8A2) else Color(0xFF145225)
                        } else {
                            toneFg
                        }
                        Surface(
                            shape = rowShape,
                            color = rowBg,
                            border = if (isDone) BorderStroke(1.2.dp, rowFg.copy(alpha = 0.40f)) else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(rowShape)
                                .clickable { onToggle(item.id) }
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.padding(horizontal = 13.dp, vertical = 11.dp)
                            ) {
                                Icon(
                                    imageVector = if (isDone) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                    contentDescription = null,
                                    tint = if (isDone) rowFg else toneAccent,
                                    modifier = Modifier.size(24.dp)
                                )

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = item.title,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = if (isDone) FontWeight.SemiBold else FontWeight.Bold,
                                        textDecoration = if (isDone) TextDecoration.LineThrough else TextDecoration.None,
                                        color = rowFg.copy(alpha = if (isDone) 0.78f else 1f),
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                                    ) {
                                        if (item.isAppDailyGoal) {
                                            Icon(
                                                imageVector = Icons.Rounded.AutoAwesome,
                                                contentDescription = null,
                                                tint = rowFg.copy(alpha = 0.90f),
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Text(
                                                text = SplashStrings.t(lang, "Reto Splash · ${item.focusMinutes}m · +5 pts", "Splash goal · ${item.focusMinutes}m · +5 pts"),
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = rowFg.copy(alpha = 0.85f)
                                            )
                                        } else if (item.isDailyHabit) {
                                            Icon(
                                                imageVector = Icons.Rounded.Repeat,
                                                contentDescription = null,
                                                tint = rowFg.copy(alpha = 0.85f),
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Text(
                                                text = SplashStrings.t(lang, "Hábito · ${item.focusMinutes}m · +5 pts", "Habit · ${item.focusMinutes}m · +5 pts"),
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.SemiBold,
                                                color = rowFg.copy(alpha = 0.80f)
                                            )
                                        } else {
                                            Text(
                                                text = SplashStrings.t(lang, "Hoy · ${item.focusMinutes}m · +5 pts", "Today · ${item.focusMinutes}m · +5 pts"),
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.SemiBold,
                                                color = rowFg.copy(alpha = 0.80f)
                                            )
                                        }
                                    }
                                }

                                if (!isDone) {
                                    FilledTonalIconButton(
                                        onClick = { onStartTimer(item) },
                                        colors = androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors(
                                            containerColor = toneAccent,
                                            contentColor = Color.White
                                        ),
                                        modifier = Modifier.size(34.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.PlayArrow,
                                            contentDescription = SplashStrings.t(lang, "Iniciar temporizador", "Start timer"),
                                            modifier = Modifier.size(19.dp)
                                        )
                                    }
                                }

                                if (!item.isAppDailyGoal) {
                                    IconButton(
                                        onClick = { onDelete(item.id) },
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Close,
                                            contentDescription = SplashStrings.t(lang, "Eliminar", "Delete"),
                                            tint = rowFg.copy(alpha = 0.65f),
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DiscoverGoalsBlurButton(
    lang: AppLanguage,
    needsDiscovery: Boolean,
    rerollsLeft: Int,
    onOpenDiscovery: () -> Unit
) {
    val isDark = GoalCardPalettes.isSplashDarkTheme()
    val localHaze = rememberHazeState()
    val driftTransition = rememberInfiniteTransition(label = "discoverBlur")
    val drift by driftTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(7200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "blobPhase"
    )
    val glassBase = if (isDark) Color(0xFF0E1B16) else Color(0xFFF6FFF8)
    val glassStyle = HazeStyle(
        backgroundColor = glassBase,
        tint = HazeTint(glassBase.copy(alpha = if (isDark) 0.42f else 0.44f)),
        blurRadius = 22.dp
    )
    val borderBrush = Brush.horizontalGradient(
        colors = listOf(
            Color(0xFF2BD67B).copy(alpha = if (isDark) 0.72f else 0.68f),
            Color(0xFFFFB84D).copy(alpha = if (isDark) 0.72f else 0.68f),
            Color(0xFF38BDF8).copy(alpha = if (isDark) 0.72f else 0.68f)
        )
    )
    val fgColor = if (isDark) Color(0xFFF3FFF6) else Color(0xFF0F2D19)
    val badgeBg = if (needsDiscovery) {
        MaterialTheme.colorScheme.primary
    } else {
        if (isDark) Color.White.copy(alpha = 0.16f) else Color(0xFF0F2D19).copy(alpha = 0.11f)
    }
    val badgeFg = if (needsDiscovery) MaterialTheme.colorScheme.onPrimary else fgColor

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .clip(CircleShape)
            .clickable(onClick = onOpenDiscovery)
    ) {
        // Colorful M3 Expressive glowing gradient layer blurred through Haze
        Canvas(
            modifier = Modifier
                .matchParentSize()
                .hazeSource(state = localHaze)
        ) {
            val w = size.width
            val h = size.height
            drawRect(
                brush = Brush.horizontalGradient(
                    colors = if (isDark) {
                        listOf(Color(0xFF0B3B28), Color(0xFF3B280D), Color(0xFF103152), Color(0xFF2B184B))
                    } else {
                        listOf(Color(0xFF7AEFA9), Color(0xFFFFD380), Color(0xFF83D7FF), Color(0xFFCBB2FF))
                    }
                )
            )
            val x1 = w * (0.18f + 0.08f * cos(drift))
            val x2 = w * (0.52f + 0.10f * sin(drift))
            val x3 = w * (0.84f - 0.08f * cos(drift))
            drawCircle(
                color = Color(0xFF2BD67B).copy(alpha = if (isDark) 0.85f else 0.90f),
                radius = h * 1.45f,
                center = Offset(x1, h * 0.50f)
            )
            drawCircle(
                color = Color(0xFFFFB84D).copy(alpha = if (isDark) 0.80f else 0.88f),
                radius = h * 1.35f,
                center = Offset(x2, h * (0.45f + 0.18f * sin(drift)))
            )
            drawCircle(
                color = Color(0xFF38BDF8).copy(alpha = if (isDark) 0.78f else 0.85f),
                radius = h * 1.35f,
                center = Offset(x3, h * 0.55f)
            )
        }

        // Frosted Material 3 glass surface on top
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .matchParentSize()
                .hazeEffect(state = localHaze, style = glassStyle)
                .border(width = 1.4.dp, brush = borderBrush, shape = CircleShape)
                .padding(horizontal = 18.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = fgColor,
                    modifier = Modifier.size(19.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = SplashStrings.t(lang, "Descubrir tus objetivos", "Discover your goals"),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = fgColor,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.width(8.dp))
                Surface(
                    shape = CircleShape,
                    color = badgeBg
                ) {
                    Text(
                        text = "$rerollsLeft/5",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = badgeFg,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun DailyDiscoveryDialog(
    state: SplashUiState,
    onDismiss: () -> Unit,
    onRerollSlot: (Int) -> Unit,
    onRemoveSavedPersonalGoal: (String) -> Unit,
    onConfirm: (List<Triple<String, Boolean, Int>>, List<GoalItem>) -> Unit
) {
    val lang = state.lang
    val isDark = GoalCardPalettes.isSplashDarkTheme()
    var customInput by remember { mutableStateOf("") }
    var customIsHabit by remember { mutableStateOf(false) }
    var customFocusMin by remember { mutableStateOf(25) }
    var manageSavedMode by remember { mutableStateOf(false) }

    val appCandidates = remember(state.catalog, state.dailyAppCandidateIds) {
        val picked = state.dailyAppCandidateIds.mapNotNull { id ->
            state.catalog.firstOrNull { !it.isHidden && it.id == id }
        }
        if (picked.size >= 2) picked.take(2)
        else {
            val extra = state.catalog.filter { !it.isHidden && it.id !in picked.map { p -> p.id } }
            (picked + extra).take(2)
        }
    }

    var personalItems by remember {
        mutableStateOf(
            state.dailyPriorities
                .filter { !it.isAppDailyGoal }
                .map { Triple(it.title, it.isDailyHabit, it.focusMinutes) }
        )
    }

    val pendingClean = customInput.trim()
    val hasPendingValid = pendingClean.isNotEmpty() &&
        personalItems.none { it.first.equals(pendingClean, ignoreCase = true) }
    val personalCountEffective = personalItems.size + if (hasPendingValid) 1 else 0
    val canConfirm = personalCountEffective >= 1 && appCandidates.isNotEmpty()
    val totalPicked = appCandidates.size + personalCountEffective

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        Surface(
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .imePadding()
            ) {
                // Clean Full-Screen Top Bar
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    FilledTonalIconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = SplashStrings.t(lang, "Cerrar", "Close"),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Text(
                        text = SplashStrings.t(lang, "Descubre tus objetivos", "Discover your goals"),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        shape = CircleShape,
                        color = if (state.dailyDiscoveryRerollsLeft > 0) {
                            MaterialTheme.colorScheme.tertiaryContainer
                        } else {
                            MaterialTheme.colorScheme.surfaceContainerHighest
                        }
                    ) {
                        Text(
                            text = "${state.dailyDiscoveryRerollsLeft}/5 rerolls",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (state.dailyDiscoveryRerollsLeft > 0) {
                                MaterialTheme.colorScheme.onTertiaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                        )
                    }
                }

                // Airy Scrollable Body
                Column(
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    // Section 1: 2 Mandatory Daily Splash Goals
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = SplashStrings.t(lang, "2 retos diarios de Splash", "2 daily Splash goals"),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            appCandidates.forEachIndexed { idx, goal ->
                                val topR = if (idx == 0) 24.dp else 8.dp
                                val botR = if (idx == appCandidates.lastIndex) 24.dp else 8.dp
                                val tone = GoalCardPalettes.expressiveTone(goal.category, isDark)
                                val durLabel = when (goal.category) {
                                    GoalCategory.RAPIDO -> "2-5 min"
                                    GoalCategory.MEDIO -> "15 min"
                                    GoalCategory.LARGO -> SplashStrings.t(lang, "25 min", "25 min")
                                }
                                Surface(
                                    shape = RoundedCornerShape(
                                        topStart = topR,
                                        topEnd = topR,
                                        bottomStart = botR,
                                        bottomEnd = botR
                                    ),
                                    color = tone.container,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = tone.pillBg,
                                            modifier = Modifier.size(32.dp)
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Text(
                                                    text = "${idx + 1}",
                                                    style = MaterialTheme.typography.labelLarge,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = tone.pillFg
                                                )
                                            }
                                        }
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = goal.displayShort(lang),
                                                style = MaterialTheme.typography.bodyLarge,
                                                fontWeight = FontWeight.Bold,
                                                color = tone.onContainer,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = "${goal.displaySub(lang)} · $durLabel",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = tone.onContainer.copy(alpha = 0.78f)
                                            )
                                        }
                                        FilledTonalIconButton(
                                            onClick = { onRerollSlot(idx) },
                                            enabled = state.dailyDiscoveryRerollsLeft > 0,
                                            modifier = Modifier.size(38.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Refresh,
                                                contentDescription = SplashStrings.t(lang, "Cambiar reto (reroll)", "Reroll goal"),
                                                modifier = Modifier.size(19.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Section 2: Personal Goals (min 1) + Remembered Goals
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = SplashStrings.t(lang, "Tu objetivo propio (mínimo 1)", "Your own goal (minimum 1)"),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Surface(
                                shape = CircleShape,
                                color = if (personalCountEffective >= 1) {
                                    MaterialTheme.colorScheme.primaryContainer
                                } else {
                                    MaterialTheme.colorScheme.errorContainer
                                }
                            ) {
                                Text(
                                    text = if (personalCountEffective >= 1) {
                                        SplashStrings.t(lang, "$personalCountEffective listo(s)", "$personalCountEffective ready")
                                    } else {
                                        SplashStrings.t(lang, "0/1 mín.", "0/1 min.")
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (personalCountEffective >= 1) {
                                        MaterialTheme.colorScheme.onPrimaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onErrorContainer
                                    },
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }

                        // Clean inline add card
                        Surface(
                            shape = RoundedCornerShape(24.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.padding(14.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    OutlinedTextField(
                                        value = customInput,
                                        onValueChange = { customInput = it.take(64) },
                                        singleLine = true,
                                        shape = RoundedCornerShape(18.dp),
                                        label = { Text(SplashStrings.t(lang, "Escribe un objetivo nuevo", "Write a new goal")) },
                                        placeholder = { Text(SplashStrings.t(lang, "Ej. Entrenar, estudiar, facturas...", "e.g. Workout, study, invoices...")) },
                                        modifier = Modifier.weight(1f)
                                    )
                                    FilledTonalIconButton(
                                        onClick = {
                                            val clean = customInput.trim()
                                            if (clean.isNotEmpty() && personalItems.size < 6 &&
                                                personalItems.none { it.first.equals(clean, ignoreCase = true) }
                                            ) {
                                                personalItems = personalItems + Triple(clean, customIsHabit, customFocusMin)
                                                customInput = ""
                                            }
                                        },
                                        modifier = Modifier.size(50.dp)
                                    ) {
                                        Icon(Icons.Rounded.Add, contentDescription = SplashStrings.t(lang, "Añadir", "Add"))
                                    }
                                }
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    FilterChip(
                                        selected = customIsHabit,
                                        onClick = { customIsHabit = !customIsHabit },
                                        leadingIcon = {
                                            Icon(Icons.Rounded.Repeat, contentDescription = null, modifier = Modifier.size(14.dp))
                                        },
                                        label = { Text(SplashStrings.t(lang, "Diario", "Daily"), style = MaterialTheme.typography.labelSmall) }
                                    )
                                    listOf(5, 15, 25, 45).forEach { m ->
                                        FilterChip(
                                            selected = customFocusMin == m,
                                            onClick = { customFocusMin = m },
                                            label = { Text("${m}m", style = MaterialTheme.typography.labelSmall) }
                                        )
                                    }
                                }
                            }
                        }

                        // Remembered personal goals from previous days (1-tap selection)
                        if (state.savedPersonalGoals.isNotEmpty()) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = SplashStrings.t(lang, "Tus objetivos recordados (1 toque)", "Remembered goals (1 tap)"),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = if (manageSavedMode) {
                                        SplashStrings.t(lang, "Listo", "Done")
                                    } else {
                                        SplashStrings.t(lang, "Borrar", "Manage")
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable { manageSavedMode = !manageSavedMode }
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                state.savedPersonalGoals.forEach { savedTitle ->
                                    val isSel = personalItems.any { it.first.equals(savedTitle, ignoreCase = true) }
                                    if (manageSavedMode) {
                                        FilterChip(
                                            selected = false,
                                            onClick = {
                                                personalItems = personalItems.filterNot {
                                                    it.first.equals(savedTitle, ignoreCase = true)
                                                }
                                                onRemoveSavedPersonalGoal(savedTitle)
                                            },
                                            trailingIcon = {
                                                Icon(Icons.Rounded.Close, contentDescription = null, modifier = Modifier.size(14.dp))
                                            },
                                            label = { Text(savedTitle, maxLines = 1, overflow = TextOverflow.Ellipsis) }
                                        )
                                    } else {
                                        ToggleButton(
                                            checked = isSel,
                                            onCheckedChange = { checked ->
                                                personalItems = if (!checked) {
                                                    personalItems.filterNot { it.first.equals(savedTitle, ignoreCase = true) }
                                                } else if (personalItems.size < 6) {
                                                    personalItems + Triple(savedTitle, customIsHabit, customFocusMin)
                                                } else {
                                                    personalItems
                                                }
                                            },
                                            colors = ToggleButtonDefaults.colors(
                                                containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                                contentColor = MaterialTheme.colorScheme.onSurface,
                                                checkedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                                checkedContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                            ),
                                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                                        ) {
                                            Icon(
                                                imageVector = if (isSel) Icons.Rounded.Check else Icons.Rounded.Add,
                                                contentDescription = null,
                                                modifier = Modifier.size(15.dp)
                                            )
                                            Spacer(Modifier.width(5.dp))
                                            Text(savedTitle, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        }
                                    }
                                }
                            }
                        } else {
                            val quickPersonalStarters = if (lang == AppLanguage.EN) {
                                listOf(
                                    Triple("Work on my project", false, 25),
                                    Triple("Workout 30 min", true, 30),
                                    Triple("Read 15 min", true, 15)
                                )
                            } else {
                                listOf(
                                    Triple("Avanzar mi proyecto", false, 25),
                                    Triple("Entrenar 30 min", true, 30),
                                    Triple("Leer 15 min", true, 15)
                                )
                            }
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                quickPersonalStarters.forEach { (title, isHabit, mins) ->
                                    val isSel = personalItems.any { it.first.equals(title, ignoreCase = true) }
                                    ToggleButton(
                                        checked = isSel,
                                        onCheckedChange = { checked ->
                                            personalItems = if (!checked) {
                                                personalItems.filterNot { it.first.equals(title, ignoreCase = true) }
                                            } else if (personalItems.size < 6) {
                                                personalItems + Triple(title, isHabit, mins)
                                            } else {
                                                personalItems
                                            }
                                        },
                                        colors = ToggleButtonDefaults.colors(
                                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                            contentColor = MaterialTheme.colorScheme.onSurface,
                                            checkedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                            checkedContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                        ),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (isSel) Icons.Rounded.Check else Icons.Rounded.Add,
                                            contentDescription = null,
                                            modifier = Modifier.size(15.dp)
                                        )
                                        Spacer(Modifier.width(5.dp))
                                        Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                }
                            }
                        }

                        // Show active personal selections that aren't already represented as visible toggle chips
                        val visiblePillTitles = if (state.savedPersonalGoals.isNotEmpty()) {
                            state.savedPersonalGoals
                        } else {
                            listOf("Avanzar mi proyecto", "Entrenar 30 min", "Leer 15 min", "Work on my project", "Workout 30 min", "Read 15 min")
                        }
                        val extraSelectedOnly = personalItems.filter { item ->
                            visiblePillTitles.none { it.equals(item.first, ignoreCase = true) }
                        }
                        if (extraSelectedOnly.isNotEmpty()) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                extraSelectedOnly.forEach { entry ->
                                    FilterChip(
                                        selected = true,
                                        onClick = {
                                            personalItems = personalItems.filterNot {
                                                it.first.equals(entry.first, ignoreCase = true)
                                            }
                                        },
                                        leadingIcon = {
                                            Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(15.dp))
                                        },
                                        trailingIcon = {
                                            Icon(Icons.Rounded.Close, contentDescription = null, modifier = Modifier.size(14.dp))
                                        },
                                        label = { Text(entry.first, maxLines = 1, overflow = TextOverflow.Ellipsis) }
                                    )
                                }
                            }
                        }
                    }
                }

                // Clean Sticky Bottom CTA Bar
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    tonalElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 20.dp, vertical = 12.dp)
                    ) {
                        Button(
                            onClick = {
                                val finalPersonal = if (hasPendingValid) {
                                    (personalItems + Triple(pendingClean, customIsHabit, customFocusMin)).take(6)
                                } else {
                                    personalItems
                                }
                                onConfirm(finalPersonal, appCandidates)
                            },
                            enabled = canConfirm,
                            shapes = ButtonDefaults.shapes(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                        ) {
                            Text(
                                text = if (canConfirm) {
                                    SplashStrings.t(lang, "Activar hoy ($totalPicked)", "Activate today ($totalPicked)")
                                } else {
                                    SplashStrings.t(lang, "Añade 1 objetivo tuyo", "Add 1 own goal")
                                },
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }
        }
    }
}
