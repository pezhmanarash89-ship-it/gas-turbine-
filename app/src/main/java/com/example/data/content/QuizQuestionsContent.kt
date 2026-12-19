package com.example.data.content

import com.example.domain.model.QuestionType
import com.example.domain.model.QuizCategory
import com.example.domain.model.QuizDifficulty
import com.example.domain.model.QuizQuestion

object QuizQuestionsContent {
    val all: List<QuizQuestion> = listOf(
        // === FUNDAMENTALS (6) ===
        QuizQuestion(
            id = "q01", category = QuizCategory.FUNDAMENTALS, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "نام چرخه ترمودینامیکی استاندارد که اساس عملکرد توربین‌های گازی است چیست؟",
            optionsFa = listOf("چرخه اتو (Otto)", "چرخه برایتون (Brayton)", "چرخه رانکین (Rankine)", "چرخه دیزل (Diesel)"),
            correctIndex = 1,
            explanationFa = "توربین‌های گازی بر پایه چرخه برایتون شامل تراکم، احتراق فشار ثابت و انبساط کار می‌کنند."
        ),
        QuizQuestion(
            id = "q02", category = QuizCategory.FUNDAMENTALS, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.STAGE_DIAGRAM,
            promptFa = "در نمودار مراحل توربین گازی، بخش مشخص‌شده (مرحله ۳ — نارنجی) چه نام دارد؟",
            optionsFa = listOf("ورودی هوا", "کمپرسور محوری", "محفظه احتراق", "دیفیوزر اگزوز"),
            correctIndex = 2,
            explanationFa = "مرحله سوم (نارنجی) محفظه احتراق است که در آن سوخت با هوای فشرده مخلوط و محترق می‌شود.",
            diagramHighlightStage = 2
        ),
        QuizQuestion(
            id = "q03", category = QuizCategory.FUNDAMENTALS, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.TRUE_FALSE,
            promptFa = "در توربین گازی صنعتی، فرآیندهای مکش، تراکم، احتراق و انبساط به صورت پیوسته و همزمان انجام می‌شوند.",
            optionsFa = listOf("صحیح", "غلط"),
            correctIndex = 0,
            explanationFa = "صحیح. برخلاف موتورهای پیستونی، هر مرحله در بخشی مجزا و به طور پیوسته رخ می‌دهد."
        ),
        QuizQuestion(
            id = "q04", category = QuizCategory.FUNDAMENTALS, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "در توربین‌های گازی، تقریباً چه درصدی از توان تولیدشده توسط بخش توربین صرف چرخاندن کمپرسور می‌شود؟",
            optionsFa = listOf("حدود ۵ تا ۱۰ درصد", "حدود ۲۰ تا ۲۵ درصد", "حدود ۵۵ تا ۶۵ درصد", "بیش از ۹۰ درصد"),
            correctIndex = 2,
            explanationFa = "بیش از نیمی از توان مکانیکی بخش توربین برای فشرده‌سازی هوا در کمپرسور مصرف می‌شود."
        ),
        QuizQuestion(
            id = "q05", category = QuizCategory.FUNDAMENTALS, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "مزیت اصلی طراحی دومحوره (Twin-Shaft) مانند زیمنس SGT-600 در ایستگاه‌های انتقال گاز چیست؟",
            optionsFa = listOf("حذف نیاز به روغن‌کاری", "انعطاف‌پذیری بالای تغییر دور توربین قدرت متناسب با بار", "کاهش فشار کمپرسور به زیر فشار محیط", "عدم نیاز به محفظه احتراق"),
            correctIndex = 1,
            explanationFa = "استقلال محور توربین قدرت از مولد گاز امکان تطابق بهینه دور با بار کمپرسورهای گاز را فراهم می‌کند."
        ),
        QuizQuestion(
            id = "q06", category = QuizCategory.FUNDAMENTALS, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.STAGE_DIAGRAM,
            promptFa = "بخش مشخص‌شده (مرحله ۴ — سبز) در نمودار جریان توربین کدام جزء است؟",
            optionsFa = listOf("ورودی هوا", "کمپرسور", "بخش توربین", "سیستم روغن‌کاری"),
            correctIndex = 2,
            explanationFa = "مرحله چهارم (سبز) بخش توربین است که انرژی گازهای داغ را به توان مکانیکی چرخشی تبدیل می‌کند.",
            diagramHighlightStage = 3
        ),

        // === COMPRESSOR (5) ===
        QuizQuestion(
            id = "q07", category = QuizCategory.COMPRESSOR, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "وظیفه اصلی ردیف پره‌های ثابت (استاتور) در کمپرسور محوری چیست؟",
            optionsFa = listOf("کاهش فشار هوا", "تبدیل انرژی جنبشی هوا به فشار استاتیک و اصلاح زاویه جریان", "تزریق سوخت", "خنک‌کاری گازهای اگزوز"),
            correctIndex = 1,
            explanationFa = "استاتور با اثر دیفیوزر سرعت هوا را کاهش داده و فشار استاتیک را افزایش می‌دهد."
        ),
        QuizQuestion(
            id = "q08", category = QuizCategory.COMPRESSOR, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "پدیده برگشت نوسانی جریان و ناپایداری شدید در کمپرسور چه نام دارد؟",
            optionsFa = listOf("کاویتاسیون", "سرج (Surge)", "خزش حرارتی", "رزونانس"),
            correctIndex = 1,
            explanationFa = "سرج کمپرسور یک ناپایداری آیرودینامیکی خطرناک با برگشت نوسانی جریان هوا است."
        ),
        QuizQuestion(
            id = "q09", category = QuizCategory.COMPRESSOR, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.STAGE_DIAGRAM,
            promptFa = "در نمودار مراحل، بخش آبی تیره (مرحله ۲) چه وظیفه‌ای دارد؟",
            optionsFa = listOf("تخلیه گاز داغ", "فشرده‌سازی هوا پیش از ورود به محفظه احتراق", "سوخت‌رسانی به مشعل", "خنک‌کاری یاتاقان"),
            correctIndex = 1,
            explanationFa = "مرحله دوم کمپرسور محوری است که فشار هوا را به نسبت فشار طراحی افزایش می‌دهد.",
            diagramHighlightStage = 1
        ),
        QuizQuestion(
            id = "q10", category = QuizCategory.COMPRESSOR, difficulty = QuizDifficulty.PROFESSIONAL,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "آلودگی پره‌های کمپرسور (Fouling) چه اثری بر پارامترهای توربین در شرایط محیطی ثابت می‌گذارد؟",
            optionsFa = listOf("افزایش نسبت فشار و کاهش مصرف سوخت", "کاهش نسبت فشار، کاهش توان و افزایش نسبی دمای اگزوز", "حذف کامل نیاز به خنک‌کاری روغن", "کاهش دمای تخلیه کمپرسور در همه حالات"),
            correctIndex = 1,
            explanationFa = "رسوب روی ایرفویل‌ها راندمان فشرده‌سازی و دبی جرمی هوا را کاهش می‌دهد."
        ),
        QuizQuestion(
            id = "q11", category = QuizCategory.COMPRESSOR, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.TRUE_FALSE,
            promptFa = "پره‌های راهنمای ورودی متغیر (IGV) به کنترل دبی هوای ورودی و پیشگیری از استال در بارهای پایین کمک می‌کنند.",
            optionsFa = listOf("صحیح", "غلط"),
            correctIndex = 0,
            explanationFa = "صحیح. تنظیم زاویه IGV جریان ورودی به مراحل اولیه کمپرسور را بهینه می‌کند."
        ),

        // === COMBUSTION (5) ===
        QuizQuestion(
            id = "q12", category = QuizCategory.COMBUSTION, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "در چرخه برایتون ایده‌آل، احتراق درون محفظه احتراق در چه شرایطی انجام می‌شود؟",
            optionsFa = listOf("حجم ثابت", "فشار تقریباً ثابت", "دمای ثابت", "خلاء کامل"),
            correctIndex = 1,
            explanationFa = "محفظه احتراق توربین گازی یک فرآیند هم‌فشار (ایزوباریک) را با افت فشار جزئی شبیه‌سازی می‌کند."
        ),
        QuizQuestion(
            id = "q13", category = QuizCategory.COMBUSTION, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "هدف اصلی فناوری DLE در محفظه احتراق توربین‌هایی مانند SGT-600 چیست؟",
            optionsFa = listOf("افزایش دمای اگزوز", "کاهش آلاینده‌های NOx بدون تزریق آب یا بخار", "حذف کمپرسور", "افزایش مصرف سوخت"),
            correctIndex = 1,
            explanationFa = "فناوری Dry Low Emissions با پیش‌اختلاط سوخت و هوا دمای قله شعله و NOx را کاهش می‌دهد."
        ),
        QuizQuestion(
            id = "q14", category = QuizCategory.COMBUSTION, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "چرا تمام هوای خروجی کمپرسور مستقیماً برای سوزاندن سوخت مصرف نمی‌شود؟",
            optionsFa = listOf("به دلیل نبود اکسیژن کافی", "برای خنک‌کاری آستر و کاهش دمای گاز تا تحمل متالورژی توربین", "برای افزایش صدای خروجی", "برای سردکردن فیلتر ورودی"),
            correctIndex = 1,
            explanationFa = "دمای شعله استوکیومتری بسیار فراتر از تحمل سوپرآلیاژهای بخش توربین است."
        ),
        QuizQuestion(
            id = "q15", category = QuizCategory.COMBUSTION, difficulty = QuizDifficulty.PROFESSIONAL,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "سوپرهیت‌کردن گاز سوخت بالاتر از نقطه شبنم هیدروکربنی به چه منظوری انجام می‌شود؟",
            optionsFa = listOf("افزایش فشار ورودی هوا", "جلوگیری از تشکیل میعانات مایع در مسیر و آسیب حرارتی به نازل‌ها", "کاهش نیاز به روغن‌کاری", "کاهش سرعت روتور"),
            correctIndex = 1,
            explanationFa = "ورود قطرات مایع به نازل سوخت گازی موجب جهش حرارتی و تخریب قطعات داغ می‌شود."
        ),
        QuizQuestion(
            id = "q16", category = QuizCategory.COMBUSTION, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.TRUE_FALSE,
            promptFa = "وجود پخش دمایی شدید اگزوز (Exhaust Spread) می‌تواند نشان‌دهنده عدم توازن سوخت در مشعل‌ها باشد.",
            optionsFa = listOf("صحیح", "غلط"),
            correctIndex = 0,
            explanationFa = "صحیح. البته ابتدا باید سلامت ترموکوپل‌ها نیز در تحلیل در نظر گرفته شود."
        ),

        // === TURBINE (5) ===
        QuizQuestion(
            id = "q17", category = QuizCategory.TURBINE, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "چرا ارتفاع پره‌های بخش توربین از مرحله اول به سمت اگزوز افزایش می‌یابد؟",
            optionsFa = listOf("زیرا گاز هنگام انبساط و افت فشار حجم مخصوص بیشتری می‌گیرد", "برای کوچک‌تر کردن پوسته", "برای افزایش دمای یاتاقان", "برای کاهش راندمان"),
            correctIndex = 0,
            explanationFa = "با انبساط گاز در مراحل متوالی توربین، حجم آن زیاد شده و به سطح مقطع بزرگ‌تری نیاز است."
        ),
        QuizQuestion(
            id = "q18", category = QuizCategory.TURBINE, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "کاربرد اصلی پوشش سرامیکی TBC روی پره‌های مرحله اول توربین چیست؟",
            optionsFa = listOf("افزایش اصطکاک هوا", "عملکرد به‌عنوان سد حرارتی و محافظت از فلز پایه", "تولید جرقه احتراق", "افزایش ویسکوزیته روغن"),
            correctIndex = 1,
            explanationFa = "Thermal Barrier Coating اختلاف دمایی قابل‌توجهی بین گاز داغ و سوپرآلیاژ پره ایجاد می‌کند."
        ),
        QuizQuestion(
            id = "q19", category = QuizCategory.TURBINE, difficulty = QuizDifficulty.PROFESSIONAL,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "مکانیزم تغییر شکل آهسته و دائمی فلز پره توربین تحت تنش و دمای بالا در بلندمدت چیست؟",
            optionsFa = listOf("خزش (Creep)", "انجماد", "کاویتاسیون", "ایزولاسیون"),
            correctIndex = 0,
            explanationFa = "خزش (Creep) یکی از محدودیت‌های اصلی عمر طراحی پره‌های بخش داغ است."
        ),
        QuizQuestion(
            id = "q20", category = QuizCategory.TURBINE, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.STAGE_DIAGRAM,
            promptFa = "در نمودار مراحل، بخش بنفش (مرحله ۵) چه نقشی دارد؟",
            optionsFa = listOf("فشرده‌سازی هوا", "بازیابی جزئی فشار و هدایت ایمن گازهای خروجی (Exhaust Diffuser)", "تولید برق مستقیم", "فیلتراسیون روغن"),
            correctIndex = 1,
            explanationFa = "دیفیوزر اگزوز سرعت گازهای خروجی را کاهش داده و آن‌ها را به دودکش یا HRSG هدایت می‌کند.",
            diagramHighlightStage = 4
        ),
        QuizQuestion(
            id = "q21", category = QuizCategory.TURBINE, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.TRUE_FALSE,
            promptFa = "در مشخصات عمومی منتشرشده SGT-600، توربین قدرت آزاد دارای ۲ مرحله است.",
            optionsFa = listOf("صحیح", "غلط"),
            correctIndex = 0,
            explanationFa = "صحیح. طبق برگه مشخصات عمومی Siemens Energy، SGT-600 دارای ۲ مرحله توربین کمپرسور و ۲ مرحله توربین قدرت است."
        ),

        // === LUBRICATION & BEARINGS (5) ===
        QuizQuestion(
            id = "q22", category = QuizCategory.LUBRICATION_BEARINGS, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "وظیفه اصلی یاتاقان کف‌گرد (Thrust Bearing) در توربین گازی چیست؟",
            optionsFa = listOf("کاهش دمای اگزوز", "مهار نیروی محوری ناشی از اختلاف فشار سیال و حفظ موقعیت شفت", "تزریق سوخت به محفظه", "اندازه‌گیری سرعت"),
            correctIndex = 1,
            explanationFa = "اختلاف فشار کمپرسور و توربین نیروی محوری شدیدی ایجاد می‌کند که توسط یاتاقان Thrust مهار می‌شود."
        ),
        QuizQuestion(
            id = "q23", category = QuizCategory.LUBRICATION_BEARINGS, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "هدف از وجود پمپ روغن‌کاری اضطراری DC در سیستم روغن‌کاری چیست؟",
            optionsFa = listOf("افزایش توان خروجی توربین", "تأمین روغن‌کاری ایمن یاتاقان‌ها هنگام قطع کامل برق AC و توقف روتور", "شست‌وشوی کمپرسور", "گرم‌کردن گاز سوخت"),
            correctIndex = 1,
            explanationFa = "در زمان قطع برق، روتور تا توقف کامل همچنان می‌چرخد و بدون روغن‌کاری اضطراری آسیب شدید می‌بیند."
        ),
        QuizQuestion(
            id = "q24", category = QuizCategory.LUBRICATION_BEARINGS, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "مزیت استفاده از فیلترهای دوبلکس (Duplex Filter) در مدار روغن چیست؟",
            optionsFa = listOf("نیازی به تعویض المنت ندارد", "امکان تغییر مسیر و تعویض فیلتر بدون توقف توربین", "کاهش دمای اگزوز", "حذف پمپ کمکی"),
            correctIndex = 1,
            explanationFa = "در فیلتر دوبلکس دو محفظه موازی وجود دارد تا سرویس یکی در حین کار ممکن باشد."
        ),
        QuizQuestion(
            id = "q25", category = QuizCategory.LUBRICATION_BEARINGS, difficulty = QuizDifficulty.PROFESSIONAL,
            type = QuestionType.TRUE_FALSE,
            promptFa = "افزایش بیش از حد دمای روغن‌کاری معمولاً موجب کاهش ویسکوزیته روغن می‌شود.",
            optionsFa = listOf("صحیح", "غلط"),
            correctIndex = 0,
            explanationFa = "صحیح. افت ویسکوزیته ضخامت فیلم هیدرودینامیک روغن در یاتاقان را تضعیف می‌کند."
        ),
        QuizQuestion(
            id = "q26", category = QuizCategory.LUBRICATION_BEARINGS, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "وجود فیلم هیدرودینامیک روغن در یاتاقان ژورنال از چه پدیده‌ای جلوگیری می‌کند؟",
            optionsFa = listOf("گردش هوا در کمپرسور", "تماس مستقیم فلز محور با لایه بابیت یاتاقان", "تغییر دمای محیط", "احتراق در محفظه"),
            correctIndex = 1,
            explanationFa = "گوه روغنی هیدرودینامیک محور دوار را روی لایه‌ای نازک از روغن معلق نگه می‌دارد."
        ),

        // === AUXILIARY & CONTROL (5) ===
        QuizQuestion(
            id = "q27", category = QuizCategory.AUXILIARY_CONTROL, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "هدف از مرحله شست‌وشوی هوا (Purging) پیش از جرقه‌زنی در استارت توربین چیست؟",
            optionsFa = listOf("افزایش دمای اتاق فیلتر", "خارج‌کردن هرگونه سوخت باقیمانده برای پیشگیری از انفجار ناخواسته", "آزمایش رنگ اگزوز", "خنک‌کردن یاتاقان"),
            correctIndex = 1,
            explanationFa = "پرج هوای تازه ایمنی محفظه احتراق و دودکش را پیش از ورود سوخت تضمین می‌کند."
        ),
        QuizQuestion(
            id = "q28", category = QuizCategory.AUXILIARY_CONTROL, difficulty = QuizDifficulty.PROFESSIONAL,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "معماری حفاظتی رأی‌گیری ۲ از ۳ (2oo3) در سنسورهای حیاتی چه مزیتی دارد؟",
            optionsFa = listOf("ارزان‌تر از یک سنسور است", "کاهش تریپ کاذب در کنار حفظ اطمینان بالا هنگام خطای واقعی", "نیازی به کالیبراسیون ندارد", "توان خروجی را ۲ برابر می‌کند"),
            correctIndex = 1,
            explanationFa = "در 2oo3 خرابی یک سنسور منجر به توقف کاذب واحد نمی‌شود، در حالی که خطر واقعی توسط دو سنسور دیگر تشخیص داده می‌شود."
        ),
        QuizQuestion(
            id = "q29", category = QuizCategory.AUXILIARY_CONTROL, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "نقش اصلی شیر تخلیه میانی در آرایش ایمنی Double Block & Bleed چیست؟",
            optionsFa = listOf("افزایش فشار گاز سوخت", "ایزولاسیون کامل و تخلیه نشت احتمالی بین دو شیر قطع در زمان توقف", "تنظیم دور توربین قدرت", "خنک‌کاری کوپلینگ"),
            correctIndex = 1,
            explanationFa = "در صورت نشتی شیر اول، سوخت به جای ورود به محفظه احتراق از مسیر تخلیه میانی خارج می‌شود."
        ),
        QuizQuestion(
            id = "q30", category = QuizCategory.AUXILIARY_CONTROL, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.TRUE_FALSE,
            promptFa = "آیا تمام مدل‌های توربین گازی صنعتی از یک پیکربندی دقیقاً یکسان برای سیستم‌های جانبی استفاده می‌کنند؟",
            optionsFa = listOf("صحیح", "غلط"),
            correctIndex = 1,
            explanationFa = "غلط. پیکربندی سیستم‌های جانبی بسته به سازنده، مدل و نیاز سایت متفاوت است."
        ),
        QuizQuestion(
            id = "q31", category = QuizCategory.AUXILIARY_CONTROL, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.STAGE_DIAGRAM,
            promptFa = "در نمودار مراحل، بخش اول (آبی روشن) که فشار هوا را قبل از ورود به کمپرسور آرام می‌کند کدام است؟",
            optionsFa = listOf("ورودی هوا (Air Inlet)", "محفظه احتراق", "دیفیوزر اگزوز", "یاتاقان عقب"),
            correctIndex = 0,
            explanationFa = "مرحله اول دهانه ورودی هوا است که با فیلتراسیون و شکل زنگوله‌ای تلاطم جریان را به حداقل می‌رساند.",
            diagramHighlightStage = 0
        ),

        // === TROUBLESHOOTING (5) ===
        QuizQuestion(
            id = "q32", category = QuizCategory.TROUBLESHOOTING, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "اگر فشار روغن قبل از فیلتر دوبلکس طبیعی ولی بعد از فیلتر پایین باشد، محتمل‌ترین علت چیست؟",
            optionsFa = listOf("گرفتگی فیلتر روغن", "کم‌بودن دمای محیط", "خرابی دودکش اگزوز", "بازبودن IGV"),
            correctIndex = 0,
            explanationFa = "افت فشار زیاد دو طرف فیلتر (ΔP) نشانه گرفتگی المنت فیلتر روغن است."
        ),
        QuizQuestion(
            id = "q33", category = QuizCategory.TROUBLESHOOTING, difficulty = QuizDifficulty.PROFESSIONAL,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "افزایش همزمان دمای تمام یاتاقان‌ها به همراه دمای هدر روغن بیشتر به چه موضوعی اشاره دارد؟",
            optionsFa = listOf("خطای یک ترموکوپل اگزوز", "افت راندمان سیستم خنک‌کاری روغن (Oil Cooler)", "عدم تعادل کوپلینگ", "گرفتگی یک نازل سوخت"),
            correctIndex = 1,
            explanationFa = "افزایش عمومی دما در همه یاتاقان‌ها معمولاً منشأ مشترک در دمای روغن تغذیه دارد."
        ),
        QuizQuestion(
            id = "q34", category = QuizCategory.TROUBLESHOOTING, difficulty = QuizDifficulty.INTERMEDIATE,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "در تحلیل طیف فرکانسی ارتعاش، غالب‌بودن فرکانس 1X (برابر دور روتور) معمولاً نخستین نشانه چیست؟",
            optionsFa = listOf("گرفتگی فیلتر هوا", "نابالانسی جرم روتور (Unbalance)", "خرابی سنسور دما", "کاهش رطوبت محیط"),
            correctIndex = 1,
            explanationFa = "نابالانسی مکانیکی روتور عمدتاً ارتعاش هماهنگ با دور چرخش شفت (1X) ایجاد می‌کند."
        ),
        QuizQuestion(
            id = "q35", category = QuizCategory.TROUBLESHOOTING, difficulty = QuizDifficulty.BEGINNER,
            type = QuestionType.TRUE_FALSE,
            promptFa = "در شرایط اضطراری، بای‌پس کردن سیستم‌های حفاظتی توربین بدون مجوز رسمی سازنده قابل قبول است.",
            optionsFa = listOf("صحیح", "غلط"),
            correctIndex = 1,
            explanationFa = "غلط. بای‌پس حفاظت‌ها بدون رویه رسمی و مهندسی به شدت خطرناک و ممنوع است."
        ),
        QuizQuestion(
            id = "q36", category = QuizCategory.TROUBLESHOOTING, difficulty = QuizDifficulty.PROFESSIONAL,
            type = QuestionType.MULTIPLE_CHOICE,
            promptFa = "اگر تنها یک ترموکوپل اگزوز جهش ناگهانی نشان دهد در حالی که سنسورهای مجاور ثابت‌اند، اولین بررسی چیست؟",
            optionsFa = listOf("اورهال فوری کمپرسور", "احتمال خرابی یا دریفت همان ترموکوپل و مقایسه روند", "تخلیه مخزن روغن", "توقف اضطراری پمپ DC"),
            correctIndex = 1,
            explanationFa = "انحراف یک نقطه منفرد اغلب از خطای سنسور یا اتصال سیم‌بندی ناشی می‌شود و باید با نقاط مجاور مقایسه گردد."
        )
    )
}
