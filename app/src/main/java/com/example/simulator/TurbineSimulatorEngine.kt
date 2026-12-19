package com.example.simulator

import com.example.domain.model.SimulatorInputs
import com.example.domain.model.SimulatorOutputs
import kotlin.math.pow

/**
 * Simplified conceptual thermodynamic & auxiliary-system model based on
 * ideal/polytropic Brayton cycle relationships for EDUCATION ONLY.
 *
 * Clearly NOT a replica of Siemens SGT-600 control software or OEM maps.
 */
object TurbineSimulatorEngine {
    fun compute(inputs: SimulatorInputs): SimulatorOutputs {
        val load = inputs.loadPercent.coerceIn(0f, 100f) / 100f
        val tAmbientC = inputs.ambientTempC.coerceIn(0f, 50f)
        val t1K = tAmbientC + 273.15f
        val fuelIdx = inputs.fuelFlowIndex.coerceIn(0.7f, 1.25f)
        val fouling = inputs.compressorFoulingPercent.coerceIn(0f, 35f) / 100f
        val oilCooling = inputs.oilCoolingEffectiveness.coerceIn(40f, 100f) / 100f

        // Conceptual shaft speed (%) — twin-shaft gas generator speed climbs with load
        val baseSpeed = 62f + load * 38f - fouling * 4.5f
        val shaftSpeed = (baseSpeed * (0.94f + 0.06f * fuelIdx)).coerceIn(50f, 108f)

        // Conceptual compressor pressure ratio (fouling & high ambient reduce PR)
        val ambientFactor = (288.15f / t1K).pow(0.7f)
        val rawPr = 2.6f + load * 11.4f
        val pressureRatio = (rawPr * (1f - fouling * 0.35f) * ambientFactor).coerceIn(2.0f, 16.5f)

        // Polytropic compressor discharge temperature T2 = T1 * PR^((gamma-1)/(gamma*eta_c))
        val etaComp = (0.86f - fouling * 0.25f).coerceIn(0.65f, 0.90f)
        val exponentComp = 0.2857f / etaComp
        val t2K = t1K * pressureRatio.pow(exponentComp)
        val t2C = t2K - 273.15f

        // Conceptual combustor firing temperature T3 scales with fuel flow and load
        val t3K = (t2K + (280f + 460f * load) * fuelIdx).coerceIn(t2K + 180f, 1620f)

        // Turbine expansion toward exhaust pressure
        val etaTurb = 0.87f
        val exponentTurb = 0.25f * etaTurb
        val t4K = t3K / pressureRatio.pow(exponentTurb)
        val exhaustTempC = (t4K - 273.15f).coerceIn(240f, 720f)

        // Relative shaft power & conceptual thermal efficiency
        val powerRaw = (load * fuelIdx * (1f - fouling * 0.42f) * ambientFactor * 100f)
        val relativePower = powerRaw.coerceIn(0f, 118f)
        val effIdeal = 1f - 1f / pressureRatio.pow(0.2857f)
        val conceptualEff = ((effIdeal * (0.58f + 0.14f * load) * (1f - fouling * 0.28f)) * 100f)
            .coerceIn(10f, 44f)

        // Conceptual lube oil system response
        val heatLoad = 12f + load * 18f + (shaftSpeed / 100f) * 8f
        val oilTempC = (34f + heatLoad / (0.6f + oilCooling * 0.85f) + (tAmbientC - 15f) * 0.22f)
            .coerceIn(30f, 88f)
        // Hotter oil thins viscosity slightly, lowering pressure index slightly
        val oilViscosityFactor = 1f - ((oilTempC - 45f) * 0.004f).coerceIn(-0.12f, 0.22f)
        val oilPressureBar = ((2.1f + (shaftSpeed / 100f) * 1.15f) * oilViscosityFactor)
            .coerceIn(1.2f, 4.2f)

        val warning = when {
            exhaustTempC > 620f -> "دمای اگزوز در این سناریوی آموزشی بالا رفته است (کاهش ضریب سوخت یا بررسی آلودگی کمپرسور)."
            oilTempC > 72f -> "دمای روغن‌کاری در این سناریو بالا است؛ راندمان خنک‌کاری روغن را بررسی کنید."
            fouling > 0.22f -> "آلودگی شدید کمپرسور باعث افت نسبت فشار و افزایش دمای خروجی در مدل آموزشی شده است."
            else -> null
        }

        return SimulatorOutputs(
            shaftSpeedPercent = shaftSpeed,
            pressureRatio = pressureRatio,
            compressorDischargeTempC = t2C,
            exhaustTempC = exhaustTempC,
            relativePowerPercent = relativePower,
            conceptualEfficiencyPercent = conceptualEff,
            lubeOilTempC = oilTempC,
            lubeOilPressureIndexBar = oilPressureBar,
            warningNoteFa = warning
        )
    }
}
