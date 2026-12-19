package com.example.data.content

import com.example.domain.model.ContentPackage
import com.example.domain.model.QuizCategory
import com.example.domain.model.TurbineModelSpec
import com.example.domain.model.TurbineSpecItem

object TurbineModelsContent {
    val models: List<TurbineModelSpec> = listOf(
        TurbineModelSpec(
            id = "sgt600",
            nameFa = "توربین گازی صنعتی زیمنس SGT-600",
            nameEn = "Siemens SGT-600 Industrial Gas Turbine",
            manufacturer = "Siemens Energy",
            categoryFa = "دومحوره صنعتی (Twin-Shaft)",
            architectureFa = "کمپرسور محوری ۱۰ مرحله‌ای • محفظه احتراق حلقوی DLE • توربین کمپرسور ۲ مرحله‌ای • توربین قدرت آزاد ۲ مرحله‌ای",
            statusBadgeFa = "مدل محوری فعال (نسخه پایه)",
            isFeaturedAvailable = true,
            isPremiumFuture = false,
            summaryFa = "توربین گازی SGT-600 یکی از پرکاربردترین توربین‌های صنعتی در رده توان متوسط (حدود ۲۵ مگاوات) برای نیروگاه‌های تولید همزمان (CHP) و درایو مکانیکی کمپرسورها در خطوط انتقال گاز است. ساختار دومحوره آن باعث انعطاف‌پذیری بالا در تغییر دور و بار می‌شود.",
            sourceCitationFa = "منبع اطلاعات عمومی: برگه مشخصات عمومی Siemens Energy (Product Sheet). پارامترهایی که در مستندات عمومی منتشر نشده‌اند با عبارت «ناموجود در منبع عمومی» مشخص شده‌اند.",
            specs = listOf(
                TurbineSpecItem("توان خروجی (تولید برق)", "Power Output (Power Gen)", "≈ 24.7 MW (ISO)", true, "مستندات عمومی Siemens Energy"),
                TurbineSpecItem("توان مکانیکی (درایو)", "Mechanical Drive Output", "≈ 24.5–25 MW کلاس", true, "شرایط مرجع ISO"),
                TurbineSpecItem("راندمان سیکل ساده", "Simple Cycle Efficiency", "≈ 34.2 %", true, "بر اساس شرایط ISO"),
                TurbineSpecItem("نسبت فشار کمپرسور", "Pressure Ratio", "≈ 14 : 1", true, "کمپرسور محوری ۱۰ مرحله‌ای"),
                TurbineSpecItem("دمای گاز خروجی اگزوز", "Exhaust Temperature", "≈ 543 °C", true, "مناسب بازیابی حرارت HRSG"),
                TurbineSpecItem("سرعت نامی توربین قدرت", "Power Turbine Speed", "≈ 7,700 rpm", true, "کوپل مستقیم به کمپرسور گاز یا گیربکس"),
                TurbineSpecItem("نوع محفظه احتراق", "Combustion System", "Annular DLE (سوزش خشک کم‌آلاینده)", true, "سوخت دوگانه گاز / مایع"),
                TurbineSpecItem("فاصله بازرسی و تنظیم دقیق روغن", "Exact Lube Setpoints / Trip Limits", "ناموجود در منبع عمومی", false, "نیاز به دفترچه بهره‌برداری رسمی سازنده"),
                TurbineSpecItem("لقی دقیق پره‌ها و یاتاقان‌ها", "Exact Clearances & Tolerances", "ناموجود در منبع عمومی", false, "نیاز به مستندات تعمیرات رسمی OEM")
            ),
            operatingPrinciplesFa = listOf(
                "هوای محیط پس از فیلتراسیون وارد بخش ورودی شده و در کمپرسور محوری ۱۰ مرحله‌ای تا نسبت فشار حدود ۱۴ به ۱ فشرده می‌شود.",
                "هوای پرفشار وارد محفظه احتراق حلقوی شده و با سوخت (گاز طبیعی یا سوخت مایع) مخلوط و در دمای بالا محترق می‌گردد.",
                "گازهای داغ ابتدا از ۲ مرحله توربین مولد گاز (Compressor Turbine) عبور می‌کنند تا توان لازم برای چرخش کمپرسور را تأمین نمایند.",
                "سپس گازها در ۲ مرحله توربین قدرت آزاد (Power Turbine) منبسط شده و توان مکانیکی خروجی را روی شفت جداگانه تولید می‌کنند."
            ),
            mainComponentsFa = listOf(
                "سیستم ورودی هوا، فیلترها و صداخفه‌کن",
                "کمپرسور محوری ۱۰ مرحله‌ای با پره‌های راهنمای ورودی متغیر (IGV)",
                "محفظه احتراق حلقوی با مشعل‌های کم‌آلاینده (DLE)",
                "توربین کمپرسور (۲ مرحله) و توربین قدرت (۲ مرحله)",
                "یاتاقان‌های ژورنال و کف‌گرد (Thrust) محور مولد گاز و قدرت",
                "دیفیوزر اگزوز و سامانه خنک‌کاری هوای داخلی"
            ),
            auxiliaryNotesFa = listOf(
                "سامانه روغن‌کاری مشترک برای تأمین روغن خنک و فیلترشده یاتاقان‌ها و گیربکس‌ها در برخی پیکربندی‌ها.",
                "سامانه کنترل و سوخت ممکن است بسته به کاربرد (نیروگاهی یا ایستگاه تقویت فشار گاز) متفاوت پیکربندی شود."
            ),
            maintenanceOverviewFa = listOf(
                "پایش مستمر دمای اگزوز، ارتعاش یاتاقان‌ها، افت فشار فیلتر هوا و کیفیت روغن (Oil Analysis).",
                "شست‌وشوی دوره‌ای کمپرسور (Online / Offline Washing) برای جلوگیری از افت راندمان ناشی از رسوب.",
                "برنامه‌های بازرسی دوره‌ای بورسکوپی (Borescope Inspection) و اورهال طبق ساعات معادل کارکرد (EOH) سازنده."
            ),
            troubleshootingHighlightsFa = listOf(
                "افزایش دمای یاتاقان‌ها یا کاهش فشار روغن‌کاری.",
                "انحراف و پخش غیرعادی دمای اگزوز (Exhaust Temperature Spread).",
                "افت فشار تخلیه کمپرسور ناشی از آلودگی پره‌ها (Fouling).",
                "تغییرات سطح ارتعاش در فرکانس چرخش روتور."
            ),
            glossaryTerms = listOf(
                "DLE" to "Dry Low Emissions — فناوری کاهش اکسیدهای نیتروژن (NOx) بدون تزریق آب",
                "IGV" to "Inlet Guide Vanes — پره‌های راهنمای ورودی برای تنظیم دبی هوا",
                "EOH" to "Equivalent Operating Hours — ساعات معادل کارکرد برای برنامه‌ریزی تعمیرات",
                "Twin-Shaft" to "طراحی دومحوره با استقلال سرعت توربین قدرت از مولد گاز"
            ),
            relatedLessonIds = listOf("l_beg_1", "l_pro_1", "l_pro_3", "l_pro_6"),
            relatedQuizCategory = QuizCategory.FUNDAMENTALS
        ),
        TurbineModelSpec(
            id = "sgt700",
            nameFa = "توربین گازی زیمنس SGT-700",
            nameEn = "Siemens SGT-700",
            manufacturer = "Siemens Energy",
            categoryFa = "دومحوره صنعتی • بسته آتی",
            architectureFa = "آماده اضافه‌شدن به معماری ماژولار آکادمی",
            statusBadgeFa = "بسته آموزشی آتی",
            isFeaturedAvailable = false,
            isPremiumFuture = true,
            summaryFa = "در معماری ماژولار آکادمی، ساختار کامل دروس، مدل سه‌بعدی و بانک سوالات برای SGT-700 پیش‌بینی شده است. برای جلوگیری از ارائه اطلاعات تاییدنشده، مشخصات عددی تا زمان الحاق بسته رسمی درج نشده‌اند.",
            sourceCitationFa = "بسته اطلاعات تاییدشده هنوز الحاق نشده است (آماده توسعه ماژولار).",
            specs = listOf(
                TurbineSpecItem("وضعیت بسته آموزشی", "Package Status", "در صف انتشار ماژول‌های آتی", false),
                TurbineSpecItem("مشخصات فنی تاییدشده", "Verified Specs", "ناموجود در نسخه فعلی", false)
            ),
            operatingPrinciplesFa = listOf("مبانی چرخه برایتون مشابه خانواده توربین‌های صنعتی دومحوره است."),
            mainComponentsFa = listOf("کمپرسور محوری", "محفظه احتراق حلقوی", "بخش توربین مولد گاز و قدرت"),
            auxiliaryNotesFa = listOf("پیکربندی سیستم‌های جانبی وابسته به قرارداد و کاربرد سایت است."),
            maintenanceOverviewFa = listOf("این بخش در بسته اختصاصی SGT-700 تکمیل خواهد شد."),
            troubleshootingHighlightsFa = listOf("سناریوهای اختصاصی در نسخه آتی اضافه می‌شوند."),
            glossaryTerms = listOf("CHP" to "Combined Heat and Power — تولید همزمان برق و حرارت"),
            relatedLessonIds = listOf("l_pro_1"),
            relatedQuizCategory = null
        ),
        TurbineModelSpec(
            id = "sgt800",
            nameFa = "توربین گازی زیمنس SGT-800",
            nameEn = "Siemens SGT-800",
            manufacturer = "Siemens Energy",
            categoryFa = "تک‌محوره نیروگاهی • بسته آتی",
            architectureFa = "آماده اضافه‌شدن به معماری ماژولار آکادمی",
            statusBadgeFa = "بسته آموزشی آتی",
            isFeaturedAvailable = false,
            isPremiumFuture = true,
            summaryFa = "توربین صنعتی تک‌محوره متمرکز بر تولید برق و نیروگاه‌های سیکل ترکیبی که در فاز بعدی به عنوان بسته تخصصی افزوده می‌شود.",
            sourceCitationFa = "بسته اطلاعات تاییدشده هنوز الحاق نشده است.",
            specs = listOf(
                TurbineSpecItem("وضعیت بسته آموزشی", "Package Status", "آماده معماری افزونه", false),
                TurbineSpecItem("مشخصات فنی تاییدشده", "Verified Specs", "ناموجود در نسخه فعلی", false)
            ),
            operatingPrinciplesFa = listOf("ساختار تک‌محوره مناسب سنکرون‌شدن پایدار با شبکه برق."),
            mainComponentsFa = listOf("کمپرسور محوری", "محفظه احتراق حلقوی", "بخش توربین"),
            auxiliaryNotesFa = listOf("جزئیات دقیق پس از افزودن مستندات مرجع بارگذاری می‌شود."),
            maintenanceOverviewFa = listOf("در بسته آتی منتشر می‌شود."),
            troubleshootingHighlightsFa = listOf("در بسته آتی منتشر می‌شود."),
            glossaryTerms = listOf("Single-Shaft" to "طراحی تک‌محوره با اتصال مستقیم کمپرسور و توربین به یک شفت"),
            relatedLessonIds = listOf("l_beg_2"),
            relatedQuizCategory = null
        ),
        TurbineModelSpec(
            id = "ge_frame5",
            nameFa = "توربین گازی GE Frame 5",
            nameEn = "GE Frame 5 (MS5002 / MS5001)",
            manufacturer = "GE Vernova",
            categoryFa = "صنعتی سنگین • بسته آتی",
            architectureFa = "آماده اضافه‌شدن به معماری ماژولار آکادمی",
            statusBadgeFa = "بسته آموزشی آتی",
            isFeaturedAvailable = false,
            isPremiumFuture = true,
            summaryFa = "خانواده کلاسیک توربین‌های سنگین‌وظیفه صنعتی با محفظه‌های احتراق چندلوله‌ای (Can-Annular). در نسخه بعدی با جزئیات آموزشی مستقل ارائه می‌شود.",
            sourceCitationFa = "بسته اطلاعات تاییدشده هنوز الحاق نشده است.",
            specs = listOf(
                TurbineSpecItem("وضعیت بسته آموزشی", "Package Status", "معماری آماده", false),
                TurbineSpecItem("مشخصات فنی تاییدشده", "Verified Specs", "ناموجود در نسخه فعلی", false)
            ),
            operatingPrinciplesFa = listOf("چرخه باز برایتون با کاربرد گسترده در صنعت نفت و گاز."),
            mainComponentsFa = listOf("کمپرسور محوری", "محفظه‌های احتراق Can-Annular", "توربین فشار بالا و پایین"),
            auxiliaryNotesFa = listOf("جزئیات بسته اختصاصی پس از بررسی اسناد مرجع اضافه خواهد شد."),
            maintenanceOverviewFa = listOf("در بسته آتی منتشر می‌شود."),
            troubleshootingHighlightsFa = listOf("در بسته آتی منتشر می‌شود."),
            glossaryTerms = listOf("Can-Annular" to "آرایش چند استوانه احتراق در پیرامون یک بدنه حلقوی"),
            relatedLessonIds = listOf("l_beg_4"),
            relatedQuizCategory = null
        ),
        TurbineModelSpec(
            id = "ge_frame6",
            nameFa = "توربین گازی GE Frame 6",
            nameEn = "GE Frame 6 (6B / 6F)",
            manufacturer = "GE Vernova",
            categoryFa = "صنعتی سنگین • بسته آتی",
            architectureFa = "آماده اضافه‌شدن به معماری ماژولار آکادمی",
            statusBadgeFa = "بسته آموزشی آتی",
            isFeaturedAvailable = false,
            isPremiumFuture = true,
            summaryFa = "بسته تخصصی آتی برای آموزش معماری توربین‌های کلاس ۶ در نیروگاه‌های تولید برق و صنایع پالایشگاهی.",
            sourceCitationFa = "بسته اطلاعات تاییدشده هنوز الحاق نشده است.",
            specs = listOf(
                TurbineSpecItem("وضعیت بسته آموزشی", "Package Status", "معماری آماده", false),
                TurbineSpecItem("مشخصات فنی تاییدشده", "Verified Specs", "ناموجود در نسخه فعلی", false)
            ),
            operatingPrinciplesFa = listOf("اصول پایه مشابه چرخه برایتون صنعتی."),
            mainComponentsFa = listOf("کمپرسور چندمرحله‌ای", "سیستم احتراق", "توربین چندمرحله‌ای"),
            auxiliaryNotesFa = listOf("در بسته آتی منتشر می‌شود."),
            maintenanceOverviewFa = listOf("در بسته آتی منتشر می‌شود."),
            troubleshootingHighlightsFa = listOf("در بسته آتی منتشر می‌شود."),
            glossaryTerms = listOf("HRSG" to "Heat Recovery Steam Generator — بویلر بازیاب حرارت"),
            relatedLessonIds = listOf("l_beg_2"),
            relatedQuizCategory = null
        )
    )

