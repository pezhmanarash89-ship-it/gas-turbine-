package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.PushPin
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.outlined.ZoomIn
import androidx.compose.material.icons.outlined.ZoomOut
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.AppSettings
import com.example.domain.model.TurbineComponent3D
import com.example.domain.model.TurbineComponentId
import com.example.ui.components.IndustrialCard
import com.example.ui.components.ScreenTopBar
import com.example.ui.components.StageBadgePill
import com.example.ui.components.StageChevronStrip
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.IndustrialOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalTurbineColors
import com.example.viewer3d.CameraState3D
import com.example.viewer3d.Turbine3DViewerCanvas

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Viewer3DScreen(
    settings: AppSettings,
    components: List<TurbineComponent3D>,
    initialFocusComponent: TurbineComponentId?,
    onClearFocusComponent: () -> Unit,
    onOpenLesson: (String) -> Unit
) {
    val extra = LocalTurbineColors.current
    var viewModeAnatomy by remember { mutableStateOf(false) }
    var camera by remember { mutableStateOf(CameraState3D()) }
    var selectedComponent by remember { mutableStateOf<TurbineComponentId?>(null) }
    var sheetComponent by remember { mutableStateOf<TurbineComponentId?>(null) }
    var hiddenComponents by remember { mutableStateOf<Set<TurbineComponentId>>(emptySet()) }
    var cutawayEnabled by remember { mutableStateOf(true) }
    var showFlow by remember { mutableStateOf(true) }
    var isPlaying by remember { mutableStateOf(true) }
    var speed by remember { mutableFloatStateOf(settings.defaultAnimationSpeed) }
    var explodeFactor by remember { mutableFloatStateOf(0f) }
    var showPins by remember { mutableStateOf(true) }
    var showLayerControls by remember { mutableStateOf(false) }
    var activeStage by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(initialFocusComponent) {
        if (initialFocusComponent != null) {
            selectedComponent = initialFocusComponent
            sheetComponent = initialFocusComponent
            onClearFocusComponent()
        }
    }

    val stageExplanations = listOf(
        "مرحله ۱ — ورود هوا: هوای تمیز محیط با کمترین تلاطم و افت فشار به دهانه کمپرسور هدایت می‌شود.",
        "مرحله ۲ — کمپرسور: ردیف‌های متوالی روتور و استاتور فشار هوا را چندین برابر افزایش می‌دهند.",
        "مرحله ۳ — محفظه احتراق: سوخت با هوای فشرده مخلوط و در فشار تقریباً ثابت محترق می‌شود.",
        "مرحله ۴ — توربین: گازهای داغ منبسط شده و انرژی حرارتی را به توان مکانیکی چرخشی تبدیل می‌کنند.",
        "مرحله ۵ — اگزوز: دیفیوزر سرعت گازها را کاهش و به شکل ایمن به دودکش یا بویلر بازیاب هدایت می‌کند."
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
    ) {
        ScreenTopBar(
            titleFa = "آموزش سه‌بعدی و جریان هوا",
            subtitleEn = "Interactive 3D & Brayton Flow",
            showEnglish = settings.showEnglishTerms
        )

        // Mode switcher: Interactive 3D vs Anatomy Cutaway Diagram
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = !viewModeAnatomy,
                onClick = { viewModeAnatomy = false },
                label = { Text("مدل سه‌بعدی تعاملی") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = ElectricBlue,
                    selectedLabelColor = Color.White
                ),
                modifier = Modifier.weight(1f).testTag("viewer_mode_3d")
            )
            FilterChip(
                selected = viewModeAnatomy,
                onClick = { viewModeAnatomy = true },
                label = { Text("نمای برش تشریحی") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = IndustrialOrange,
                    selectedLabelColor = Color(0xFF2B1600)
                ),
                modifier = Modifier.weight(1f).testTag("viewer_mode_anatomy")
            )
        }

        // Honest Generic 3D Model badge
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            shape = RoundedCornerShape(10.dp),
            color = extra.cardBg,
            border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.4f))
        ) {
            Text(
                text = if (!viewModeAnatomy)
                    "مدل آموزشی سه‌بعدی عمومی توربین گازی (نه مدل دقیق CAD زیمنس SGT-600) • معماری آماده GLB/glTF"
                else
                    "نمای گرافیکی تشریحی اجزای توربین گازی — با دو انگشت زوم و جابه‌جا کنید",
                style = MaterialTheme.typography.labelSmall,
                color = CyanAccent,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
            )
        }

        // Interactive Stage Chevron Bar
        StageChevronStrip(
            activeStage = activeStage,
            onStageClick = { stage ->
                activeStage = if (activeStage == stage) null else stage
                selectedComponent = null
            },
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
        )

        if (activeStage != null) {
            Text(
                text = stageExplanations[activeStage!!],
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 2.dp)
            )
        }

        // Main Viewport Area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 12.dp, vertical = 4.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(Color(0xFF040B16))
        ) {
            if (!viewModeAnatomy) {
                Turbine3DViewerCanvas(
                    camera = camera,
                    onCameraChange = { camera = it },
                    selectedComponent = selectedComponent,
                    onComponentTapped = { id ->
                        selectedComponent = id
                        sheetComponent = id
                        activeStage = null
                    },
                    hiddenComponents = hiddenComponents,
                    cutawayEnabled = cutawayEnabled,
                    showFlowAnimation = showFlow,
                    isPlaying = isPlaying,
                    animationSpeed = speed,
                    explodeFactor = explodeFactor,
                    showComponentPins = showPins,
                    activeStageHighlight = activeStage
                )

                // Overlay camera buttons (top-start)
                Column(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ViewerOverlayIconBtn(Icons.Outlined.ZoomIn, "بزرگ‌نمایی") {
                        camera = camera.copy(zoom = (camera.zoom * 1.2f).coerceAtMost(2.6f))
                    }
                    ViewerOverlayIconBtn(Icons.Outlined.ZoomOut, "کوچک‌نمایی") {
                        camera = camera.copy(zoom = (camera.zoom * 0.82f).coerceAtLeast(0.55f))
                    }
                    ViewerOverlayIconBtn(Icons.Outlined.RestartAlt, "بازنشانی دوربین") {
                        camera = CameraState3D()
                        explodeFactor = 0f
                        selectedComponent = null
                        activeStage = null
                    }
                }

                // Overlay toggle buttons (top-end)
                Column(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ViewerOverlayIconBtn(
                        if (isPlaying) Icons.Outlined.Pause else Icons.Outlined.PlayArrow,
                        "پخش/توقف انیمیشن",
                        tint = IndustrialOrange
                    ) { isPlaying = !isPlaying }
                    ViewerOverlayIconBtn(
                        Icons.Outlined.Air,
                        "نمایش جریان هوا",
                        tint = if (showFlow) CyanAccent else Color.Gray
                    ) { showFlow = !showFlow }
                    ViewerOverlayIconBtn(
                        Icons.Outlined.PushPin,
                        "نمایش پین اجزا",
                        tint = if (showPins) Color.White else Color.Gray
                    ) { showPins = !showPins }
                    ViewerOverlayIconBtn(
                        Icons.Outlined.Layers,
                        "مدیریت لایه‌ها",
                        tint = if (showLayerControls) ElectricBlue else Color.White
                    ) { showLayerControls = !showLayerControls }
                }

                // Gesture hint pill
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 8.dp),
                    shape = RoundedCornerShape(50),
                    color = Color(0xFF071426).copy(alpha = 0.78f)
                ) {
                    Text(
                        text = "چرخش: لمس و کشیدن • زوم: دو انگشت • انتخاب جزء: ضربه روی مدل",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFA8B8CB),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            } else {
                // Zoomable/Pannable real high-res anatomy diagram provided by user
                var diagScale by remember { mutableFloatStateOf(1f) }
                var diagOffset by remember { mutableStateOf(Offset.Zero) }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(Unit) {
                            detectTransformGestures { _, pan, zoom, _ ->
                                val nextScale = (diagScale * zoom).coerceIn(1f, 3.5f)
                                diagScale = nextScale
                                diagOffset = if (nextScale > 1f) {
                                    Offset(
                                        (diagOffset.x + pan.x).coerceIn(-600f, 600f),
                                        (diagOffset.y + pan.y).coerceIn(-350f, 350f)
                                    )
                                } else Offset.Zero
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.turbine_anatomy_cutaway),
                        contentDescription = "نمودار برش‌خورده ساختار و اجزای توربین گازی",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer(
                                scaleX = diagScale,
                                scaleY = diagScale,
                                translationX = diagOffset.x,
                                translationY = diagOffset.y
                            )
                    )
                }
                IconButton(
                    onClick = { diagScale = 1f; diagOffset = Offset.Zero },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .background(Color(0xFF071426).copy(alpha = 0.8f), RoundedCornerShape(12.dp))
                ) {
                    Icon(Icons.Outlined.RestartAlt, contentDescription = "بازنشانی زوم", tint = CyanAccent)
                }
            }
        }

        // Control Sliders Panel (Speed, Exploded View, Cutaway)
        if (!viewModeAnatomy) {
            IndustrialCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "سرعت انیمیشن: ${"%.1f".format(speed)}x",
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                                color = CyanAccent
                            )
                            Slider(
                                value = speed,
                                onValueChange = { speed = it },
                                valueRange = 0.3f..2.5f,
                                colors = SliderDefaults.colors(thumbColor = CyanAccent, activeTrackColor = CyanAccent),
                                modifier = Modifier.height(30.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "نمای انفجاری: ${(explodeFactor * 100).toInt()}٪",
                                style = MaterialTheme.typography.labelSmall.copy(fontFamily = JetBrainsMonoFontFamily),
                                color = IndustrialOrange
                            )
                            Slider(
                                value = explodeFactor,
                                onValueChange = { explodeFactor = it },
                                valueRange = 0f..1f,
                                colors = SliderDefaults.colors(thumbColor = IndustrialOrange, activeTrackColor = IndustrialOrange),
                                modifier = Modifier.height(30.dp)
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        FilterChip(
                            selected = cutawayEnabled,
                            onClick = { cutawayEnabled = !cutawayEnabled },
                            label = { Text("برش پوسته", style = MaterialTheme.typography.labelSmall) }
                        )
                        FilterChip(
                            selected = showFlow,
                            onClick = { showFlow = !showFlow },
                            label = { Text("ذرات جریان", style = MaterialTheme.typography.labelSmall) }
                        )
                        Text(
                            text = if (showLayerControls) "پنهان‌کردن لایه‌ها" else "تنظیم لایه‌های ۱۲گانه",
                            style = MaterialTheme.typography.labelSmall,
                            color = ElectricBlue,
                            modifier = Modifier
                                .clickable { showLayerControls = !showLayerControls }
                                .padding(horizontal = 8.dp, vertical = 10.dp)
                        )
                    }
                }
            }
        }

        // Layer visibility toggle row when expanded
        if (showLayerControls && !viewModeAnatomy) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(components, key = { "vis_${it.id.name}" }) { comp ->
                    val isVisible = comp.id !in hiddenComponents
                    FilterChip(
                        selected = isVisible,
                        onClick = {
                            hiddenComponents = if (isVisible) hiddenComponents + comp.id else hiddenComponents - comp.id
                        },
                        leadingIcon = {
                            Icon(
                                if (isVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        label = { Text(comp.id.titleFa, style = MaterialTheme.typography.labelSmall) }
                    )
                }
            }
        }

        // 12 Component Quick-Select Chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(components, key = { it.id.name }) { comp ->
                val isSelected = selectedComponent == comp.id
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (isSelected) ElectricBlue else extra.cardBg,
                    border = BorderStroke(1.dp, if (isSelected) CyanAccent else extra.border),
                    modifier = Modifier.clickable {
                        selectedComponent = comp.id
                        sheetComponent = comp.id
                        activeStage = null
                    }
                ) {
                    Text(
                        text = comp.id.titleFa,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                    )
                }
            }
        }
    }

    // Component Details Bottom Sheet
    sheetComponent?.let { id ->
        val info = components.first { it.id == id }
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { sheetComponent = null },
            sheetState = sheetState,
            containerColor = extra.bgSecondary
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 6.dp)
                    .padding(bottom = 26.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        StageBadgePill(labelFa = info.stageTagFa, color = CyanAccent)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(info.id.titleFa, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onBackground)
                        if (settings.showEnglishTerms) {
                            Text(
                                info.id.titleEn,
                                style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFontFamily),
                                color = ElectricBlue
                            )
                        }
                    }
                    IconButton(onClick = { sheetComponent = null }) {
                        Icon(Icons.Outlined.Close, contentDescription = "بستن", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }

                SheetSection("وظیفه اصلی", info.primaryFunctionFa, CyanAccent)
                SheetSection("اصول عملکرد", info.operatingPrincipleFa, ElectricBlue)

                Text("ساختار و اجزای اصلی", style = MaterialTheme.typography.titleSmall, color = IndustrialOrange)
                info.constructionPartsFa.forEach {
                    Text("• $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                }

                Text("پارامترهای فنی مهم", style = MaterialTheme.typography.titleSmall, color = CyanAccent)
                info.technicalParametersFa.forEach { (k, v) ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(k, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(v, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.onBackground)
                    }
                }

                Text("مشکلات رایج", style = MaterialTheme.typography.titleSmall, color = extra.danger)
                info.commonProblemsFa.forEach {
                    Text("• $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                }

                Text("ملاحظات بازرسی", style = MaterialTheme.typography.titleSmall, color = extra.success)
                info.inspectionConsiderationsFa.forEach {
                    Text("• $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                }

                if (info.relatedLessonIds.isNotEmpty()) {
                    Button(
                        onClick = {
                            sheetComponent = null
                            onOpenLesson(info.relatedLessonIds.first())
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                    ) {
                        Icon(Icons.Outlined.School, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("مطالعه درس مرتبط")
                    }
                }
            }
        }
    }
}

@Composable
private fun ViewerOverlayIconBtn(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    description: String,
    tint: Color = Color.White,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFF071426).copy(alpha = 0.78f),
        border = BorderStroke(1.dp, Color(0xFF244971))
    ) {
        IconButton(onClick = onClick) {
            Icon(icon, contentDescription = description, tint = tint, modifier = Modifier.size(22.dp))
        }
    }
}

@Composable
private fun SheetSection(title: String, body: String, accent: Color) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = accent.copy(alpha = 0.1f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = accent)
            Spacer(modifier = Modifier.height(4.dp))
            Text(body, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
        }
    }
}
