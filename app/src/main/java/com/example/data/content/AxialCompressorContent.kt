package com.example.data.content

import androidx.compose.runtime.Immutable

@Immutable
data class CompressorSectionItem(
    val number: Int,
    val titleFa: String,
    val titleEn: String,
    val bodyFa: String,
    val bulletPointsFa: List<String> = emptyList()
)

enum class BladeAnswerType { ROTOR, STATOR }

@Immutable
data class BladeIdentificationPrompt(
    val id: String,
    val promptFa: String,
    val hintFa: String,
    val correctType: BladeAnswerType,
    val explanationFa: String
)

@Immutable
data class CompressorQuizQuestion(
    val id: String,
    val promptFa: String,
    val optionsFa: List<String>,
    val correctIndex: Int,
    val explanationFa: String
)

object AxialCompressorContent {
    val verifiedOverviewFactsFa: List<String> = listOf(
        "کمپرسور توربین گازی SGT-600 دارای ۱۰ مرحله محوری (10 Axial Compressor Stages) است.",
        "کمپرسور توسط شفت مولد گاز (Gas Generator Shaft) به حرکت درمی‌آید.",
        "ردیف‌های پره‌های متحرک (Rotor) و ثابت (Stator) به‌صورت متناوب و هماهنگ هوای ورودی را مرحله‌به‌مرحله فشرده می‌کنند.",
        "دو مرحله نخست دارای آرایش پره‌های راهنمای متغیر (Variable Guide Vanes) هستند، بسته به پیکربندی قابل اعمال SGT-600."
    )

    val rotorBladePointsFa: List<String> = listOf(
        "نصب‌شده بر روی روتور دوار کمپرسور (Rotating Compressor Rotor).",
        "همراه با شفت کمپرسور دوران می‌کنند (Rotate with the shaft).",
        "انرژی مکانیکی را به جریان هوا منتقل می‌کنند (Transfer mechanical energy).",
        "انرژی کل و سرعت مطلق جریان هوا را افزایش می‌دهند (Increase air energy & velocity)."
    )

    val statorVanePointsFa: List<String> = listOf(
        "ثابت روی پوسته کمپرسور یا حلقه استاتور (Fixed to compressor casing).",
        "همراه با شفت دوران نمی‌کنند (Stationary / non-rotating).",
        "جریان هوا را هدایت مجدد و واگرا می‌کنند (Redirect & diffuse airflow).",
        "بخشی از سرعت هوا را به فشار استاتیک تبدیل می‌کنند (Velocity → Static Pressure).",
        "جریان هوا را برای ورود صحیح به مرحله بعدی روتور آماده می‌کنند."
    )

