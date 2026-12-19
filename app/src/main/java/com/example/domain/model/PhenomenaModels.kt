package com.example.domain.model

import androidx.compose.runtime.Immutable

enum class PhenomenonCategoryId(
    val orderIndex: Int,
    val titleFa: String,
    val titleEn: String,
    val subtitleFa: String
) {
    COMPRESSOR_INSTABILITIES(
        orderIndex = 1,
        titleFa = "ناپایداری‌های کمپرسور",
        titleEn = "Compressor Instabilities",
        subtitleFa = "پدیده‌های آیرودینامیکی ناپایدار و افت شدید عملکرد کمپرسور"
    ),
    COMPRESSOR_PERFORMANCE(
        orderIndex = 2,
        titleFa = "مفاهیم عملکردی کمپرسور",
        titleEn = "Compressor Performance Concepts",
        subtitleFa = "نقشه عملکرد، خط کارکرد و فاصله ایمن از محدوده ناپایداری"
    ),
    THERMAL_CONDENSATION(
        orderIndex = 3,
        titleFa = "پدیده‌های حرارتی و میعان",
        titleEn = "Thermal Phenomena & Condensation",
        subtitleFa = "تأثیر رطوبت، میعان، سوخت و گازهای خروجی بر اجزای توربین"
    ),
    SHUTDOWN_COOLING(
        orderIndex = 4,
        titleFa = "توقف و خنک‌کاری توربین",
        titleEn = "Shutdown & Cooling",
        subtitleFa = "فرآیند توقف کنترل‌شده، چرخش آهسته و مدیریت گرادیان حرارتی"
    ),
    ROTOR_MECHANICS(
        orderIndex = 5,
        titleFa = "رفتار مکانیکی روتور",
        titleEn = "Rotor Mechanical Behavior",
        subtitleFa = "تغییر شکل حرارتی، ارتعاشات شفت و حفاظت از لقی‌های داخلی"
    )
}

enum class PhenomenonTopicId(
    val storageId: String,
    val categoryId: PhenomenonCategoryId,
    val orderIndex: Int
) {
    COMPRESSOR_SURGE("phenom_surge", PhenomenonCategoryId.COMPRESSOR_INSTABILITIES, 1),
    COMPRESSOR_STALL("phenom_stall", PhenomenonCategoryId.COMPRESSOR_INSTABILITIES, 2),
    SURGE_MARGIN("phenom_surge_margin", PhenomenonCategoryId.COMPRESSOR_PERFORMANCE, 3),
    DEW_POINT("phenom_dew_point", PhenomenonCategoryId.THERMAL_CONDENSATION, 4),
    COOLING_TIME("phenom_cooling_time", PhenomenonCategoryId.SHUTDOWN_COOLING, 5),
    COOLDOWN("phenom_cooldown", PhenomenonCategoryId.SHUTDOWN_COOLING, 6),
    ROTOR_BOW("phenom_rotor_bow", PhenomenonCategoryId.ROTOR_MECHANICS, 7)
}

@Immutable
data class PhenomenonQuizQuestion(
    val id: String,
    val promptFa: String,
    val optionsFa: List<String>,
    val correctIndex: Int,
    val explanationFa: String
)

@Immutable
data class PhenomenonComparisonRow(
    val aspectFa: String,
    val leftLabelFa: String,
    val leftValueFa: String,
    val rightLabelFa: String,
    val rightValueFa: String
)

@Immutable
data class PhenomenonTopic(
    val id: PhenomenonTopicId,
    val titleFa: String,
    val titleEn: String,
    val shortSummaryFa: String,
    val durationMinutes: Int,
    val scopeBadgeFa: String,
    val simpleDefinitionFa: String,
    val technicalExplanationFa: String,
    val physicalMechanismFa: String,
    val causesFa: List<String>,
    val stepByStepFa: List<String>,
    val effectsOnPerformanceFa: List<String>,
    val operatorSymptomsFa: List<String>,
    val instrumentationFa: List<String>,
    val preventionAndOperationFa: List<String>,
    val sgt600RelationFa: String,
    val realWorldExampleFa: String,
    val operatorKeyTakeawaysFa: List<String>,
    val comparisonTitleFa: String? = null,
    val comparisonRows: List<PhenomenonComparisonRow> = emptyList(),
    val quizQuestions: List<PhenomenonQuizQuestion>,
    val relatedComponentId: TurbineComponentId? = null,
    val referencesFa: List<String>,
    val nextTopicId: PhenomenonTopicId?
)
