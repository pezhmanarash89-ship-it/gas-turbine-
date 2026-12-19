package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.AppSettings
import com.example.domain.model.SimulatorInputs
import com.example.domain.model.SimulatorOutputs
import com.example.ui.components.BraytonCycleDiagramCanvas
import com.example.ui.components.FullScreenZoomableImageDialog
import com.example.ui.components.IndustrialCard
import com.example.ui.components.MetricPillTile
import com.example.ui.components.SafetyDisclaimerBanner
import com.example.ui.components.ScreenTopBar
import com.example.ui.components.SectionHeroBanner
import com.example.ui.components.SimulatorTrendCanvas
import com.example.ui.components.blueprintGridBackground
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ExhaustHot
import com.example.ui.theme.IndustrialOrange
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalTurbineColors
import com.example.ui.theme.StatusDanger
import com.example.ui.theme.StatusSuccess
import com.example.ui.viewmodel.SimTrendPoint

@Composable
fun SimulatorScreen(
    settings: AppSettings,
    inputs: SimulatorInputs,
    outputs: SimulatorOutputs,
    history: List<SimTrendPoint>,
    onUpdateInputs: ((SimulatorInputs) -> SimulatorInputs) -> Unit,
    onReset: () -> Unit,
    onBack: () -> Unit
) {
    val extra = LocalTurbineColors.current
    var showSimBannerZoom by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(extra.bgDeep)
            .blueprintGridBackground(extra.isDark)
    ) {
        ScreenTopBar(
            titleFa = "شبیه‌ساز آموزشی توربین گازی",
            subtitleEn = "Conceptual Brayton Cycle Simulator",
            showEnglish = settings.showEnglishTerms,
            onBack = onBack,
            actions = {
                IconButton(onClick = onReset) {
                    Icon(Icons.Outlined.RestartAlt, contentDescription = "بازنشانی شبیه‌ساز", tint = CyanAccent)
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "simulator_hero_banner") {
                SectionHeroBanner(
                    imageRes = R.drawable.img_banner_simulator_1797627797638,
                    contentDescription = "اتاق کنترل شبیه‌ساز توربین گازی",
                    badgeTextFa = "شبیه‌ساز چرخه برایتون",
                    captionFa = "تمرین تعاملی در شرایط بار و دمای محیط متفاوت",
                    accentColor = ElectricBlue,
                    height = 158.dp,
                    showZoomHint = true,
                    onClick = { showSimBannerZoom = true }
                )
            }
            item {
                SafetyDisclaimerBanner(
                    textFa = "مدل ریاضی مفهومی برای آموزش روابط متغیرهای چرخه برایتون و روغن‌کاری. این شبیه‌ساز بازتولید نرم‌افزار کنترل یا رفتار دقیق SGT-600 نیست.",
                    accentColor = IndustrialOrange
                )
            }

            // Warning alert when educational threshold crossed
            outputs.warningNoteFa?.let { warn ->
                item {
                    SafetyDisclaimerBanner(textFa = warn, accentColor = StatusDanger)
                }
            }

            // Scenario presets
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = inputs.loadPercent in 68f..72f && inputs.ambientTempC in 14f..16f && inputs.compressorFoulingPercent < 8f,
                            onClick = { onReset() },
                            label = { Text("شرایط ISO") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = inputs.ambientTempC >= 40f,
                            onClick = {
                                onUpdateInputs {
                                    it.copy(loadPercent = 90f, ambientTempC = 44f, oilCoolingEffectiveness = 65f)
                                }
                            },
                            label = { Text("هوای گرم تابستان") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = inputs.compressorFoulingPercent >= 22f,
                            onClick = {
                                onUpdateInputs {
                                    it.copy(loadPercent = 82f, compressorFoulingPercent = 28f, fuelFlowIndex = 1.08f)
                                }
                            },
                            label = { Text("آلودگی کمپرسور") }
                        )
                    }
                    item {
                        FilterChip(
                            selected = inputs.loadPercent <= 35f,
                            onClick = {
                                onUpdateInputs {
                                    it.copy(loadPercent = 28f, fuelFlowIndex = 0.82f, compressorFoulingPercent = 4f)
                                }
                            },
                            label = { Text("بار جزئی (Part Load)") }
                        )
                    }
                }
            }

            // Digital Telemetry Readouts
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MetricPillTile("سرعت محور", "%.1f".format(outputs.shaftSpeedPercent), "%", CyanAccent, Modifier.weight(1f))
                        MetricPillTile("نسبت فشار", "%.1f".format(outputs.pressureRatio), ":1", ElectricBlue, Modifier.weight(1f))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MetricPillTile("دمای تخلیه کمپرسور", "${outputs.compressorDischargeTempC.toInt()}", "°C", ElectricBlue, Modifier.weight(1f))
                        MetricPillTile(
                            "دمای اگزوز (EGT)",
                            "${outputs.exhaustTempC.toInt()}",
                            "°C",
                            if (outputs.exhaustTempC > 620f) StatusDanger else ExhaustHot,
                            Modifier.weight(1f)
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MetricPillTile("توان نسبی", "%.0f".format(outputs.relativePowerPercent), "%", StatusSuccess, Modifier.weight(1f))
                        MetricPillTile("راندمان مفهومی", "%.1f".format(outputs.conceptualEfficiencyPercent), "%", StatusSuccess, Modifier.weight(1f))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MetricPillTile(
                            "دمای روغن‌کاری",
                            "%.1f".format(outputs.lubeOilTempC),
                            "°C",
                            if (outputs.lubeOilTempC > 72f) StatusDanger else CyanAccent,
                            Modifier.weight(1f)
                        )
                        MetricPillTile("شاخص فشار روغن", "%.2f".format(outputs.lubeOilPressureIndexBar), "bar", IndustrialOrange, Modifier.weight(1f))
                    }
                }
            }

            // Live Dynamic T-s Brayton Diagram
            item {
                Text("نمودار مفهومی دما-آنتروپی (Brayton T-s)", style = MaterialTheme.typography.titleSmall, color = CyanAccent)
                BraytonCycleDiagramCanvas(outputs = outputs, ambientTempC = inputs.ambientTempC)
            }

            // Sliders Control Deck
            item {
                IndustrialCard {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("پارامترهای ورودی آموزشی", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground)

                        SimSlider(
                            labelFa = "درخواست بار (Load Demand)",
                            valueText = "${inputs.loadPercent.toInt()} %",
                            value = inputs.loadPercent,
                            range = 0f..100f,
                            accent = ElectricBlue
                        ) { v -> onUpdateInputs { it.copy(loadPercent = v) } }

                        SimSlider(
                            labelFa = "دمای هوای محیط (Ambient Temp)",
                            valueText = "${inputs.ambientTempC.toInt()} °C",
                            value = inputs.ambientTempC,
                            range = 0f..50f,
                            accent = IndustrialOrange
                        ) { v -> onUpdateInputs { it.copy(ambientTempC = v) } }

                        SimSlider(
                            labelFa = "شاخص جریان سوخت (Fuel Flow Index)",
                            valueText = "%.2f x".format(inputs.fuelFlowIndex),
                            value = inputs.fuelFlowIndex,
                            range = 0.7f..1.25f,
                            accent = ExhaustHot
                        ) { v -> onUpdateInputs { it.copy(fuelFlowIndex = v) } }

                        SimSlider(
                            labelFa = "آلودگی کمپرسور (Fouling)",
                            valueText = "${inputs.compressorFoulingPercent.toInt()} %",
                            value = inputs.compressorFoulingPercent,
                            range = 0f..35f,
                            accent = StatusDanger
                        ) { v -> onUpdateInputs { it.copy(compressorFoulingPercent = v) } }

                        SimSlider(
                            labelFa = "راندمان خنک‌کاری روغن (Oil Cooling)",
                            valueText = "${inputs.oilCoolingEffectiveness.toInt()} %",
                            value = inputs.oilCoolingEffectiveness,
                            range = 40f..100f,
                            accent = CyanAccent
                        ) { v -> onUpdateInputs { it.copy(oilCoolingEffectiveness = v) } }
                    }
                }
            }

            // Live Trend Chart
            item {
                Text("روند تغییرات اخیر (EGT / PR / Oil °C)", style = MaterialTheme.typography.titleSmall, color = CyanAccent)
                SimulatorTrendCanvas(history = history)
            }
        }
    }
    if (showSimBannerZoom) {
        FullScreenZoomableImageDialog(
            imageRes = R.drawable.img_banner_simulator_1797627797638,
            titleFa = "شبیه‌ساز آموزشی توربین گازی",
            subtitleEn = "Conceptual Brayton Control Console",
            contentDescription = "اتاق کنترل شبیه‌ساز توربین گازی",
            onDismiss = { showSimBannerZoom = false }
        )
    }
}

@Composable
private fun SimSlider(
    labelFa: String,
    valueText: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    accent: Color,
    onChange: (Float) -> Unit
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(labelFa, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
            Text(
                valueText,
                style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMonoFontFamily),
                color = accent
            )
        }
        Slider(
            value = value,
            onValueChange = onChange,
            valueRange = range,
            colors = SliderDefaults.colors(thumbColor = accent, activeTrackColor = accent)
        )
    }
}
