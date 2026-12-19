package com.example.data.content

import com.example.domain.model.AuxComponentNode
import com.example.domain.model.AuxSystemType
import com.example.domain.model.AuxiliarySystem
import com.example.domain.model.DiagnosticOption
import com.example.domain.model.DiagnosticTreeNode
import com.example.domain.model.TroubleshootingScenario
import com.example.domain.model.TurbineComponentId

object AuxiliaryAndTroubleshootingContent {
    val auxiliarySystems: List<AuxiliarySystem> = listOf(
        AuxiliarySystem(
            id = "aux_lube",
            type = AuxSystemType.LUBRICATION,
            titleFa = "سیستم روغن‌کاری",
            titleEn = "Lubrication Oil System",
            overviewFa = "تأمین پیوسته روغن تمیز، خنک و با فشار پایدار برای یاتاقان‌های ژورنال، کف‌گرد و در برخی واحدها گیربکس و سیستم کنترل هیدرولیک.",
            modelCaveatFa = "توجه: آرایش پمپ‌ها (مکانیکی/الکتریکی/اضطراری) و اشتراک مخزن با ژنراتور در مدل‌های مختلف توربین متفاوت است.",
            components = listOf(
                AuxComponentNode("مخزن روغن", "Oil Reservoir", "نگهداری، ته‌نشینی ذرات و خروج هوای محبوس از روغن برگشتی.", "پایش سطح، دما و رطوبت"),
                AuxComponentNode("پمپ اصلی روغن", "Main Lube Pump", "تأمین دبی و فشار روغن در کارکرد عادی (شفت‌محور یا AC).", "کنترل فشار تخلیه و صدا"),
                AuxComponentNode("پمپ کمکی AC", "Auxiliary Lube Pump", "پشتیبانی هنگام راه‌اندازی، توقف یا افت فشار پمپ اصلی.", "آماده‌به‌کار خودکار (Auto Standby)"),
                AuxComponentNode("پمپ اضطراری DC", "Emergency Lube Pump", "حفاظت از یاتاقان‌ها هنگام قطع کامل برق AC.", "تست دوره‌ای باتری و استارت"),
                AuxComponentNode("مبدل‌های حرارتی", "Oil Coolers", "دفع حرارت جذب‌شده از یاتاقان‌ها (هواخنک یا آب‌خنک).", "اختلاف دمای ورودی و خروجی"),
                AuxComponentNode("فیلترهای دوبلکس", "Duplex Oil Filters", "جذب ذرات جامد و جلوگیری از آسیب به بابیت یاتاقان.", "پایش اختلاف فشار (ΔP)"),
                AuxComponentNode("شیر تنظیم فشار", "Pressure Regulator", "ثابت نگه‌داشتن فشار هدر تغذیه یاتاقان‌ها.", "پاسخ پایدار در تغییر دما"),
                AuxComponentNode("خطوط برگشت", "Oil Return Lines", "بازگشت ثقلی و بدون فشار روغن به مخزن اصلی.", "کنترل بخار روغن (Mist Eliminator)")
            ),
            relationshipsFa = listOf(
                "مخزن → پمپ اصلی/کمکی/اضطراری → کولر روغن → فیلتر دوبلکس → هدر توزیع و شیر تنظیم فشار → یاتاقان‌ها → بازگشت ثقلی به مخزن."
            ),
            relatedLessonIds = listOf("l_beg_6", "l_pro_4")
        ),
        AuxiliarySystem(
            id = "aux_fuel",
            type = AuxSystemType.FUEL,
            titleFa = "سیستم سوخت‌رسانی",
            titleEn = "Fuel Supply & Control System",
            overviewFa = "دریافت، تصفیه، آماده‌سازی حرارتی، اندازه‌گیری و توزیع ایمن سوخت گازی یا مایع به مشعل‌های محفظه احتراق.",
            modelCaveatFa = "بسته به سوخت واحد (گاز طبیعی، گازوئیل یا دوگانه‌سوز)، تجهیزات اسکرابر، گرم‌کن و پمپ سوخت متفاوت است.",
            components = listOf(
                AuxComponentNode("ورودی و ایزولاسیون سوخت", "Fuel Supply & ESD", "تأمین سوخت از خط سایت همراه با شیرهای قطع اضطراری.", "کنترل نشتی و فشار ورودی"),
                AuxComponentNode("آماده‌سازی و فیلتراسیون", "Conditioning & Scrubber", "حذف ذرات جامد و میعانات مایع جهت حفاظت از نازل‌ها.", "پایش ΔP فیلتر و سطح درین"),
                AuxComponentNode("شیر کنترل دبی", "Fuel Control Valve", "تنظیم دقیق سوخت بر اساس فرمان دور و بار سیستم کنترل.", "مقایسه موقعیت فرمان و بازخورد"),
                AuxComponentNode("مانیفولد و انژکتورها", "Manifold & Nozzles", "توزیع متعادل سوخت میان مشعل‌های محفظه احتراق.", "پایش غیرمستقیم از طریق پخش دمای اگزوز")
            ),
            relationshipsFa = listOf(
                "خط ورودی → اسکرابر و فیلتر → شیرهای قطع اضطراری (Block & Bleed) → شیر کنترل دبی → مانیفولد حلقوی → نازل‌های احتراق."
            ),
            relatedLessonIds = listOf("l_beg_4", "l_pro_5")
        ),
        AuxiliarySystem(
            id = "aux_start",
            type = AuxSystemType.STARTING,
            titleFa = "سیستم راه‌اندازی (استارت)",
            titleEn = "Starting System",
            overviewFa = "تأمین گشتاور لازم برای چرخش اولیه روتور، اجرای چرخه شست‌وشوی هوا (Purge) و شتاب‌گیری تا دور خودپایدار (Self-Sustaining).",
            modelCaveatFa = "ممکن است از استارت هیدرولیک، موتور الکتریکی با VFD، استارت دیزلی یا اکسپندر گازی بسته به نوع توربین استفاده شود.",
            components = listOf(
                AuxComponentNode("محرک استارت", "Starter Equipment", "ایجاد گشتاور اولیه برای غلبه بر اینرسی و اصطکاک محور.", "پایش جریان/فشار استارت"),
                AuxComponentNode("مکانیزم گرداننده آهسته", "Turning Gear (در صورت وجود)", "چرخش آهسته پس از توقف جهت جلوگیری از خمش حرارتی شفت.", "تأیید فعال‌بودن هنگام سردشدن"),
                AuxComponentNode("توالی پرج و جرقه‌زنی", "Purge & Ignition", "تخلیه گازهای احتمالی و ورود کنترل‌شده سوخت و جرقه.", "پایش تأیید شعله (Flame Detectors)"),
                AuxComponentNode("فاز شتاب‌گیری", "Acceleration to FSNL", "افزایش پیوسته دور تا جدایی استارت و رسیدن به دور بدون بار.", "ثبت نرخ افزایش دما و سرعت")
            ),
            relationshipsFa = listOf(
                "روغن‌کاری آماده → اتصال استارت → پرج هوا → جرقه‌زنی → شتاب‌گیری کنترل‌شده → جدایی استارت در دور خودپایدار."
            ),
            relatedLessonIds = listOf("l_beg_6", "l_pro_1")
        ),
        AuxiliarySystem(
            id = "aux_cool",
            type = AuxSystemType.COOLING,
            titleFa = "سیستم خنک‌کاری",
            titleEn = "Cooling Air & Oil System",
            overviewFa = "حفظ دمای قطعات داغ، دیسک‌ها، پوسته، یاتاقان‌ها و روغن‌کاری در محدوده ایمن متالورژیکی.",
            modelCaveatFa = "توزیع و مراحل استخراج هوای خنک‌کاری داخلی در طراحی هر مدل منحصربه‌فرد است.",
            components = listOf(
                AuxComponentNode("هوای خنک‌کاری پره‌ها", "Blade & Disc Cooling Air", "استخراج کنترل‌شده هوا از کمپرسور برای خنک‌کاری بخش داغ.", "پایش غیرمستقیم دمای محفظه یاتاقان و اگزوز"),
                AuxComponentNode("خنک‌کاری محفظه یاتاقان", "Bearing Cavity Cooling", "جلوگیری از نفوذ حرارت بخش داغ به روغن و یاتاقان.", "پایش دما و فشار آب‌بند"),
                AuxComponentNode("خنک‌کاری روغن", "Oil Heat Rejection", "انتقال حرارت روغن به هوای محیط یا آب خنک‌کن.", "نظافت فین‌های رادیاتور فن‌دار"),
                AuxComponentNode("تهویه محفظه توربین", "Enclosure Ventilation", "خارج‌کردن حرارت تشعشعی و رقیق‌سازی نشت احتمالی گاز.", "عملکرد فن‌ها و سنسور گاز")
            ),
            relationshipsFa = listOf(
                "هوای فشرده استخراج‌شده → مجاری داخلی دیسک و پره → کاهش دمای سطح فلز و جلوگیری از آسیب حرارتی."
            ),
            relatedLessonIds = listOf("l_beg_5", "l_pro_4")
        ),
        AuxiliarySystem(
            id = "aux_ctrl",
            type = AuxSystemType.CONTROL_PROTECTION,
            titleFa = "سیستم کنترل و حفاظت",
            titleEn = "Control & Protection System",
            overviewFa = "مغز متفکر و نگهبان ایمنی توربین برای تنظیم دقیق سرعت، بار، دما و واکنش فوری به شرایط خطرناک.",
            modelCaveatFa = "هرگز نباید مقادیر حد حفاظتی (Setpoints) یا منطق تریپ بدون اسناد رسمی سازنده فرض یا دستکاری شوند.",
            components = listOf(
                AuxComponentNode("پایش دما", "Temperature Monitoring", "ترموکوپل‌های اگزوز، RTD یاتاقان‌ها و هوای ورودی.", "بررسی انحراف و پخش دما"),
                AuxComponentNode("پایش فشار", "Pressure Monitoring", "فشار روغن، فشار تخلیه کمپرسور و ΔP فیلترها.", "کالیبراسیون ترانسمیترها"),
                AuxComponentNode("پایش سرعت", "Speed Monitoring", "پیکاپ‌های مغناطیسی و حفاظت مستقل بیش‌دور (Overspeed).", "معماری افزونه 2oo3"),
                AuxComponentNode("پایش ارتعاش", "Vibration Monitoring", "پروب‌های مجاورتی شفت و شتاب‌سنج‌های پوسته.", "تحلیل روند و فاز"),
                AuxComponentNode("منطق آلارم و تریپ", "Alarm & Trip Logic", "هشدار زودهنگام (Alarm) و توقف حفاظتی ایمن (Trip).", "ثبت ترتیب وقایع (SOE)")
            ),
            relationshipsFa = listOf(
                "سنسورها و ترانسمیترها → کنترلر افزونه و سیستم ایمنی مستقل → فرمان به شیرهای سوخت/IGV/قطع اضطراری."
            ),
            relatedLessonIds = listOf("l_pro_6", "l_pro_7")
        )
    )

