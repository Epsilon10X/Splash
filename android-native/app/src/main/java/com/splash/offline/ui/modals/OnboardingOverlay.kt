package com.splash.offline.ui.modals

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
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
import androidx.compose.material.icons.rounded.MailOutline
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PhonelinkErase
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.splash.offline.R
import com.splash.offline.data.AppLanguage
import com.splash.offline.data.SplashStrings
import com.splash.offline.data.SplashUiState
import com.splash.offline.ui.theme.GoalCardPalettes

private data class FocusReasonOption(
    val id: String,
    val titleEs: String,
    val titleEn: String,
    val subEs: String,
    val subEn: String,
    val icon: ImageVector,
    val lightBg: Color,
    val lightFg: Color,
    val darkBg: Color,
    val darkFg: Color
)

@Composable
fun OnboardingOverlay(
    state: SplashUiState,
    onSkip: () -> Unit,
    onFinish: (
        userName: String,
        userGoalFocus: String,
        selectedHabits: List<String>,
        futureLetter: String,
        morningEnabled: Boolean,
        morningHour: Int,
        eveningEnabled: Boolean,
        eveningHour: Int
    ) -> Unit
) {
    val lang = state.lang
    val isDark = GoalCardPalettes.isSplashDarkTheme()
    var step by remember { mutableIntStateOf(0) }
    val totalSteps = 4

    var userName by remember { mutableStateOf(state.userName) }
    var selectedReason by remember {
        mutableStateOf(
            state.userGoalFocus.ifBlank { "productivity" }
        )
    }
    var futureLetter by remember { mutableStateOf(state.futureLetterText) }

    val focusReasons = remember {
        listOf(
            FocusReasonOption(
                id = "productivity",
                titleEs = "Ser más productivo cada día",
                titleEn = "Be more productive every day",
                subEs = "Cumplir mis 3 metas reales sin dispersarme",
                subEn = "Hit my 3 real goals without drifting",
                icon = Icons.Rounded.RocketLaunch,
                lightBg = Color(0xFFDCEFD8),
                lightFg = Color(0xFF144820),
                darkBg = Color(0xFF152E1B),
                darkFg = Color(0xFFA7F3B5)
            ),
            FocusReasonOption(
                id = "less_scroll",
                titleEs = "Dejar de perder tiempo en el móvil",
                titleEn = "Stop wasting time scrolling",
                subEs = "Cambiar horas de scroll por retos y tiempo real",
                subEn = "Swap mindless scrolling for real-world actions",
                icon = Icons.Rounded.PhonelinkErase,
                lightBg = Color(0xFFFFE5CC),
                lightFg = Color(0xFF5D2D04),
                darkBg = Color(0xFF33200D),
                darkFg = Color(0xFFFFCFA0)
            ),
            FocusReasonOption(
                id = "habits",
                titleEs = "Crear hábitos constantes",
                titleEn = "Build consistent daily habits",
                subEs = "Entrenar, leer o avanzar proyectos cada día",
                subEn = "Work out, read, or move projects forward daily",
                icon = Icons.Rounded.Bolt,
                lightBg = Color(0xFFD9EBFF),
                lightFg = Color(0xFF0E3B66),
                darkBg = Color(0xFF10253A),
                darkFg = Color(0xFFA9D6FF)
            ),
            FocusReasonOption(
                id = "calm_order",
                titleEs = "Organizar mi día sin agobios",
                titleEn = "Organize my day without stress",
                subEs = "Pocas metas claras, cero ruido y 100 % privado",
                subEn = "A few clear goals, zero noise, 100% private",
                icon = Icons.Rounded.Spa,
                lightBg = Color(0xFFEDE2FF),
                lightFg = Color(0xFF3C1C6E),
                darkBg = Color(0xFF24173A),
                darkFg = Color(0xFFD8BFFF)
            )
        )
    }

    val defaultSuggestions = remember(lang) {
        if (lang == AppLanguage.EN) {
            listOf(
                "Work on my main project",
                "Workout 30 min",
                "Read 15 min",
                "Study 1 focused block",
                "Walk without phone",
                "Tidy my workspace"
            )
        } else {
            listOf(
                "Avanzar mi proyecto",
                "Entrenar 30 min",
                "Leer 15 min",
                "Estudiar 1 bloque",
                "Caminar sin móvil",
                "Ordenar mi espacio"
            )
        }
    }

    var selectedHabits by remember {
        mutableStateOf(
            if (state.dailyPriorities.isNotEmpty()) state.dailyPriorities.map { it.title }
            else defaultSuggestions.take(3)
        )
    }
    var customInput by remember { mutableStateOf("") }
    var morningEnabled by remember { mutableStateOf(state.morningRitualEnabled) }
    var morningHour by remember { mutableIntStateOf(state.morningRitualHour) }
    var eveningEnabled by remember { mutableStateOf(state.eveningCheckEnabled) }
    var eveningHour by remember { mutableIntStateOf(state.eveningCheckHour) }

    val progressAnim by animateFloatAsState(
        targetValue = (step + 1).toFloat() / totalSteps.toFloat(),
        animationSpec = spring(dampingRatio = 0.76f, stiffness = Spring.StiffnessMediumLow),
        label = "onboardingWavyProgress"
    )

    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            // Top bar: brand + step pill + skip
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_splash_brand),
                        contentDescription = "Splash",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(12.dp))
                    )
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = "${step + 1} / $totalSteps",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                }

                TextButton(onClick = onSkip) {
                    Text(SplashStrings.t(lang, "Saltar", "Skip"), fontWeight = FontWeight.SemiBold)
                }
            }

            Spacer(Modifier.height(12.dp))

            // Official Material 3 Expressive 1.5 Wavy Progress Indicator
            LinearWavyProgressIndicator(
                progress = { progressAnim },
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
            )

            Spacer(Modifier.height(16.dp))

            AnimatedContent(
                targetState = step,
                transitionSpec = {
                    val spec = spring<androidx.compose.ui.unit.IntOffset>(dampingRatio = 0.80f, stiffness = Spring.StiffnessMediumLow)
                    if (targetState > initialState) {
                        (slideInHorizontally(spec) { it / 2 } + fadeIn()) togetherWith (slideOutHorizontally(spec) { -it / 2 } + fadeOut())
                    } else {
                        (slideInHorizontally(spec) { -it / 2 } + fadeIn()) togetherWith (slideOutHorizontally(spec) { it / 2 } + fadeOut())
                    }
                },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                label = "onboardingStep"
            ) { currentStep ->
                Column(
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) {
                    when (currentStep) {
                        0 -> {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.tertiaryContainer
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Text(
                                        text = SplashStrings.t(lang, "100 % offline · sin cuentas ni nube", "100% offline · no account needed"),
                                        style = MaterialTheme.typography.labelMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                            }

                            Text(
                                text = SplashStrings.t(lang, "Bienvenido a Splash", "Welcome to Splash"),
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = SplashStrings.t(
                                    lang,
                                    "Cuéntanos un poco sobre ti para adaptar tu pantalla de Hoy (solo se guarda en tu móvil).",
                                    "Tell us a bit about yourself to tailor your Today screen (stored only on your phone)."
                                ),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            OutlinedTextField(
                                value = userName,
                                onValueChange = { userName = it.take(28) },
                                singleLine = true,
                                shape = RoundedCornerShape(22.dp),
                                leadingIcon = {
                                    Icon(Icons.Rounded.Person, contentDescription = null)
                                },
                                label = { Text(SplashStrings.t(lang, "¿Cómo te llamas?", "What's your name?")) },
                                placeholder = { Text(SplashStrings.t(lang, "Ej. Sergi", "e.g. Alex")) },
                                modifier = Modifier.fillMaxWidth()
                            )

                            Text(
                                text = SplashStrings.t(
                                    lang,
                                    "¿Qué quieres conseguir descargándote la app?",
                                    "What do you want to achieve with Splash?"
                                ),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onBackground
                            )

                            // Material 3 Expressive Segmented List with spring shape-morphing on selection
                            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                focusReasons.forEachIndexed { idx, reason ->
                                    val isSel = selectedReason == reason.id
                                    val isFirst = idx == 0
                                    val isLast = idx == focusReasons.lastIndex
                                    val topRadius by animateDpAsState(
                                        targetValue = when {
                                            isSel -> 28.dp
                                            isFirst -> 26.dp
                                            else -> 8.dp
                                        },
                                        animationSpec = spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessMediumLow),
                                        label = "reasonTopR"
                                    )
                                    val botRadius by animateDpAsState(
                                        targetValue = when {
                                            isSel -> 28.dp
                                            isLast -> 26.dp
                                            else -> 8.dp
                                        },
                                        animationSpec = spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessMediumLow),
                                        label = "reasonBotR"
                                    )
                                    val cardShape = RoundedCornerShape(
                                        topStart = topRadius,
                                        topEnd = topRadius,
                                        bottomStart = botRadius,
                                        bottomEnd = botRadius
                                    )
                                    val bg = if (isDark) reason.darkBg else reason.lightBg
                                    val fg = if (isDark) reason.darkFg else reason.lightFg

                                    Surface(
                                        shape = cardShape,
                                        color = if (isSel) bg else MaterialTheme.colorScheme.surfaceContainerLow,
                                        border = if (isSel) BorderStroke(1.8.dp, fg.copy(alpha = 0.55f)) else null,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(cardShape)
                                            .clickable { selectedReason = reason.id }
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                                        ) {
                                            Surface(
                                                shape = if (isSel) CircleShape else RoundedCornerShape(14.dp),
                                                color = if (isSel) fg.copy(alpha = 0.18f) else bg,
                                                modifier = Modifier.size(42.dp)
                                            ) {
                                                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                                    Icon(
                                                        imageVector = reason.icon,
                                                        contentDescription = null,
                                                        tint = fg,
                                                        modifier = Modifier.size(21.dp)
                                                    )
                                                }
                                            }
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = if (lang == AppLanguage.EN) reason.titleEn else reason.titleEs,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    color = if (isSel) fg else MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = if (lang == AppLanguage.EN) reason.subEn else reason.subEs,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = if (isSel) fg.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            if (isSel) {
                                                Icon(
                                                    imageVector = Icons.Rounded.CheckCircle,
                                                    contentDescription = null,
                                                    tint = fg,
                                                    modifier = Modifier.size(24.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        1 -> {
                            Text(
                                text = SplashStrings.t(
                                    lang,
                                    "Tus metas y hábitos diarios",
                                    "Your daily goals & habits"
                                ),
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = SplashStrings.t(
                                    lang,
                                    "Marca varios (recomendado 3) o añade los tuyos. Cada mañana a las 06:00 podrás confirmar o cambiar tus metas del día.",
                                    "Select several (3 recommended) or add your own. Every morning at 6:00 AM you can confirm or swap your goals."
                                ),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            val allOptions = (defaultSuggestions + selectedHabits).distinct()
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                allOptions.forEach { habit ->
                                    val isSel = habit in selectedHabits
                                    ToggleButton(
                                        checked = isSel,
                                        onCheckedChange = { checked ->
                                            selectedHabits = if (!checked) {
                                                selectedHabits - habit
                                            } else if (selectedHabits.size < 6) {
                                                selectedHabits + habit
                                            } else {
                                                selectedHabits
                                            }
                                        },
                                        colors = ToggleButtonDefaults.colors(
                                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                            contentColor = MaterialTheme.colorScheme.onSurface,
                                            checkedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                            checkedContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                        ),
                                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)
                                    ) {
                                        if (isSel) {
                                            Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(6.dp))
                                        }
                                        Text(habit, fontWeight = if (isSel) FontWeight.Bold else FontWeight.Medium)
                                    }
                                }
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                OutlinedTextField(
                                    value = customInput,
                                    onValueChange = { customInput = it.take(56) },
                                    singleLine = true,
                                    shape = RoundedCornerShape(22.dp),
                                    label = { Text(SplashStrings.t(lang, "Añade una meta tuya", "Add your own goal")) },
                                    placeholder = { Text(SplashStrings.t(lang, "Ej. Estudiar inglés 20 min", "e.g. Practice Spanish 20m")) },
                                    modifier = Modifier.weight(1f)
                                )
                                FilledTonalIconButton(
                                    onClick = {
                                        val clean = customInput.trim()
                                        if (clean.isNotEmpty() && clean !in selectedHabits && selectedHabits.size < 6) {
                                            selectedHabits = selectedHabits + clean
                                            customInput = ""
                                        }
                                    },
                                    modifier = Modifier.size(52.dp)
                                ) {
                                    Icon(Icons.Rounded.Add, contentDescription = SplashStrings.t(lang, "Añadir", "Add"))
                                }
                            }

                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Text(
                                    text = SplashStrings.t(
                                        lang,
                                        "Seleccionadas: ${selectedHabits.size}/6 · puedes marcar varias a la vez",
                                        "Selected: ${selectedHabits.size}/6 · you can pick multiple at once"
                                    ),
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                                )
                            }
                        }

                        2 -> {
                            Surface(
                                shape = RoundedCornerShape(28.dp),
                                color = Color.Transparent,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(28.dp))
                                    .background(
                                        if (isDark) {
                                            Brush.linearGradient(listOf(Color(0xFF211834), Color(0xFF14272B)))
                                        } else {
                                            Brush.linearGradient(listOf(Color(0xFFF1E8FF), Color(0xFFE2F4F1)))
                                        }
                                    )
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(18.dp),
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(48.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                            Icon(
                                                imageVector = Icons.Rounded.MailOutline,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.onPrimary,
                                                modifier = Modifier.size(24.dp)
                                            )
                                        }
                                    }
                                    Column {
                                        Text(
                                            text = SplashStrings.t(lang, "Carta a tu yo del futuro", "Letter to your future self"),
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        Text(
                                            text = SplashStrings.t(
                                                lang,
                                                "Opcional · se guarda en tu Muro Real para leerla más adelante y ver si lo has logrado.",
                                                "Optional · saved in your Real Wall so you can reopen it later and check your progress."
                                            ),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }

                            Text(
                                text = SplashStrings.t(
                                    lang,
                                    "¿Qué quieres haber conseguido dentro de unos meses?",
                                    "What do you want to have achieved a few months from now?"
                                ),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onBackground
                            )

                            val letterPrompts = if (lang == AppLanguage.EN) {
                                listOf(
                                    "I want to feel proud of using my time on what really matters.",
                                    "I want to build a rock-solid daily routine and finish my project."
                                )
                            } else {
                                listOf(
                                    "Quiero mirar atrás en unos meses y estar orgulloso de haber aprovechado cada día.",
                                    "Quiero haber cogido constancia con mis hábitos y sacar adelante mis proyectos."
                                )
                            }
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                letterPrompts.forEach { sample ->
                                    FilledTonalButton(
                                        onClick = {
                                            futureLetter = if (futureLetter.isBlank()) sample else "$futureLetter\n$sample"
                                        },
                                        shapes = ButtonDefaults.shapes(),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                    ) {
                                        Text(sample.take(36) + "…", style = MaterialTheme.typography.labelMedium)
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = futureLetter,
                                onValueChange = { futureLetter = it.take(1200) },
                                minLines = 5,
                                maxLines = 8,
                                shape = RoundedCornerShape(24.dp),
                                label = { Text(SplashStrings.t(lang, "Tu carta (opcional)", "Your letter (optional)")) },
                                placeholder = {
                                    Text(
                                        SplashStrings.t(
                                            lang,
                                            "Querido yo del futuro: hoy empiezo con Splash porque quiero conseguir...",
                                            "Dear future me: today I'm starting Splash because I want to achieve..."
                                        )
                                    )
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        else -> {
                            Text(
                                text = SplashStrings.t(
                                    lang,
                                    "¿A qué hora empiezas el día?",
                                    "What time does your day start?"
                                ),
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text = SplashStrings.t(
                                    lang,
                                    "Un aviso limpio por la mañana para fijar tus metas del día, y un cierre suave por la tarde solo si te quedan pendientes.",
                                    "One clean morning ping to set your daily goals, plus a gentle evening check only if any are still pending."
                                ),
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            // M3 Expressive Segmented Ritual Cards
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp, bottomStart = 10.dp, bottomEnd = 10.dp),
                                    color = if (isDark) Color(0xFF15291A) else Color(0xFFE3F3DF),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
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
                                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Icon(Icons.Rounded.WbSunny, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                                Column {
                                                    Text(
                                                        text = SplashStrings.t(lang, "Ritual de mañana", "Morning ritual"),
                                                        style = MaterialTheme.typography.titleSmall,
                                                        fontWeight = FontWeight.ExtraBold
                                                    )
                                                    Text(
                                                        text = SplashStrings.t(lang, "Elegir tus metas del día", "Pick your goals for today"),
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            }
                                            Switch(checked = morningEnabled, onCheckedChange = { morningEnabled = it })
                                        }
                                        if (morningEnabled) {
                                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                                listOf(7, 8, 9, 10, 11).forEach { hr ->
                                                    ToggleButton(
                                                        checked = morningHour == hr,
                                                        onCheckedChange = { morningHour = hr },
                                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                                    ) {
                                                        Text("${hr}:00", fontWeight = FontWeight.Bold)
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                Surface(
                                    shape = RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp, bottomStart = 28.dp, bottomEnd = 28.dp),
                                    color = if (isDark) Color(0xFF281D10) else Color(0xFFFFEFE0),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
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
                                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                                modifier = Modifier.weight(1f)
                                            ) {
                                                Icon(Icons.Rounded.NotificationsActive, contentDescription = null, tint = Color(0xFFD9843B))
                                                Column {
                                                    Text(
                                                        text = SplashStrings.t(lang, "Cierre suave por la tarde", "Gentle evening check"),
                                                        style = MaterialTheme.typography.titleSmall,
                                                        fontWeight = FontWeight.ExtraBold
                                                    )
                                                    Text(
                                                        text = SplashStrings.t(lang, "Solo suena si te quedan metas hoy", "Only pings if goals are still pending"),
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            }
                                            Switch(checked = eveningEnabled, onCheckedChange = { eveningEnabled = it })
                                        }
                                        if (eveningEnabled) {
                                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                                listOf(18, 19, 20, 21).forEach { hr ->
                                                    ToggleButton(
                                                        checked = eveningHour == hr,
                                                        onCheckedChange = { eveningHour = hr },
                                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                                    ) {
                                                        Text("${hr}:00", fontWeight = FontWeight.Bold)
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
            }

            Spacer(Modifier.height(12.dp))

            // Official Material 3 Expressive press-to-morph action buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                if (step > 0) {
                    FilledTonalButton(
                        onClick = { step -= 1 },
                        shapes = ButtonDefaults.shapes(),
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                    ) {
                        Text(SplashStrings.t(lang, "Atrás", "Back"), fontWeight = FontWeight.Bold)
                    }
                }
                Button(
                    onClick = {
                        if (step < totalSteps - 1) {
                            step += 1
                        } else {
                            onFinish(
                                userName,
                                selectedReason,
                                selectedHabits,
                                futureLetter,
                                morningEnabled,
                                morningHour,
                                eveningEnabled,
                                eveningHour
                            )
                        }
                    },
                    shapes = ButtonDefaults.shapes(),
                    modifier = Modifier
                        .weight(1.6f)
                        .height(54.dp)
                ) {
                    Text(
                        text = when {
                            step == 2 && futureLetter.isBlank() -> SplashStrings.t(lang, "Omitir por ahora", "Skip for now")
                            step < totalSteps - 1 -> SplashStrings.t(lang, "Siguiente", "Next")
                            else -> SplashStrings.t(lang, "Empezar mi bioma", "Start my biome")
                        },
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}