    val educationalSubsections: List<CompressorSectionItem> = listOf(
        CompressorSectionItem(
            number = 1,
            titleFa = "وظیفه کمپرسور",
            titleEn = "Compressor Function",
            bodyFa = "وظیفه اصلی کمپرسور محوری (Axial Compressor) تأمین هوای پرفشار و پیوسته برای محفظه احتراق (Combustion Chamber) و بخشی از هوای خنک‌کاری و آب‌بندی توربین است. کیفیت تراکم هوا مستقیماً راندمان چرخه برایتون (Brayton Cycle) و توان خروجی را تعیین می‌کند.",
            bulletPointsFa = listOf(
                "افزایش فشار هوا پیش از احتراق برای دستیابی به نسبت فشار طراحی.",
                "مصرف حدود ۵۵ تا ۶۵ درصد توان مکانیکی تولیدشده در توربین مولد گاز.",
                "تأمین جریان یکنواخت و پایدار برای پایداری شعله."
            )
        ),
        CompressorSectionItem(
            number = 2,
            titleFa = "ساختمان کمپرسور محوری",
            titleEn = "Axial Compressor Construction",
            bodyFa = "کمپرسور محوری از یک مجموعه دوار مرکزی (Rotor Assembly) و یک پوسته ثابت دوتکه (Split Casing) تشکیل شده است که در طول محور، سطح مقطع عبور جریان هوا (Annulus Area) به‌تدریج کوچک‌تر می‌شود تا با افزایش چگالی هوا تطابق یابد.",
            bulletPointsFa = listOf(
                "شفت و دیسک‌های روتور (Shaft & Rotor Discs) حامل پره‌های متحرک.",
                "پوسته استاتور (Stator Casing) حامل ردیف‌های پره‌های ثابت.",
                "پره‌های راهنمای ورودی و مراحل ابتدایی (Inlet / Variable Guide Vanes).",
                "آب‌بندهای هزارتویی (Labyrinth Seals) و شیرهای تخلیه هوا (Bleed Valves)."
            )
        ),
        CompressorSectionItem(
            number = 3,
            titleFa = "تفاوت Rotor و Stator",
            titleEn = "Rotor vs. Stator Difference",
            bodyFa = "هر مرحله فشرده‌سازی (Stage) در کمپرسور محوری از یک ردیف پره متحرک (Rotor) و یک ردیف پره ثابت (Stator) پشت سر هم تشکیل شده است. این دو ردیف نقش مکمل یکدیگر را ایفا می‌کنند.",
            bulletPointsFa = listOf(
                "Rotor: انرژی مکانیکی شفت را دریافت و به انرژی جنبشی و فشاری هوا تبدیل می‌کند.",
                "Stator: بدون انجام کار مکانیکی، مسیر واگرا می‌سازد تا سرعت به فشار استاتیک تبدیل شود.",
                "ترتیب در هر مرحله: ابتدا Rotor، سپس Stator (پس از IGV در ورودی)."
            )
        ),
        CompressorSectionItem(
            number = 4,
            titleFa = "نحوه افزایش فشار هوا",
            titleEn = "How Air Pressure Increases",
            bodyFa = "افزایش فشار در کمپرسور محوری به‌صورت پلکانی و تدریجی (Progressive Compression) انجام می‌شود. در هر مرحله، نسبت فشار اندکی (معمولاً کوچک‌تر از ۱.۳ تا ۱.۴) ایجاد می‌شود، اما ترکیب متوالی ۱۰ مرحله باعث دستیابی به نسبت فشار بالا (حدود ۱۴:۱ در اطلاعات عمومی SGT-600) می‌گردد.",
            bulletPointsFa = listOf(
                "کاهش تدریجی ارتفاع پره‌ها از مرحله اول تا مرحله آخر برای جبران افزایش چگالی هوا.",
                "افزایش همزمان دمای هوا (Compressor Discharge Temperature) به‌دلیل کار تراکم.",
                "بازگشت زاویه جریان به راستای محوری در خروجی استاتور برای ورود بهینه به مرحله بعد."
            )
        ),
        CompressorSectionItem(
            number = 5,
            titleFa = "مراحل فشرده‌سازی در SGT-600",
            titleEn = "Compression Stages in SGT-600",
            bodyFa = "بر اساس مستندات عمومی زیمنس انرژی (Siemens Energy)، توربین گازی صنعتی SGT-600 دارای ۱۰ مرحله کمپرسور محوری (10 Axial Stages) است که روی شفت مولد گاز (Gas Generator Shaft) قرار دارند و توسط توربین کمپرسور ۲ مرحله‌ای به حرکت درمی‌آیند.",
            bulletPointsFa = listOf(
                "مراحل ورودی (Front Stages): دارای ارتفاع پره بلندتر برای دریافت حجم زیاد هوای محیط.",
                "مراحل میانی (Mid Stages): تداوم افزایش فشار و کاهش ارتفاع کانال جریان.",
                "مراحل انتهایی (Rear Stages): پره‌های کوتاه‌تر و هوای متراکم و داغ آماده ورود به دیفیوزر احتراق."
            )
        ),
        CompressorSectionItem(
            number = 6,
            titleFa = "پره‌های راهنمای متغیر (Variable Guide Vanes)",
            titleEn = "Variable Guide Vanes (VGV / IGV)",
            bodyFa = "در پیکربندی‌های قابل اعمال توربین SGT-600، دو مرحله نخست از آرایش پره‌های راهنمای متغیر (Variable Guide Vanes) بهره می‌برند. تغییر زاویه این پره‌ها زاویه برخورد جریان هوا (Angle of Attack) و دبی حجمی ورودی را متناسب با سرعت و بار تنظیم می‌کند.",
            bulletPointsFa = listOf(
                "بهبود پایداری کمپرسور در هنگام راه‌اندازی (Startup) و بار جزئی (Part Load).",
                "جلوگیری از جداشدگی جریان و بروز استال چرخشی (Rotating Stall) یا سرج (Surge).",
                "کنترل دقیق دبی هوا برای تطابق با دمای احتراق و کنترل آلاینده‌ها (DLE)."
            )
        ),
        CompressorSectionItem(
            number = 7,
            titleFa = "مشکلات و عیب‌های رایج کمپرسور",
            titleEn = "Common Compressor Faults",
            bodyFa = "سلامت کمپرسور تأثیر مستقیمی بر توان، راندمان و ایمنی توربین گازی دارد. پایش روند پارامترهایی نظیر نسبت فشار، دمای تخلیه و افت فشار فیلتر هوا کلید تشخیص زودهنگام است.",
            bulletPointsFa = listOf(
                "آلودگی و رسوب روی پره‌ها (Fouling): افت راندمان، کاهش توان و افزایش دمای اگزوز.",
                "سایش و فرسایش لبه پره‌ها (Erosion) و آسیب ناشی از جسم خارجی (FOD).",
                "استال و سرج کمپرسور (Stall & Surge): ناپایداری آیرودینامیکی و تنش شدید مکانیکی.",
                "خوردگی (Corrosion) در محیط‌های مرطوب یا ساحلی و افزایش لقی نوک پره (Tip Clearance)."
            )
        )
    )