    val scenarios: List<TroubleshootingScenario> = listOf(
        TroubleshootingScenario(
            id = "ts_bearing_temp",
            titleFa = "افزایش دمای یاتاقان",
            titleEn = "High Bearing Temperature",
            severityTagFa = "اولویت بالا • آموزشی",
            symptomFa = "افزایش تدریجی یا سریع دمای یکی یا چند سنسور RTD یاتاقان ژورنال یا کف‌گرد نسبت به روند عادی.",
            possibleCausesFa = listOf(
                "افت دبی یا فشار روغن ورودی به یاتاقان",
                "افزایش دمای روغن تغذیه (کاهش راندمان کولر روغن)",
                "سایش سطح بابیت یا تغییر لقی یاتاقان",
                "افزایش بار محوری یا عدم هم‌راستایی محور (Misalignment)",
                "خطای سنسور دما (نیاز به مقایسه با سنسور مجاور و روند ارتعاش)"
            ),
            relevantComponents = listOf(TurbineComponentId.BEARINGS, TurbineComponentId.LUBRICATION),
            diagnosticReasoningFa = "ابتدا بررسی کنید آیا دما در تمام یاتاقان‌ها بالا رفته یا فقط یک یاتاقان درگیر است. افزایش همزمان همگی معمولاً به کولر/دمای کل روغن اشاره دارد؛ افزایش موضعی بیشتر به مسدودشدن اریفیس تغذیه، تغییر بار، ارتعاش یا خطای سنسور مربوط است.",
            inspectionConceptsFa = listOf(
                "مقایسه دمای هدر روغن ورودی با دمای یاتاقان‌ها",
                "بررسی افت فشار فیلترهای دوبلکس روغن",
                "بررسی همزمان روند ارتعاش و نتایج آخرین آنالیز ذرات روغن"
            ),
            safetyPrecautionsFa = listOf(
                "هرگز سیستم تریپ دمای بالای یاتاقان را بای‌پس نکنید.",
                "در شرایط توقف یا بررسی عملی، تنها مطابق رویه‌های مجاز سازنده و دستورالعمل سایت عمل نمایید."
            ),
            relatedLessonIds = listOf("l_pro_3", "l_pro_4")
        ),
        TroubleshootingScenario(
            id = "ts_lube_press",
            titleFa = "کاهش فشار روغن‌کاری",
            titleEn = "Low Lubrication Oil Pressure",
            severityTagFa = "اولویت حیاتی • آموزشی",
            symptomFa = "افت خوانش فشار در هدر تغذیه روغن نسبت به خط مبنا یا استارت خودکار پمپ کمکی.",
            possibleCausesFa = listOf(
                "گرفتگی فیلتر روغن و افزایش افت فشار (ΔP)",
                "کاهش سطح روغن مخزن یا هواکشیدن پمپ",
                "نشتی خارجی در خطوط یا شیرها",
                "اختلال در شیر تنظیم فشار (Pressure Regulator)",
                "افزایش دمای روغن و افت ویسکوزیته یا سایش داخلی پمپ"
            ),
            relevantComponents = listOf(TurbineComponentId.LUBRICATION, TurbineComponentId.BEARINGS),
            diagnosticReasoningFa = "تفاوت میان فشار قبل و بعد از فیلتر را بررسی کنید. اگر فشار قبل فیلتر طبیعی اما بعد از فیلتر پایین است، فیلتر دچار گرفتگی شده. اگر فشار هردو پایین باشد، مشکل در مخزن، پمپ یا شیر تنظیم فشار محتمل‌تر است.",
            inspectionConceptsFa = listOf(
                "بررسی ΔP فیلتر دوبلکس",
                "بازرسی سطح مخزن و جست‌وجوی نشتی ظاهری",
                "اطمینان از وضعیت آماده‌به‌کار پمپ‌های کمکی و اضطراری"
            ),
            safetyPrecautionsFa = listOf(
                "ادامه کارکرد با فشار روغن ناکافی می‌تواند به آسیب فاجعه‌بار یاتاقان و روتور منجر شود.",
                "در صورت نیاز به بررسی نشتی روغن داغ، الزامات ایمنی حرارتی و آتش‌نشانی الزامی است."
            ),
            relatedLessonIds = listOf("l_beg_6", "l_pro_4")
        ),
        TroubleshootingScenario(
            id = "ts_high_vib",
            titleFa = "ارتعاش بالای روتور",
            titleEn = "High Shaft / Casing Vibration",
            severityTagFa = "اولویت بالا • آموزشی",
            symptomFa = "افزایش دامنه ارتعاش اندازه‌گیری‌شده توسط پروب‌های مجاورتی یا شتاب‌سنج‌های پوسته.",
            possibleCausesFa = listOf(
                "عدم تعادل جرم روتور (ناشی از رسوب، فرسایش یا آسیب پره)",
                "عدم هم‌راستایی محور و کوپلینگ (Misalignment)",
                "لقی مکانیکی یا تغییر وضعیت یاتاقان",
                "خمیدگی حرارتی شفت هنگام راه‌اندازی ناصحیح",
                "مشکلات احتراقی یا جریان ناپایدار"
            ),
            relevantComponents = listOf(TurbineComponentId.COMPRESSOR_ROTOR, TurbineComponentId.TURBINE_ROTOR, TurbineComponentId.BEARINGS),
            diagnosticReasoningFa = "تحلیل فرکانس غالب (FFT) ابزار اصلی تفکیک علت است: فرکانس برابر با دور شفت (1X) معمولاً با نابالانسی مرتبط است؛ فرکانس دو برابر (2X) اغلب به ناهم‌راستایی اشاره دارد؛ تغییرات ناگهانی همزمان با دما می‌تواند نشانه آسیب پره یا تماس لحظه‌ای (Rub) باشد.",
            inspectionConceptsFa = listOf(
                "مقایسه همزمان دامنه، فاز و طیف فرکانسی ارتعاش",
                "بررسی ارتباط تغییر ارتعاش با تغییرات بار یا دمای روغن",
                "بازرسی بورسکوپی در صورت تغییر ناگهانی سطح ارتعاش"
            ),
            safetyPrecautionsFa = listOf(
                "هرگز در مجاورت توربین با ارتعاش غیرعادی بدون مجوز ایمنی توقف نکنید و حدود تریپ ارتعاش را تغییر ندهید."
            ),
            relatedLessonIds = listOf("l_pro_2", "l_pro_3")
        ),
        TroubleshootingScenario(
            id = "ts_exhaust_temp",
            titleFa = "دمای اگزوز غیرعادی یا نامتقارن",
            titleEn = "Abnormal Exhaust Temperature / Spread",
            severityTagFa = "اولویت بالا • آموزشی",
            symptomFa = "افزایش میانگین دمای گاز خروجی یا ایجاد اختلاف زیاد بین ترموکوپل‌های پیرامونی اگزوز (Exhaust Spread).",
            possibleCausesFa = listOf(
                "گرفتگی یا عدم توازن سوخت در یکی از مشعل‌ها",
                "خرابی یا دریفت یکی از ترموکوپل‌های اگزوز",
                "آلودگی پره‌های کمپرسور یا کاهش راندمان بخش سرد",
                "آسیب موضعی به آستر احتراق یا نازل راهنما (NGV)",
                "دمای محیط بالا یا افت فشار ورودی هوا"
            ),
            relevantComponents = listOf(TurbineComponentId.EXHAUST, TurbineComponentId.COMBUSTION_CHAMBER, TurbineComponentId.FUEL_INJECTION),
            diagnosticReasoningFa = "اگر فقط یک ترموکوپل جهش یا افت ناگهانی نشان دهد و سنسورهای مجاور ثابت باشند، احتمال خرابی ترموکوپل بالا است. اما اگر چند سنسور مجاور الگوی دمایی مشخصی بسازند، احتمال ناهماهنگی مشعل یا آسیب مسیر گاز داغ مطرح است.",
            inspectionConceptsFa = listOf(
                "بررسی توزیع دمای تمام ترموکوپل‌ها روی نمودار دایره‌ای",
                "مقایسه روند فشار تخلیه کمپرسور و نسبت سوخت",
                "برنامه‌ریزی بررسی مسیر داغ طبق استاندارد سازنده"
            ),
            safetyPrecautionsFa = listOf(
                "پخش شدید دمای اگزوز نشان‌دهنده تنش حرارتی موضعی است و باید فوراً مطابق رویه‌های رسمی واحد ارزیابی شود."
            ),
            relatedLessonIds = listOf("l_beg_4", "l_pro_5", "l_pro_7")
        ),
        TroubleshootingScenario(
            id = "ts_comp_fouling",
            titleFa = "افت عملکرد کمپرسور",
            titleEn = "Compressor Performance Degradation",
            severityTagFa = "اولویت متوسط • آموزشی",
            symptomFa = "کاهش نسبت فشار، کاهش توان خروجی اصلاح‌شده با شرایط محیطی و افزایش نسبی دمای اگزوز در بار مشابه.",
            possibleCausesFa = listOf(
                "رسوب گردوغبار، ذرات روغنی یا نمک روی پره‌ها (Fouling)",
                "گرفتگی فیلتر هوای ورودی و افزایش افت فشار",
                "سایش پره‌ها یا افزایش لقی نوک پره (Tip Clearance)",
                "عدم تنظیم صحیح پره‌های راهنمای ورودی (IGV)"
            ),
            relevantComponents = listOf(TurbineComponentId.COMPRESSOR, TurbineComponentId.AIR_INTAKE),
            diagnosticReasoningFa = "برای تفکیک اثر گرمای تابستان از افت واقعی، داده‌ها باید به شرایط مرجع (ISO) اصلاح شوند. اگر پس از اصلاح، همزمان فشار تخلیه افت کرده و مصرف سوخت یا دمای اگزوز بالا رفته، آلودگی کمپرسور بسیار محتمل است.",
            inspectionConceptsFa = listOf(
                "پایش ΔP فیلتر ورودی هوا",
                "بررسی زمان آخرین شست‌وشوی کمپرسور (Offline Wash)",
                "کنترل موقعیت واقعی عملگرهای IGV"
            ),
            safetyPrecautionsFa = listOf(
                "شست‌وشوی کمپرسور باید صرفاً با مواد شوینده تاییدشده و طبق دستورالعمل رسمی سازنده انجام شود."
            ),
            relatedLessonIds = listOf("l_beg_3", "l_pro_7")
        ),
        TroubleshootingScenario(
            id = "ts_oil_cons",
            titleFa = "مصرف غیرعادی روغن",
            titleEn = "Abnormal Oil Consumption",
            severityTagFa = "اولویت متوسط • آموزشی",
            symptomFa = "کاهش پیوسته سطح مخزن روغن در دوره‌های کوتاه‌تر از روند معمول.",
            possibleCausesFa = listOf(
                "نشتی خارجی در فلنج‌ها، شیلنگ‌ها یا مبدل حرارتی",
                "آسیب آب‌بندهای یاتاقان و خروج بخار روغن همراه هوای آب‌بندی",
                "عملکرد نامناسب جداکننده بخار روغن (Oil Mist Eliminator)"
            ),
            relevantComponents = listOf(TurbineComponentId.LUBRICATION, TurbineComponentId.BEARINGS),
            diagnosticReasoningFa = "نخست تمام اتصالات خارجی و اطراف کولرها را برای آثار نشت بررسی کنید. اگر نشتی خارجی وجود ندارد، خروج دود آبی‌رنگ، افزایش فشار در مخزن یا آثار روغن در درین‌های هوای آب‌بند نشان‌دهنده فرار روغن از مسیرهای داخلی است.",
            inspectionConceptsFa = listOf(
                "بازرسی بصری خطوط فشار و برگشت",
                "کنترل کارکرد فن و فیلتر Mist Eliminator",
                "پایش منظم نمودار سطح مخزن"
            ),
            safetyPrecautionsFa = listOf(
                "نشت روغن روی سطوح داغ توربین خطر آتش‌سوزی جدی ایجاد می‌کند؛ رفع نشتی باید با اولویت ایمنی بالا انجام شود."
            ),
            relatedLessonIds = listOf("l_pro_4")
        ),
        TroubleshootingScenario(
            id = "ts_fuel_irreg",
            titleFa = "ناپایداری و ناهماهنگی سیستم سوخت",
            titleEn = "Fuel System Irregularities",
            severityTagFa = "اولویت بالا • آموزشی",
            symptomFa = "نوسان فشار سوخت، ناپایداری شعله، سخت‌بودن جرقه‌زنی یا نوسان بار/دما.",
            possibleCausesFa = listOf(
                "گرفتگی فیلتر سوخت یا وجود مایعات در خط گاز",
                "چسبندگی یا پاسخ کند شیر کنترل سوخت",
                "تغییر ناگهانی فشار خط تأمین بالادست",
                "کاهش دمای سوپرهیت گاز و تشکیل میعانات"
            ),
            relevantComponents = listOf(TurbineComponentId.FUEL_INJECTION, TurbineComponentId.COMBUSTION_CHAMBER),
            diagnosticReasoningFa = "تغییرات فشار ورودی و درصد بازشدن شیر کنترل را همزمان با بازخورد آن مقایسه کنید. اگر بین فرمان و بازخورد اختلاف وجود دارد، احتمال اشکال مکانیکی یا عملگر شیر زیاد است.",
            inspectionConceptsFa = listOf(
                "بررسی افت فشار فیلترها و درین اسکرابر",
                "مقایسه فرمان و فیدبک شیر کنترل سوخت",
                "بررسی پایداری دمای پیش‌گرمایش گاز سوخت"
            ),
            safetyPrecautionsFa = listOf(
                "در سیستم‌های سوخت تحت فشار، هرگونه بازبینی و تعمیرات باید پس از ایزولاسیون کامل، تخلیه فشار و صدور مجوز کار گرم/سرد انجام شود."
            ),
            relatedLessonIds = listOf("l_pro_5", "l_pro_6")
        )
    )

