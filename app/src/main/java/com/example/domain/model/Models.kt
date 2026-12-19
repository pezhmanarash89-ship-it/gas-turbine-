package com.example.domain.model

import androidx.compose.runtime.Immutable

enum class LearningLevel(val titleFa: String, val titleEn: String) {
    BEGINNER("مقدماتی", "Beginner"),
    PROFESSIONAL("تخصصی و صنعتی", "Professional")
}

enum class TurbineComponentId(
    val titleFa: String,
    val titleEn: String,
    val group: String
) {
    AIR_INTAKE("ورودی هوا", "Air Intake", "cold"),
    COMPRESSOR("کمپرسور محوری", "Axial Compressor", "cold"),
    COMPRESSOR_ROTOR("روتور کمپرسور", "Compressor Rotor", "cold"),
    COMPRESSOR_STATOR("استاتور کمپرسور", "Compressor Stator", "cold"),
    COMBUSTION_CHAMBER("محفظه احتراق", "Combustion Chamber", "hot"),
    FUEL_INJECTION("سیستم سوخت‌رسانی و انژکتور", "Fuel Injection System", "aux"),
    TURBINE_SECTION("بخش توربین", "Turbine Section", "hot"),
    TURBINE_ROTOR("روتور توربین", "Turbine Rotor", "hot"),
    TURBINE_BLADES("پره‌های توربین", "Turbine Blades", "hot"),
    BEARINGS("یاتاقان‌های جلو و عقب", "Journal & Thrust Bearings", "mech"),
    EXHAUST("بخش اگزوز", "Exhaust Section", "hot"),
    LUBRICATION("سیستم روغن‌کاری", "Lubrication System", "aux")
}

@Immutable
data class TurbineComponent3D(
    val id: TurbineComponentId,
    val primaryFunctionFa: String,
    val operatingPrincipleFa: String,
    val constructionPartsFa: List<String>,
    val technicalParametersFa: List<Pair<String, String>>,
    val commonProblemsFa: List<String>,
    val inspectionConsiderationsFa: List<String>,
    val relatedLessonIds: List<String>,
    val stageTagFa: String,
    val anchorX: Float,
    val anchorY: Float,
    val anchorZ: Float
)

@Immutable
data class TurbineSpecItem(
    val labelFa: String,
    val labelEn: String,
    val value: String,
    val isVerifiedPublic: Boolean = true,
    val sourceNoteFa: String = ""
)

@Immutable
data class TurbineModelSpec(
    val id: String,
    val nameFa: String,
    val nameEn: String,
    val manufacturer: String,
    val categoryFa: String,
    val architectureFa: String,
    val statusBadgeFa: String,
    val isFeaturedAvailable: Boolean,
    val isPremiumFuture: Boolean,
    val summaryFa: String,
    val sourceCitationFa: String,
    val specs: List<TurbineSpecItem>,
    val operatingPrinciplesFa: List<String>,
    val mainComponentsFa: List<String>,
    val auxiliaryNotesFa: List<String>,
    val maintenanceOverviewFa: List<String>,
    val troubleshootingHighlightsFa: List<String>,
    val glossaryTerms: List<Pair<String, String>>,
    val relatedLessonIds: List<String>,
    val relatedQuizCategory: QuizCategory?
)

@Immutable
data class LessonSection(
    val headingFa: String,
    val bodyFa: String,
    val formulaOrNote: String? = null,
    val bulletPointsFa: List<String> = emptyList()
)

@Immutable
data class Lesson(
    val id: String,
    val orderIndex: Int,
    val level: LearningLevel,
    val titleFa: String,
    val titleEn: String,
    val durationMinutes: Int,
    val moduleTagFa: String,
    val summaryFa: String,
    val objectivesFa: List<String>,
    val sections: List<LessonSection>,
    val keyTerms: List<Pair<String, String>>,
    val relatedComponents: List<TurbineComponentId>,
    val reviewQuestionFa: String,
    val reviewAnswerFa: String,
    val nextLessonId: String?,
    val isFreeTier: Boolean = true
)

enum class AuxSystemType {
    LUBRICATION, FUEL, STARTING, COOLING, CONTROL_PROTECTION
}