    val bladeIdentificationPrompts: List<BladeIdentificationPrompt> = listOf(
        BladeIdentificationPrompt(
            id = "bi_1",
            promptFa = "ردیف پره‌ای که روی دیسک متصل به شفت دوار قرار دارد و با چرخش خود انرژی مکانیکی را به هوا منتقل می‌کند کدام نوع پره است؟",
            hintFa = "در تصویر مرجع، این ردیف با رنگ آبی مشخص شده است.",
            correctType = BladeAnswerType.ROTOR,
            explanationFa = "پره‌های متحرک (Rotor Blades) روی شفت دوار نصب می‌شوند، انرژی مکانیکی را به جریان هوا می‌دهند و سرعت و انرژی کل هوا را بالا می‌برند."
        ),
        BladeIdentificationPrompt(
            id = "bi_2",
            promptFa = "ردیف پره‌ای که روی پوسته کمپرسور ثابت شده و سرعت هوا را به فشار استاتیک تبدیل می‌کند کدام است؟",
            hintFa = "در تصویر مرجع، این ردیف با رنگ نارنجی/طلایی نمایش داده شده است.",
            correctType = BladeAnswerType.STATOR,
            explanationFa = "پره‌های ثابت (Stator Vanes) بدون دوران هستند، جریان هوا را هدایت مجدد و واگرا (Diffuse) می‌کنند و بخشی از سرعت را به فشار استاتیک تبدیل می‌نمایند."
        ),
        BladeIdentificationPrompt(
            id = "bi_3",
            promptFa = "کدام ردیف پره، زاویه خروج هوا را اصلاح می‌کند تا هوا به‌شکل بهینه وارد مرحله بعدی چرخان شود؟",
            hintFa = "این ردیف بلافاصله پس از ردیف دوار قرار می‌گیرد.",
            correctType = BladeAnswerType.STATOR,
            explanationFa = "پره‌های ثابت (Stator Vanes) جریان چرخشی خروجی از روتور را اصلاح و برای برخورد صحیح با ردیف بعدی Rotor آماده می‌سازند."
        )
    )

