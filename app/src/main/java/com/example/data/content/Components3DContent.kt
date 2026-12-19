package com.example.data.content

import com.example.domain.model.TurbineComponent3D
import com.example.domain.model.TurbineComponentId

object Components3DContent {
    val all: List<TurbineComponent3D> = listOf(
        TurbineComponent3D(
            id = TurbineComponentId.AIR_INTAKE,
            primaryFunctionFa = "هدایت یکنواخت، آرام و تمیز هوای محیط به دهانه ورودی کمپرسور با کمترین افت فشار.",
            operatingPrincipleFa = "شکل زنگوله‌ای (Bellmouth) باعث افزایش یکنواخت سرعت هوا و کاهش تلاطم پیش از برخورد با ردیف اول پره‌های کمپرسور می‌شود.",
            constructionPartsFa = listOf("فیلترها و جداکننده رطوبت", "صداخفه‌کن (Silencer)", "مجرای زنگوله‌ای ورودی", "مخروط دماغه (Spinner Cone)", "استرات‌های راهنما"),
            technicalParametersFa = listOf(
                "نوع جریان" to "محوری آرام (Low Turbulence)",
                "پارامتر کلیدی پایش" to "افت فشار دیفرانسیلی فیلتر هوا (ΔP)",
                "دمای ورودی مرجع ISO" to "15 °C (شرایط استاندارد)"
            ),
            commonProblemsFa = listOf("گرفتگی فیلترها و افت فشار بیش از حد", "یخ‌زدگی ورودی در هوای سرد و مرطوب", "ورود ذرات خارجی (FOD)"),
            inspectionConsiderationsFa = listOf("بازرسی آب‌بندی اتاق فیلتر", "بررسی تمیزی توری محافظ و مخروط ورودی", "کنترل سیستم ضدیخ در فصل سرد"),
            relatedLessonIds = listOf("l_beg_1", "l_beg_3"),
            stageTagFa = "ورود هوا (Air Inlet)",
            anchorX = -3.4f, anchorY = 1.2f, anchorZ = 0.2f
        ),
        TurbineComponent3D(
            id = TurbineComponentId.COMPRESSOR,
            primaryFunctionFa = "افزایش فشار هوای ورودی پیش از ورود به محفظه احتراق جهت دستیابی به راندمان مناسب چرخه برایتون.",
            operatingPrincipleFa = "از چند مرحله متوالی پره‌های دوار (روتور) و ثابت (استاتور) تشکیل شده که انرژی مکانیکی را به انرژی فشاری و حرارتی هوا تبدیل می‌کند.",
            constructionPartsFa = listOf("پوسته دو نیمه (Split Casing)", "فلنج‌های اتصال", "پره‌های راهنمای ورودی متغیر (IGV)", "شیرهای تخلیه هوا (Bleed Valves)"),
            technicalParametersFa = listOf(
                "نسبت فشار مرجع SGT-600" to "≈ 14 : 1 (اطلاعات عمومی)",
                "تعداد مراحل SGT-600" to "۱۰ مرحله محوری",
                "مصرف توان کمپرسور" to "حدود ۵۵ تا ۶۵٪ کل توان توربین"
            ),
            commonProblemsFa = listOf("آلودگی و رسوب روی پره‌ها (Fouling)", "سایش لبه پره‌ها (Erosion)", "سرج یا استال آیرودینامیکی"),
            inspectionConsiderationsFa = listOf("پایش مداوم نسبت فشار و دمای تخلیه", "اجرای شست‌وشوی دوره‌ای طبق دستورالعمل سازنده", "بررسی بورسکوپی پره‌های اولیه"),
            relatedLessonIds = listOf("l_beg_3", "l_pro_1"),
            stageTagFa = "کمپرسور (Compressor)",
            anchorX = -1.7f, anchorY = 1.15f, anchorZ = 0.3f
        ),
        TurbineComponent3D(
            id = TurbineComponentId.COMPRESSOR_ROTOR,
            primaryFunctionFa = "انتقال انرژی مکانیکی شفت به جریان هوا و ایجاد افزایش فشار و سرعت در هر مرحله.",
            operatingPrincipleFa = "چرخش دیسک‌ها و پره‌های ایرفویلی باعث انجام کار روی سیال و افزایش آنتالپی کل هوا می‌شود.",
            constructionPartsFa = listOf("شفت مرکزی", "دیسک‌های فشرده‌ساز", "پره‌های دوار ایرفویلی", "ریشه‌های اتصال دم‌چلچله‌ای یا درخت‌کاجی"),
            technicalParametersFa = listOf(
                "وضعیت حرکت" to "دوار (Rotating Assembly)",
                "جنس معمول" to "آلیاژهای فولاد ضدزنگ و تیتانیوم (وابسته به مدل)"
            ),
            commonProblemsFa = listOf("عدم تعادل دینامیکی (Unbalance)", "خستگی مکانیکی پره‌ها", "آسیب جسم خارجی (FOD)"),
            inspectionConsiderationsFa = listOf("پایش ارتعاشات طیف‌سنجی", "بررسی ترک‌های میکروسکوپی در بازرسی‌های اساسی"),
            relatedLessonIds = listOf("l_beg_3", "l_pro_2"),
            stageTagFa = "کمپرسور (Compressor)",
            anchorX = -1.3f, anchorY = 0.65f, anchorZ = 0.7f
        ),
        TurbineComponent3D(
            id = TurbineComponentId.COMPRESSOR_STATOR,
            primaryFunctionFa = "تبدیل انرژی جنبشی حاصل از روتور به فشار استاتیک و اصلاح زاویه جریان برای ورود به مرحله بعدی.",
            operatingPrincipleFa = "مجرای واگرای بین پره‌های ثابت استاتور سرعت هوا را کاهش و فشار آن را افزایش می‌دهد (اثر دیفیوزر).",
            constructionPartsFa = listOf("حلقه‌های استاتور", "پره‌های ثابت راهنما", "آب‌بندهای هزارتویی (Labyrinth Seals)"),
            technicalParametersFa = listOf(
                "وضعیت حرکت" to "ثابت (Stationary)",
                "نقش کلیدی" to "جلوگیری از چرخش اضافی جریان و افزایش فشار"
            ),
            commonProblemsFa = listOf("رسوب روغن و گردوغبار", "لقی بیش از حد نوارهای آب‌بندی"),
            inspectionConsiderationsFa = listOf("بازرسی وضعیت حلقه‌های نگهدارنده", "کنترل خوردگی و آلودگی"),
            relatedLessonIds = listOf("l_beg_3"),
            stageTagFa = "کمپرسور (Compressor)",
            anchorX = -2.1f, anchorY = 0.78f, anchorZ = 0.5f
        ),
        TurbineComponent3D(
            id = TurbineComponentId.COMBUSTION_CHAMBER,
            primaryFunctionFa = "افزایش انرژی حرارتی هوای فشرده از طریق احتراق پایدار و کنترل‌شده سوخت.",
            operatingPrincipleFa = "هوای پرفشار با سوخت مخلوط شده و در ناحیه اولیه احتراق شعله پایداری تشکیل می‌دهد؛ هوای رقیق‌کننده باقی‌مانده دما را برای تحمل متالورژیکی توربین تنظیم می‌کند.",
            constructionPartsFa = listOf("آستر داخلی مقاوم حرارت (Liner)", "پوسته خارجی تحت فشار", "مشعل‌ها (Burners)", "سیستم جرقه‌زن و آشکارساز شعله"),
            technicalParametersFa = listOf(
                "فرآیند ترمودینامیکی" to "فشار تقریباً ثابت (Isobaric)",
                "نوع محفظه SGT-600" to "حلقوی DLE (مستند عمومی)"
            ),
            commonProblemsFa = listOf("نقاط داغ موضعی (Hot Spots)", "ترک حرارتی یا سوختگی آستر", "دینامیک و ارتعاش احتراقی (Combustion Dynamics)"),
            inspectionConsiderationsFa = listOf("پایش پخش دمای اگزوز (Temp Spread)", "بازرسی بورسکوپی منظم کاشی‌ها و نازل‌ها"),
            relatedLessonIds = listOf("l_beg_4", "l_pro_5"),
            stageTagFa = "محفظه احتراق (Combustion)",
            anchorX = 0.2f, anchorY = 1.15f, anchorZ = 0.3f
        ),
        TurbineComponent3D(
            id = TurbineComponentId.FUEL_INJECTION,
            primaryFunctionFa = "توزیع دقیق، اتمیزاسیون یا پیش‌اختلاط سوخت و تزریق متوازن آن به مشعل‌های محفظه احتراق.",
            operatingPrincipleFa = "سوخت گاز یا مایع از طریق مانیفولد حلقوی و نازل‌ها با دبی کنترل‌شده وارد ناحیه احتراق می‌شود.",
            constructionPartsFa = listOf("مانیفولد توزیع حلقوی", "انژکتورهای سوخت", "شیرهای کنترل و قطع اضطراری", "خطوط انتقال سوخت"),
            technicalParametersFa = listOf(
                "نیاز حیاتی" to "توزیع یکنواخت بین تمام مشعل‌ها",
                "مقادیر دقیق فشار سوخت" to "ناموجود (وابسته به سند OEM)"
            ),
            commonProblemsFa = listOf("گرفتگی نازل‌ها", "کک‌زدگی در سوخت مایع", "عدم توازن جریان بین شاخه‌ها"),
            inspectionConsiderationsFa = listOf("کنترل فیلترهای سوخت", "بررسی نشت‌یابی اتصالات و عملکرد شیرهای قطع"),
            relatedLessonIds = listOf("l_beg_4", "l_pro_5"),
            stageTagFa = "سیستم سوخت (Fuel System)",
            anchorX = -0.3f, anchorY = -1.25f, anchorZ = 0.3f
        ),
        TurbineComponent3D(
            id = TurbineComponentId.TURBINE_SECTION,
            primaryFunctionFa = "استخراج انرژی حرارتی و فشاری گازهای داغ و تبدیل آن به توان مکانیکی چرخشی.",
            operatingPrincipleFa = "گازهای داغ با انبساط از میان نازل‌های ثابت (NGV) شتاب گرفته و با برخورد به پره‌های دوار توربین گشتاور تولید می‌کنند.",
            constructionPartsFa = listOf("پوسته بخش داغ", "رینگ‌های راهنمای نازل (NGV)", "مجموعه روتور و پره‌ها", "کانال‌های هوای خنک‌کاری"),
            technicalParametersFa = listOf(
                "آرایش SGT-600" to "۲ مرحله مولد گاز + ۲ مرحله توربین قدرت",
                "دمای اگزوز مرجع SGT-600" to "≈ 543 °C (مستند عمومی)"
            ),
            commonProblemsFa = listOf("خزش حرارتی (Creep)", "اکسیداسیون و خوردگی داغ", "تخریب پوشش سد حرارتی (TBC)"),
            inspectionConsiderationsFa = listOf("بازرسی بورسکوپی ناحیه داغ (Hot Gas Path)", "ثبت دقیق ساعات معادل کارکرد (EOH)"),
            relatedLessonIds = listOf("l_beg_5", "l_pro_1"),
            stageTagFa = "بخش توربین (Turbine)",
            anchorX = 1.55f, anchorY = 1.25f, anchorZ = 0.3f
        ),
        TurbineComponent3D(
            id = TurbineComponentId.TURBINE_ROTOR,
            primaryFunctionFa = "تحمل بارهای گریز از مرکز و انتقال گشتاور تولیدشده به کمپرسور و محور خروجی.",
            operatingPrincipleFa = "در توربین‌های دومحوره، روتور مولد گاز کمپرسور را می‌چرخاند و روتور توربین قدرت به طور مستقل بار خارجی را تغذیه می‌کند.",
            constructionPartsFa = listOf("دیسک‌های آلیاژی نیکل", "شفت اتصال", "آب‌بندهای حرارتی", "مجاری خنک‌کاری دیسک"),
            technicalParametersFa = listOf(
                "دور نامی توربین قدرت SGT-600" to "≈ 7,700 rpm (مستند عمومی)",
                "نوع نیرو" to "کشش گریز از مرکز و تنش حرارتی بسیار بالا"
            ),
            commonProblemsFa = listOf("انحراف حرارتی یا خمش شفت", "تجمع ترک در محل ریشه پره‌ها"),
            inspectionConsiderationsFa = listOf("هم‌راستایی محور (Alignment)", "آزمایش‌های غیرمخرب (NDT) در اورهال"),
            relatedLessonIds = listOf("l_pro_1", "l_pro_2"),
            stageTagFa = "بخش توربین (Turbine)",
            anchorX = 1.2f, anchorY = 0.55f, anchorZ = 0.65f
        ),
        TurbineComponent3D(
            id = TurbineComponentId.TURBINE_BLADES,
            primaryFunctionFa = "جذب انرژی جنبشی و فشاری جریان گاز داغ و ایجاد گشتاور مکانیکی بر روی دیسک.",
            operatingPrincipleFa = "طراحی ایرفویلی دقیق با سوراخ‌های خنک‌کاری لایه‌ای (Film Cooling) و پوشش سرامیکی سد حرارتی (TBC) امکان کار در دماهای بسیار بالا را فراهم می‌کند.",
            constructionPartsFa = listOf("سوپرآلیاژ پایه نیکل", "پوشش TBC", "مجاری داخلی خنک‌کاری", "ریشه درخت‌کاجی (Fir-Tree Root)"),
            technicalParametersFa = listOf(
                "دمای دقیق فلز پره" to "ناموجود در منبع عمومی",
                "مکانیزم محافظت" to "خنک‌کاری هوای استخراج‌شده از کمپرسور"
            ),
            commonProblemsFa = listOf("فرسایش لبه حمله", "پوسته شدن پوشش TBC", "خوردگی داغ ناشی از ناخالصی سوخت یا هوا"),
            inspectionConsiderationsFa = listOf("بررسی چشمی با بورسکوپ برای یافتن ترک، سوختگی یا لب‌پریدگی"),
            relatedLessonIds = listOf("l_beg_5", "l_pro_2"),
            stageTagFa = "بخش توربین (Turbine)",
            anchorX = 1.85f, anchorY = 0.85f, anchorZ = 0.5f
        ),
        TurbineComponent3D(
            id = TurbineComponentId.BEARINGS,
            primaryFunctionFa = "نگهداری دقیق محور دوار، تحمل بارهای شعاعی و محوری و کاهش اصطکاک.",
            operatingPrincipleFa = "یاتاقان‌های ژورنال با تشکیل لایه هیدرودینامیک روغن، تماس فلز با فلز را حذف می‌کنند و یاتاقان کف‌گرد (Thrust) نیروی محوری روتور را مهار می‌نماید.",
            constructionPartsFa = listOf("یاتاقان‌های ژورنال جلو و عقب", "یاتاقان کف‌گرد (Thrust Pads)", "هوزینگ یاتاقان", "رینگ‌های آب‌بندی روغن"),
            technicalParametersFa = listOf(
                "حداکثر دمای مجاز و حد تریپ" to "ناموجود در منبع عمومی (رجوع به OEM)",
                "پارامترهای اصلی پایش" to "دمای پدها، ارتعاش، موقعیت محوری"
            ),
            commonProblemsFa = listOf("افزایش دمای غیرعادی", "سایش بابیت (Babbitt Wear)", "نشت روغن از آب‌بندها"),
            inspectionConsiderationsFa = listOf("پایش مداوم سنسورهای RTD و پروب‌های مجاورتی (Proximity Probes)", "آنالیز ذرات فلزی در روغن"),
            relatedLessonIds = listOf("l_pro_3", "l_pro_4"),
            stageTagFa = "یاتاقان‌ها (Bearings)",
            anchorX = -3.0f, anchorY = -1.15f, anchorZ = 0.4f
        ),
        TurbineComponent3D(
            id = TurbineComponentId.EXHAUST,
            primaryFunctionFa = "کاهش سرعت گازهای خروجی، بازیابی جزئی فشار استاتیک و هدایت ایمن گازها به دودکش یا بویلر بازیاب (HRSG).",
            operatingPrincipleFa = "ساختار مخروطی واگرای دیفیوزر فشار خروجی توربین را نزدیک به فشار اتمسفر بهینه کرده و توان خروجی را افزایش می‌دهد.",
            constructionPartsFa = listOf("دیفیوزر مخروطی", "پوسته عایق حرارتی", "مفصل انبساطی (Expansion Joint)", "ترموکوپل‌های اندازه‌گیری دما"),
            technicalParametersFa = listOf(
                "دمای مرجع اگزوز SGT-600" to "≈ 543 °C (مستند عمومی)",
                "پایش کلیدی" to "پروفیل و پخش دمای خروجی (Exhaust Spread)"
            ),
            commonProblemsFa = listOf("خستگی حرارتی و ترک در مفصل انبساطی", "خرابی ترموکوپل‌های اگزوز", "افت فشار بیش از حد دودکش"),
            inspectionConsiderationsFa = listOf("مقایسه مداوم خوانش ترموکوپل‌ها", "بازرسی عایق‌کاری و سلامت درز انبساط"),
            relatedLessonIds = listOf("l_beg_5", "l_pro_7"),
            stageTagFa = "خروج گازها (Exhaust)",
            anchorX = 3.3f, anchorY = 1.28f, anchorZ = 0.2f
        ),
        TurbineComponent3D(
            id = TurbineComponentId.LUBRICATION,
            primaryFunctionFa = "تأمین مداوم روغن تمیز، خنک و با فشار پایدار برای یاتاقان‌ها و سیستم‌های انتقال قدرت.",
            operatingPrincipleFa = "روغن از مخزن توسط پمپ اصلی یا کمکی کشیده شده، از مبدل حرارتی و فیلتر عبور می‌کند و پس از روغن‌کاری و دفع حرارت یاتاقان‌ها به مخزن برمی‌گردد.",
            constructionPartsFa = listOf("مخزن روغن (Reservoir)", "پمپ اصلی، کمکی و اضطراری", "کولرهای روغن", "فیلترهای دوبلکس", "شیر تنظیم فشار"),
            technicalParametersFa = listOf(
                "حدود فشار و دمای دقیق" to "ناموجود (رجوع به مستندات سایت)",
                "پایش کلیدی" to "دما، فشار، سطح مخزن و آنالیز آزمایشگاهی روغن"
            ),
            commonProblemsFa = listOf("کاهش فشار روغن", "آلودگی آب یا ذرات", "اکسیداسیون روغن یا افت کارایی کولر"),
            inspectionConsiderationsFa = listOf("تست دوره‌ای پمپ اضطراری (طبق دستورالعمل)", "کنترل افت فشار فیلتر و نمونه‌گیری منظم"),
            relatedLessonIds = listOf("l_beg_6", "l_pro_4"),
            stageTagFa = "سیستم روغن‌کاری (Lubrication)",
            anchorX = 0.68f, anchorY = -1.68f, anchorZ = 0.36f
        )
    )

    fun byId(id: TurbineComponentId): TurbineComponent3D = all.first { it.id == id }
}