    val contentPackages: List<ContentPackage> = listOf(
        ContentPackage(
            id = "pkg_core",
            titleFa = "بسته پایه آکادمی و SGT-600",
            subtitleFa = "شامل ۱۴ درس مقدماتی و تخصصی، مدل سه‌بعدی تعاملی، ۵ سیستم جانبی، ۷ سناریوی عیب‌یابی، شبیه‌ساز و ۳۶ سوال آزمون.",
            statusFa = "فعال و کاملاً آفلاین",
            isIncludedOffline = true,
            isEntitlementReadyFuture = false,
            estimatedSizeMb = "≈ 15 MB"
        ),
        ContentPackage(
            id = "pkg_sgt700",
            titleFa = "بسته تخصصی Siemens SGT-700",
            subtitleFa = "معماری آماده برای الحاق مدل سه‌بعدی دقیق، مقایسه مهندسی و سناریوهای تعمیراتی.",
            statusFa = "آماده اتصال به کافه‌بازار (آتی)",
            isIncludedOffline = false,
            isEntitlementReadyFuture = true,
            estimatedSizeMb = "تعیین نشده"
        ),
        ContentPackage(
            id = "pkg_sgt800",
            titleFa = "بسته تخصصی Siemens SGT-800",
            subtitleFa = "معماری آماده برای آموزش توربین‌های تک‌محوره نیروگاهی.",
            statusFa = "آماده اتصال به کافه‌بازار (آتی)",
            isIncludedOffline = false,
            isEntitlementReadyFuture = true,
            estimatedSizeMb = "تعیین نشده"
        ),
        ContentPackage(
            id = "pkg_adv_sim",
            titleFa = "ماژول پیشرفته عیب‌یابی و شبیه‌ساز",
            subtitleFa = "معماری آماده برای افزودن سناریوهای پیشرفته آنالیز ارتعاش و شبیه‌سازی گذرا.",
            statusFa = "آماده اتصال به کافه‌بازار (آتی)",
            isIncludedOffline = false,
            isEntitlementReadyFuture = true,
            estimatedSizeMb = "تعیین نشده"
        )
    )
}