    val compressorQuiz: List<CompressorQuizQuestion> = listOf(
        CompressorQuizQuestion(
            id = "cq_1",
            promptFa = "توربین گازی صنعتی Siemens SGT-600 دارای چند مرحله کمپرسور محوری (Axial Compressor Stages) است؟",
            optionsFa = listOf("۶ مرحله", "۸ مرحله", "۱۰ مرحله", "۱۵ مرحله"),
            correctIndex = 2,
            explanationFa = "مطابق مستندات عمومی Siemens Energy، کمپرسور محوری توربین SGT-600 از ۱۰ مرحله فشرده‌سازی تشکیل شده است."
        ),
        CompressorQuizQuestion(
            id = "cq_2",
            promptFa = "وظیفه اصلی پره‌های متحرک (Rotor Blades) در هر مرحله کمپرسور چیست؟",
            optionsFa = listOf(
                "کاهش سرعت هوا بدون افزودن انرژی",
                "انتقال انرژی مکانیکی شفت به هوا و افزایش سرعت و انرژی آن",
                "ثابت نگه‌داشتن پوسته کمپرسور",
                "تزریق مستقیم سوخت به هوا"
            ),
            correctIndex = 1,
            explanationFa = "پره‌های متحرک (Rotor) با چرخش همراه شفت مولد گاز روی سیال کار انجام می‌دهند و انرژی کل و سرعت هوا را افزایش می‌دهند."
        ),
        CompressorQuizQuestion(
            id = "cq_3",
            promptFa = "کدام گزینه عملکرد صحیح پره‌های ثابت (Stator Vanes) را توصیف می‌کند؟",
            optionsFa = listOf(
                "با سرعتی بالاتر از شفت دوران می‌کنند",
                "انرژی سوخت را به برق تبدیل می‌کنند",
                "جریان را هدایت مجدد و واگرا کرده و سرعت را به فشار استاتیک تبدیل می‌کنند",
                "دمای گاز خروجی را از طریق احتراق بالا می‌برند"
            ),
            correctIndex = 2,
            explanationFa = "پره‌های ثابت (Stator) با ایجاد مجرای واگرا (Diffuser)، سرعت هوا را کاهش و فشار استاتیک را افزایش می‌دهند."
        ),
        CompressorQuizQuestion(
            id = "cq_4",
            promptFa = "چرا از پره‌های راهنمای متغیر (Variable Guide Vanes) در دو مرحله نخست کمپرسور استفاده می‌شود؟",
            optionsFa = listOf(
                "برای کاهش تعداد مراحل توربین قدرت",
                "برای تنظیم زاویه جریان و دبی هوا در استارت و بار جزئی و پیشگیری از استال و سرج",
                "برای افزایش دمای روغن یاتاقان‌ها",
                "برای حذف نیاز به فیلتر هوای ورودی"
            ),
            correctIndex = 1,
            explanationFa = "تغییر زاویه پره‌های راهنمای متغیر (VGV) باعث تطابق زاویه برخورد هوا با دور کمپرسور در شرایط بار جزئی و راه‌اندازی می‌شود."
        ),
        CompressorQuizQuestion(
            id = "cq_5",
            promptFa = "آلودگی و رسوب روی پره‌های کمپرسور (Compressor Fouling) معمولاً چه نتیجه‌ای دارد؟",
            optionsFa = listOf(
                "افزایش نسبت فشار و افزایش راندمان",
                "افت دبی و نسبت فشار هوا، کاهش توان خروجی و افزایش نسبی دمای اگزوز",
                "توقف کامل نیاز به هوای خنک‌کاری",
                "کاهش لقی یاتاقان‌های کف‌گرد"
            ),
            correctIndex = 1,
            explanationFa = "رسوب روی پروفیل ایرفویلی پره‌ها باعث افت عملکرد آیرودینامیکی، کاهش نسبت فشار و کاهش توان اصلاح‌شده توربین می‌شود."
        ),
        CompressorQuizQuestion(
            id = "cq_6",
            promptFa = "چرا ارتفاع پره‌های کمپرسور محوری از ورودی (Air Inlet) به سمت خروجی (Compressed Air Outlet) کمتر می‌شود؟",
            optionsFa = listOf(
                "به‌دلیل افزایش چگالی و کاهش حجم مخصوص هوا هنگام فشرده‌سازی",
                "برای کاهش وزن پوسته اگزوز",
                "چون هوا در کمپرسور منبسط می‌شود",
                "به‌دلیل وجود مشعل‌های سوخت در انتهای کمپرسور"
            ),
            correctIndex = 0,
            explanationFa = "با افزایش فشار هوا در هر مرحله، حجم مخصوص آن کاهش می‌یابد؛ بنابراین سطح مقطع عبور جریان باید کوچک‌تر شود."
        )
    )
}