@Immutable
data class AuxComponentNode(
    val nameFa: String,
    val nameEn: String,
    val roleFa: String,
    val monitoringNoteFa: String
)

@Immutable
data class AuxiliarySystem(
    val id: String,
    val type: AuxSystemType,
    val titleFa: String,
    val titleEn: String,
    val overviewFa: String,
    val modelCaveatFa: String,
    val components: List<AuxComponentNode>,
    val relationshipsFa: List<String>,
    val relatedLessonIds: List<String>
)

@Immutable
data class TroubleshootingScenario(
    val id: String,
    val titleFa: String,
    val titleEn: String,
    val severityTagFa: String,
    val symptomFa: String,
    val possibleCausesFa: List<String>,
    val relevantComponents: List<TurbineComponentId>,
    val diagnosticReasoningFa: String,
    val inspectionConceptsFa: List<String>,
    val safetyPrecautionsFa: List<String>,
    val relatedLessonIds: List<String>
)

@Immutable
data class DiagnosticTreeNode(
    val id: String,
    val promptFa: String,
    val options: List<DiagnosticOption> = emptyList(),
    val conclusionTitleFa: String? = null,
    val conclusionDetailFa: String? = null,
    val relatedScenarioId: String? = null
)

@Immutable
data class DiagnosticOption(
    val labelFa: String,
    val nextNodeId: String
)

enum class QuizCategory(val titleFa: String, val titleEn: String) {
    FUNDAMENTALS("مبانی توربین گازی", "Fundamentals"),
    COMPRESSOR("کمپرسور محوری", "Compressor"),
    COMBUSTION("محفظه احتراق", "Combustion"),
    TURBINE("بخش توربین", "Turbine"),
    LUBRICATION_BEARINGS("روغن‌کاری و یاتاقان", "Lube & Bearings"),
    AUXILIARY_CONTROL("سیستم‌های جانبی و کنترل", "Auxiliary & Control"),
    TROUBLESHOOTING("عیب‌یابی آموزشی", "Troubleshooting")
}

enum class QuizDifficulty(val titleFa: String) {
    BEGINNER("مقدماتی"),
    INTERMEDIATE("متوسط"),
    PROFESSIONAL("تخصصی")
}

enum class QuestionType {
    MULTIPLE_CHOICE, TRUE_FALSE, STAGE_DIAGRAM
}

@Immutable
data class QuizQuestion(
    val id: String,
    val category: QuizCategory,
    val difficulty: QuizDifficulty,
    val type: QuestionType,
    val promptFa: String,
    val optionsFa: List<String>,
    val correctIndex: Int,
    val explanationFa: String,
    val diagramHighlightStage: Int? = null // 0=inlet,1=comp,2=comb,3=turb,4=exhaust
)

@Immutable
data class SimulatorInputs(
    val loadPercent: Float = 70f,            // 0..100 %
    val ambientTempC: Float = 15f,           // 0..50 °C
    val fuelFlowIndex: Float = 1.0f,         // 0.7..1.25
    val compressorFoulingPercent: Float = 5f,// 0..35 %
    val oilCoolingEffectiveness: Float = 85f // 40..100 %
)

@Immutable
data class SimulatorOutputs(
    val shaftSpeedPercent: Float,
    val pressureRatio: Float,
    val compressorDischargeTempC: Float,
    val exhaustTempC: Float,
    val relativePowerPercent: Float,
    val conceptualEfficiencyPercent: Float,
    val lubeOilTempC: Float,
    val lubeOilPressureIndexBar: Float,
    val warningNoteFa: String?
)

@Immutable
data class ContentPackage(
    val id: String,
    val titleFa: String,
    val subtitleFa: String,
    val statusFa: String,
    val isIncludedOffline: Boolean,
    val isEntitlementReadyFuture: Boolean,
    val estimatedSizeMb: String
)

@Immutable
data class AppSettings(
    val isDarkTheme: Boolean = true,
    val showEnglishTerms: Boolean = true,
    val fontScale: Float = 1.0f,
    val defaultAnimationSpeed: Float = 1.0f,
    val preferredLevel: LearningLevel = LearningLevel.BEGINNER
)