    val diagnosticTree: Map<String, DiagnosticTreeNode> = mapOf(
        "root" to DiagnosticTreeNode(
            id = "root",
            promptFa = "کدام نشانه اصلی را مشاهده می‌کنید؟ (درخت تصمیم آموزشی)",
            options = listOf(
                DiagnosticOption("افزایش دمای یاتاقان یا افت فشار روغن", "oil_branch"),
                DiagnosticOption("تغییر غیرعادی در دمای اگزوز یا توان خروجی", "thermal_branch"),
                DiagnosticOption("افزایش سطح ارتعاش روتور یا پوسته", "vib_branch")
            )
        ),
        "oil_branch" to DiagnosticTreeNode(
            id = "oil_branch",
            promptFa = "آیا دمای هدر روغن تغذیه (ورودی به یاتاقان‌ها) نیز بالا است؟",
            options = listOf(
                DiagnosticOption("بله، همه یاتاقان‌ها یا هدر روغن گرم‌تر است", "res_oil_cooler"),
                DiagnosticOption("خیر، فقط یک یاتاقان داغ شده است", "res_single_bearing"),
                DiagnosticOption("فشار روغن تغذیه پایین آمده است", "res_low_oil_press")
            )
        ),
        "thermal_branch" to DiagnosticTreeNode(
            id = "thermal_branch",
            promptFa = "الگوی دمای ترموکوپل‌های اگزوز چگونه است؟",
            options = listOf(
                DiagnosticOption("اختلاف زیاد (Spread) بین یک یا چند نقطه", "res_temp_spread"),
                DiagnosticOption("همه نقاط بالاتر و نسبت فشار کمپرسور کمتر است", "res_comp_fouling")
            )
        ),
        "vib_branch" to DiagnosticTreeNode(
            id = "vib_branch",
            promptFa = "تغییر ارتعاش به چه صورتی رخ داده است؟",
            options = listOf(
                DiagnosticOption("افزایش تدریجی در طی هفته‌ها", "res_vib_gradual"),
                DiagnosticOption("افزایش سریع یا همراه با جهش دما", "res_vib_sudden")
            )
        ),
        "res_oil_cooler" to DiagnosticTreeNode(
            id = "res_oil_cooler",
            promptFa = "",
            conclusionTitleFa = "تمرکز بررسی: سامانه خنک‌کاری روغن",
            conclusionDetailFa = "گرم‌شدن همزمان هدر روغن و همه یاتاقان‌ها اغلب به افت راندمان کولر روغن، آلودگی مبدل حرارتی، فن خنک‌کن یا دمای بالای محیط اشاره دارد.",
            relatedScenarioId = "ts_bearing_temp"
        ),
        "res_single_bearing" to DiagnosticTreeNode(
            id = "res_single_bearing",
            promptFa = "",
            conclusionTitleFa = "تمرکز بررسی: خط تغذیه موضعی، بار یا سنسور یاتاقان",
            conclusionDetailFa = "زمانی که تنها یک یاتاقان افزایش دما دارد، مسدودی موضعی روغن، تغییر لقی/بار، ناهم‌راستایی یا خطای RTD را در اولویت ارزیابی قرار دهید.",
            relatedScenarioId = "ts_bearing_temp"
        ),
        "res_low_oil_press" to DiagnosticTreeNode(
            id = "res_low_oil_press",
            promptFa = "",
            conclusionTitleFa = "تمرکز بررسی: فیلتر دوبلکس، پمپ و شیر تنظیم فشار",
            conclusionDetailFa = "مقایسه فشار قبل و بعد از فیلتر روغن، اولین گام آموزشی برای تفکیک گرفتگی فیلتر از نشتی یا نقص پمپ است.",
            relatedScenarioId = "ts_lube_press"
        ),
        "res_temp_spread" to DiagnosticTreeNode(
            id = "res_temp_spread",
            promptFa = "",
            conclusionTitleFa = "تمرکز بررسی: توازن سوخت مشعل‌ها یا ترموکوپل",
            conclusionDetailFa = "یک خوانش منزوی معمولاً نشانه خطای ترموکوپل است؛ اما الگوی دمایی در چند سنسور مجاور می‌تواند از گرفتگی نازل سوخت یا اختلال محفظه احتراق ناشی شود.",
            relatedScenarioId = "ts_exhaust_temp"
        ),
        "res_comp_fouling" to DiagnosticTreeNode(
            id = "res_comp_fouling",
            promptFa = "",
            conclusionTitleFa = "تمرکز بررسی: افت عملکرد کمپرسور یا فیلتر هوا",
            conclusionDetailFa = "افت فشار فیلتر ورودی، نیاز به شست‌وشوی کمپرسور (Fouling) و تنظیم پره‌های IGV را با داده‌های اصلاح‌شده محیطی مقایسه کنید.",
            relatedScenarioId = "ts_comp_fouling"
        ),
        "res_vib_gradual" to DiagnosticTreeNode(
            id = "res_vib_gradual",
            promptFa = "",
            conclusionTitleFa = "تمرکز بررسی: نابالانسی تدریجی یا ناهم‌راستایی",
            conclusionDetailFa = "با تحلیل طیف فرکانسی (1X و 2X) می‌توان بین رسوب روی پره‌ها (نابالانسی) و انبساط حرارتی/ناهم‌راستایی تفکیک برقرار کرد.",
            relatedScenarioId = "ts_high_vib"
        ),
        "res_vib_sudden" to DiagnosticTreeNode(
            id = "res_vib_sudden",
            promptFa = "",
            conclusionTitleFa = "اولویت ایمنی بالا: ارزیابی فوری آسیب یا تماس روتور",
            conclusionDetailFa = "جهش ناگهانی ارتعاش نیازمند توقف و ارزیابی مطابق دقیق دستورالعمل‌های ایمنی سازنده و بازرسی احتمالی بورسکوپی است.",
            relatedScenarioId = "ts_high_vib"
        )
    )
}
