package com.example.data.content

import com.example.domain.model.LearningLevel
import com.example.domain.model.Lesson
import com.example.domain.model.LessonSection
import com.example.domain.model.TurbineComponentId

object LessonsContent {
    val all: List<Lesson> = listOf(
        // === BEGINNER LEVEL (7 LESSONS) ===
        Lesson(
            id = "l_beg_1",
            orderIndex = 1,
            level = LearningLevel.BEGINNER,
            titleFa = "آشنایی با توربین‌های گازی و کاربردهای صنعتی",
            titleEn = "Introduction to Industrial Gas Turbines",
            durationMinutes = 8,
            moduleTagFa = "مبانی توربین گازی",
            summaryFa = "درک نقش توربین گازی در تولید برق، ایستگاه‌های تقویت فشار گاز و انرژی مدرن.",
            objectivesFa = listOf(
                "تعریف دقیق توربین گازی احتراق داخلی",
                "شناخت ۳ بخش اصلی: کمپرسور، محفظه احتراق و توربین",
                "مقایسه کاربردهای نیروگاهی و درایو مکانیکی"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "توربین گازی چگونه انرژی تولید می‌کند؟",
                    bodyFa = "توربین گازی یک ماشین دوار احتراق داخلی پیوسته است که انرژی شیمیایی سوخت (معمولاً گاز طبیعی) را به انرژی مکانیکی چرخشی تبدیل می‌کند. برخلاف موتورهای رفت‌وبرگشتی، در توربین گازی فرآیندهای مکش، تراکم، احتراق و انبساط به طور همزمان و پیوسته در بخش‌های جداگانه‌ای انجام می‌شوند.",
                    bulletPointsFa = listOf(
                        "ورودی هوا (Air Inlet): هدایت هوای تمیز و آرام به کمپرسور",
                        "کمپرسور (Compressor): فشرده‌سازی هوا تا چندین برابر فشار محیط",
                        "محفظه احتراق (Combustion Chamber): سوختن مداوم سوخت در فشار بالا",
                        "توربین (Turbine): انبساط گاز داغ و استخراج کار مکانیکی"
                    )
                ),
                LessonSection(
                    headingFa = "مهم‌ترین کاربردهای صنعتی",
                    bodyFa = "توربین‌های گازی صنعتی به دلیل نسبت توان به وزن مناسب، راه‌اندازی سریع و قابلیت اطمینان بالا، در نیروگاه‌های سیکل ساده و ترکیبی، خطوط انتقال گاز (درایو کمپرسورهای گازی)، سکوهای نفت و گاز و سامانه‌های تولید همزمان برق و حرارت (CHP) به کار می‌روند."
                )
            ),
            keyTerms = listOf(
                "Gas Turbine" to "توربین گازی — موتور چرخشی احتراق مداوم",
                "Mechanical Drive" to "به‌کارگیری توان محور برای به حرکت درآوردن کمپرسور یا پمپ",
                "CHP" to "تولید همزمان برق و حرارت برای افزایش راندمان کل"
            ),
            relatedComponents = listOf(TurbineComponentId.AIR_INTAKE, TurbineComponentId.COMPRESSOR, TurbineComponentId.COMBUSTION_CHAMBER, TurbineComponentId.TURBINE_SECTION),
            reviewQuestionFa = "تفاوت اصلی فرآیند کار در توربین گازی نسبت به موتور پیستونی چیست؟",
            reviewAnswerFa = "در توربین گازی تمامی مراحل مکش، تراکم، احتراق و انبساط به صورت پیوسته و همزمان در اجزای مستقل انجام می‌شود.",
            nextLessonId = "l_beg_2"
        ),
        Lesson(
            id = "l_beg_2",
            orderIndex = 2,
            level = LearningLevel.BEGINNER,
            titleFa = "مبانی ترمودینامیک و چرخه برایتون",
            titleEn = "Thermodynamics & Brayton Cycle",
            durationMinutes = 11,
            moduleTagFa = "ترمودینامیک کاربردی",
            summaryFa = "بررسی چهار فرآیند اصلی چرخه برایتون روی نمودارهای T-s و P-v و عوامل مؤثر بر راندمان.",
            objectivesFa = listOf(
                "تشخیص چهار نقطه کلیدی چرخه (۱ تا ۴)",
                "درک تأثیر نسبت فشار و دمای ورودی توربین بر راندمان",
                "آشنایی با تفاوت چرخه ایده‌آل و واقعی"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "چهار فرآیند چرخه برایتون ایده‌آل",
                    bodyFa = "چرخه استاندارد هوایی توربین‌های گازی «چرخه برایتون» نام دارد که شامل دو فرآیند هم‌آنتروپی (ایزنتروپیک) و دو فرآیند هم‌فشار (ایزوباریک) است.",
                    formulaOrNote = "η_th ≈ 1 − (1 / r_p^((γ−1)/γ))  |  γ ≈ 1.4 برای هوا",
                    bulletPointsFa = listOf(
                        "۱ → ۲: تراکم آدیاباتیک و برگشت‌پذیر در کمپرسور (افزایش فشار و دما)",
                        "۲ → ۳: افزودن حرارت در فشار ثابت داخل محفظه احتراق",
                        "۳ → ۴: انبساط در توربین و تولید کار مکانیکی",
                        "۴ → ۱: دفع حرارت به محیط در فشار ثابت (در سیکل باز، تخلیه اگزوز)"
                    )
                ),
                LessonSection(
                    headingFa = "تلفات در چرخه واقعی",
                    bodyFa = "در شرایط واقعی صنعتی، اصطکاک جریان، انتقال حرارت، افت فشار فیلتر ورودی و محفظه احتراق و همچنین راندمان زیر ۱۰۰٪ کمپرسور و توربین باعث کاهش راندمان نسبت به مقدار ایده‌آل می‌شود. به همین دلیل کنترل آلودگی کمپرسور و افزایش کنترل‌شده نسبت فشار بسیار حیاتی است."
                )
            ),
            keyTerms = listOf(
                "Pressure Ratio (r_p)" to "نسبت فشار خروجی به ورودی کمپرسور (P2/P1)",
                "TIT" to "Turbine Inlet Temperature — دمای گاز هنگام ورود به مرحله اول توربین",
                "Open Cycle" to "سیکل باز که در آن هوا از محیط مکیده و از اگزوز خارج می‌شود"
            ),
            relatedComponents = listOf(TurbineComponentId.COMPRESSOR, TurbineComponentId.COMBUSTION_CHAMBER, TurbineComponentId.TURBINE_SECTION, TurbineComponentId.EXHAUST),
            reviewQuestionFa = "در چرخه برایتون ایده‌آل، حرارت در چه فرآیندی به سیال اضافه می‌شود؟",
            reviewAnswerFa = "در فرآیند فشار ثابت (ایزوباریک) بین نقاط ۲ تا ۳ درون محفظه احتراق.",
            nextLessonId = "l_beg_3"
        ),
        Lesson(
            id = "l_beg_3",
            orderIndex = 3,
            level = LearningLevel.BEGINNER,
            titleFa = "اصول عملکرد کمپرسور محوری",
            titleEn = "Axial Compressor Fundamentals",
            durationMinutes = 10,
            moduleTagFa = "بخش سرد",
            summaryFa = "چگونه ردیف‌های متوالی پره‌های دوار و ثابت هوا را فشرده می‌کنند و پدیده سرج چیست؟",
            objectivesFa = listOf(
                "درک نقش پره‌های روتور و استاتور در افزایش فشار",
                "شناخت اهمیت پره‌های راهنمای ورودی (IGV)",
                "آشنایی با مفهوم استال و سرج کمپرسور"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "هر مرحله کمپرسور چگونه کار می‌کند؟",
                    bodyFa = "در یک کمپرسور محوری، جریان هوا موازی با محور شفت حرکت می‌کند. در هر مرحله، ردیف روتور روی هوا کار انجام داده و سرعت مطلق و انرژی آن را بالا می‌برد؛ سپس ردیف استاتور مانند یک دیفیوزر سرعت را کاهش می‌دهد و آن را به افزایش فشار استاتیک تبدیل می‌کند."
                ),
                LessonSection(
                    headingFa = "ناپایداری‌های مهم: استال و سرج",
                    bodyFa = "اگر زاویه برخورد جریان هوا به پره‌ها بیش از حد شود (مثلاً به دلیل آلودگی پره‌ها یا افت ناگهانی دبی در راه‌اندازی)، جریان از سطح ایرفویل جدا شده و «استال» رخ می‌دهد. تشدید آن می‌تواند به «سرج» منجر شود که برگشت نوسانی جریان و واردآمدن تنش شدید به توربین است."
                )
            ),
            keyTerms = listOf(
                "Rotor Stage" to "ردیف پره‌های دوار متصل به شفت کمپرسور",
                "Stator Stage" to "ردیف پره‌های ثابت متصل به پوسته کمپرسور",
                "Compressor Surge" to "ناپایداری شدید و برگشت نوسانی جریان هوا در کمپرسور"
            ),
            relatedComponents = listOf(TurbineComponentId.COMPRESSOR, TurbineComponentId.COMPRESSOR_ROTOR, TurbineComponentId.COMPRESSOR_STATOR),
            reviewQuestionFa = "وظیفه اصلی ردیف پره‌های استاتور در کمپرسور محوری چیست؟",
            reviewAnswerFa = "تبدیل انرژی جنبشی هوا به فشار استاتیک و اصلاح زاویه جریان برای ورود صحیح به روتور بعدی.",
            nextLessonId = "l_beg_4"
        ),
        Lesson(
            id = "l_beg_4",
            orderIndex = 4,
            level = LearningLevel.BEGINNER,
            titleFa = "اصول احتراق در توربین‌های گازی",
            titleEn = "Combustion Principles",
            durationMinutes = 9,
            moduleTagFa = "بخش داغ",
            summaryFa = "نحوه تثبیت شعله، تقسیم جریان هوا به اولیه و رقیق‌ساز و فناوری احتراق کم‌آلاینده DLE.",
            objectivesFa = listOf(
                "شناخت انواع محفظه احتراق (Can, Can-Annular, Annular)",
                "درک نقش هوای اولیه، ثانویه و رقیق‌کننده",
                "آشنایی با مفهوم احتراق خشک کم‌آلاینده (DLE)"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "چرا تمام هوا در احتراق شرکت نمی‌کند؟",
                    bodyFa = "دمای استوکیومتری شعله از تحمل متالورژیکی پره‌های توربین بسیار بالاتر است. بنابراین تنها بخشی از هوای خروجی کمپرسور مستقیماً در احتراق استفاده می‌شود و بخش عمده آن برای خنک‌کاری آستر (Liner) و رقیق‌سازی گازها به کار می‌رود."
                ),
                LessonSection(
                    headingFa = "احتراق DLE چیست؟",
                    bodyFa = "در سامانه‌های DLE (Dry Low Emissions)، سوخت و هوا پیش از ورود به منطقه شعله به شکل یکنواخت پیش‌اختلاط (Premix) می‌شوند تا احتراق رقیق‌تر انجام گیرد و تشکیل آلاینده NOx بدون نیاز به تزریق آب یا بخار به حداقل برسد."
                )
            ),
            keyTerms = listOf(
                "Annular Combustor" to "محفظه احتراق حلقوی یکپارچه پیرامون شفت",
                "Premix" to "پیش‌اختلاط سوخت و هوا برای یکنواختی دما",
                "NOx" to "اکسیدهای نیتروژن تولیدشده در دماهای بالای شعله"
            ),
            relatedComponents = listOf(TurbineComponentId.COMBUSTION_CHAMBER, TurbineComponentId.FUEL_INJECTION),
            reviewQuestionFa = "هدف اصلی هوای رقیق‌کننده (Dilution Air) در محفظه احتراق چیست؟",
            reviewAnswerFa = "کاهش و یکنواخت‌سازی دمای گازهای داغ تا سطح قابل تحمل توسط متالورژی بخش توربین.",
            nextLessonId = "l_beg_5"
        ),
        Lesson(
            id = "l_beg_5",
            orderIndex = 5,
            level = LearningLevel.BEGINNER,
            titleFa = "مبانی انبساط در توربین و بخش اگزوز",
            titleEn = "Turbine Expansion & Exhaust Fundamentals",
            durationMinutes = 9,
            moduleTagFa = "بخش داغ",
            summaryFa = "نحوه تبدیل انرژی گازهای داغ به گشتاور، خنک‌کاری پره‌ها و اهمیت دیفیوزر اگزوز.",
            objectivesFa = listOf(
                "شناخت نقش نازل راهنمای ثابت (NGV) و پره دوار",
                "درک علت افزایش شعاع پره‌ها در مراحل انتهایی توربین",
                "آشنایی با مفهوم پوشش سد حرارتی (TBC)"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "چرا مسیر توربین واگراست؟",
                    bodyFa = "برخلاف کمپرسور که حجم هوا با تراکم کوچک می‌شود، در توربین با کاهش فشار در هر مرحله حجم مخصوص گازها به شدت افزایش می‌یابد. لذا ارتفاع پره‌ها و سطح مقطع عبور جریان از مرحله اول تا آخر افزایش پیدا می‌کند."
                ),
                LessonSection(
                    headingFa = "دوام در محیط بسیار داغ",
                    bodyFa = "پره‌های ردیف اول توربین معمولاً از سوپرآلیاژهای پایه نیکل ساخته شده و از خنک‌کاری داخلی، خنک‌کاری لایه‌ای (Film Cooling) و پوشش سرامیکی سد حرارتی (TBC) بهره می‌برند."
                )
            ),
            keyTerms = listOf(
                "NGV" to "Nozzle Guide Vane — پره راهنمای ثابت ورودی توربین",
                "TBC" to "Thermal Barrier Coating — پوشش سرامیکی عایق حرارتی پره‌ها",
                "Exhaust Diffuser" to "مجرای واگرای خروجی برای بازیابی فشار استاتیک"
            ),
            relatedComponents = listOf(TurbineComponentId.TURBINE_SECTION, TurbineComponentId.TURBINE_BLADES, TurbineComponentId.EXHAUST),
            reviewQuestionFa = "چرا ارتفاع پره‌های توربین از مرحله اول به سمت اگزوز افزایش می‌یابد؟",
            reviewAnswerFa = "زیرا گازهای داغ هنگام انبساط و کاهش فشار، حجم مخصوص بیشتری پیدا می‌کنند.",
            nextLessonId = "l_beg_6"
        ),
        Lesson(
            id = "l_beg_6",
            orderIndex = 6,
            level = LearningLevel.BEGINNER,
            titleFa = "آشنایی پایه با سیستم‌های جانبی توربین گازی",
            titleEn = "Basic Auxiliary Systems Overview",
            durationMinutes = 8,
            moduleTagFa = "سیستم‌های جانبی",
            summaryFa = "نقش حیاتی روغن‌کاری، سوخت‌رسانی، استارت، خنک‌کاری و کنترل در بهره‌برداری ایمن.",
            objectivesFa = listOf(
                "درک علت وابستگی عملکرد توربین به سیستم‌های پشتیبان",
                "شناسایی ۵ گروه اصلی سیستم‌های جانبی",
                "درک اهمیت سیستم روغن‌کاری اضطراری هنگام توقف"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "توربین به تنهایی کار نمی‌کند",
                    bodyFa = "برای راه‌اندازی، تثبیت عملکرد و خاموش‌شدن ایمن توربین گازی، پنج سامانه جانبی اصلی همکاری دارند: سیستم روغن‌کاری، سیستم سوخت، سیستم استارت، سیستم خنک‌کاری و سیستم کنترل و حفاظت."
                ),
                LessonSection(
                    headingFa = "تنوع در مدل‌های مختلف",
                    bodyFa = "پیکربندی این سیستم‌ها (برای مثال نوع پمپ استارت یا مشترک‌بودن مخزن روغن با ژنراتور/کمپرسور) در مدل‌های مختلف سازندگان متفاوت است و همیشه باید طبق نقشه‌های P&ID اختصاصی هر واحد بررسی شود."
                )
            ),
            keyTerms = listOf(
                "P&ID" to "Piping and Instrumentation Diagram — نقشه فرآیندی و ابزار دقیق",
                "Purging" to "تخلیه هوای داخل محفظه پیش از جرقه‌زنی برای ایمنی"
            ),
            relatedComponents = listOf(TurbineComponentId.LUBRICATION, TurbineComponentId.FUEL_INJECTION, TurbineComponentId.BEARINGS),
            reviewQuestionFa = "چرا پس از توقف اضطراری توربین، پمپ روغن‌کاری کمکی یا اضطراری همچنان باید فعال بماند؟",
            reviewAnswerFa = "برای تأمین روغن‌کاری و دفع حرارت پسماند یاتاقان‌ها تا توقف کامل شفت و خنک‌شدن روتور.",
            nextLessonId = "l_beg_7"
        ),
        Lesson(
            id = "l_beg_7",
            orderIndex = 7,
            level = LearningLevel.BEGINNER,
            titleFa = "ساختار و اجزای کلیدی Siemens SGT-600",
            titleEn = "SGT-600 Architecture Overview",
            durationMinutes = 10,
            moduleTagFa = "مدل مرجع SGT-600",
            summaryFa = "مرور تاییدشده و علمی معماری دومحوره توربین صنعتی زیمنس SGT-600.",
            objectivesFa = listOf(
                "تسلط بر تفاوت محور مولد گاز و محور توربین قدرت",
                "یادگیری مشخصات عمومی منتشرشده SGT-600",
                "تمایز بین داده‌های عمومی تاییدشده و مقادیر نیازمند سند OEM"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "طراحی دومحوره (Twin-Shaft)",
                    bodyFa = "در SGT-600، توربین کمپرسور ۲ مرحله‌ای به کمپرسور محوری ۱۰ مرحله‌ای متصل است و بخش «مولد گاز» (Gas Generator) را تشکیل می‌دهد. پشت آن، توربین قدرت آزاد ۲ مرحله‌ای روی شفت مستقل قرار می‌گیرد که به طور مستقیم با بار (کمپرسور گاز یا ژنراتور از طریق گیربکس) کوپل می‌شود.",
                    formulaOrNote = "مشخصات عمومی ISO: توان ≈ 24.7 MW | نسبت فشار ≈ 14:1 | دمای اگزوز ≈ 543°C"
                )
            ),
            keyTerms = listOf(
                "Gas Generator" to "مجموعه کمپرسور + محفظه احتراق + توربین محرک کمپرسور",
                "Power Turbine" to "توربین آزاد خروجی که توان نهایی بار را تولید می‌کند"
            ),
            relatedComponents = listOf(TurbineComponentId.COMPRESSOR, TurbineComponentId.COMBUSTION_CHAMBER, TurbineComponentId.TURBINE_SECTION),
            reviewQuestionFa = "مزیت اصلی طراحی دومحوره در SGT-600 برای درایو کمپرسورهای گاز چیست؟",
            reviewAnswerFa = "تغییرپذیری دور توربین قدرت متناسب با بار خط لوله بدون اجبار به کاهش شدید دور مولد گاز.",
            nextLessonId = "l_pro_1"
        ),

        // === PROFESSIONAL LEVEL (7 LESSONS) ===
        Lesson(
            id = "l_pro_1",
            orderIndex = 8,
            level = LearningLevel.PROFESSIONAL,
            titleFa = "معماری صنعتی: مقایسه توربین تک‌محوره و دومحوره",
            titleEn = "Single-Shaft vs Twin-Shaft Architecture",
            durationMinutes = 12,
            moduleTagFa = "مهندسی تخصصی",
            summaryFa = "تحلیل عملکرد بار جزئی، پاسخ گذرا، گشتاور استارت و انتخاب کاربرد مناسب.",
            objectivesFa = listOf(
                "مقایسه منحنی‌های گشتاور-سرعت در دو معماری",
                "درک علت برتری دومحوره در درایو مکانیکی",
                "بررسی ویژگی‌های تک‌محوره در نیروگاه‌های برق"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "رفتار بار جزئی و گشتاور راه‌اندازی",
                    bodyFa = "در توربین دومحوره هنگام استارت، تنها شفت مولد گاز باید به سرعت خودپایدار برسد و بار سنگین محور قدرت مانعی برای شتاب‌گیری ایجاد نمی‌کند. در مقابل، در توربین تک‌محوره اینرسی بالای شفت مشترک در هنگام افت ناگهانی بار نیروگاهی به حفظ فرکانس شبکه کمک می‌کند."
                )
            ),
            keyTerms = listOf(
                "Part-Load Efficiency" to "راندمان در بارهای کمتر از توان نامی",
                "Inertia" to "اینرسی دورانی محور در برابر تغییرات ناگهانی بار"
            ),
            relatedComponents = listOf(TurbineComponentId.COMPRESSOR_ROTOR, TurbineComponentId.TURBINE_ROTOR),
            reviewQuestionFa = "در کاربردهای درایو مکانیکی با سرعت متغیر کدام معماری انعطاف بیشتری دارد؟",
            reviewAnswerFa = "معماری دومحوره (Twin-Shaft) به دلیل استقلال مکانیکی توربین قدرت.",
            nextLessonId = "l_pro_2"
        ),
        Lesson(
            id = "l_pro_2",
            orderIndex = 9,
            level = LearningLevel.PROFESSIONAL,
            titleFa = "اجزای مکانیکی، تنش‌ها و دینامیک روتور",
            titleEn = "Mechanical Components & Rotor Dynamics",
            durationMinutes = 13,
            moduleTagFa = "مهندسی مکانیک",
            summaryFa = "بررسی سرعت بحرانی، تعادل دینامیکی، انبساط حرارتی پوسته و خستگی پره‌ها.",
            objectivesFa = listOf(
                "درک مفهوم سرعت بحرانی (Critical Speed)",
                "آشنایی با راهکارهای مهار انبساط حرارتی",
                "تحلیل مکانیزم‌های تخریب خزش و خستگی"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "سرعت بحرانی و عبور سریع در شتاب‌گیری",
                    bodyFa = "هر محور دوار دارای فرکانس‌های طبیعی خمشی است. هنگام راه‌اندازی و توقف، سامانه کنترل طوری برنامه‌ریزی می‌شود که روتور با شتاب مناسب از نواحی سرعت بحرانی عبور کند تا تشدید ارتعاشی (Resonance) به یاتاقان‌ها آسیب نزند."
                )
            ),
            keyTerms = listOf(
                "Critical Speed" to "دوری که با فرکانس طبیعی خمشی روتور برابر می‌شود",
                "Creep" to "تغییر شکل تدریجی فلز در دما و تنش ثابت طولانی‌مدت"
            ),
            relatedComponents = listOf(TurbineComponentId.TURBINE_ROTOR, TurbineComponentId.TURBINE_BLADES, TurbineComponentId.BEARINGS),
            reviewQuestionFa = "چرا باید از کار مداوم توربین روی سرعت بحرانی پرهیز کرد؟",
            reviewAnswerFa = "برای جلوگیری از تشدید ارتعاشات (Resonance) و آسیب شدید مکانیکی به روتور و یاتاقان‌ها.",
            nextLessonId = "l_pro_3"
        ),
        Lesson(
            id = "l_pro_3",
            orderIndex = 10,
            level = LearningLevel.PROFESSIONAL,
            titleFa = "سیستم‌های یاتاقان ژورنال و کف‌گرد (Thrust)",
            titleEn = "Journal & Thrust Bearing Systems",
            durationMinutes = 11,
            moduleTagFa = "مکانیک و تریبالوژی",
            summaryFa = "عملکرد فیلم هیدرودینامیک روغن، لایه بابیت و پایش جابه‌جایی محوری.",
            objectivesFa = listOf(
                "تمایز بین بار شعاعی و محوری در توربین گازی",
                "درک مکانیزم گوه روغنی (Hydrodynamic Wedge)",
                "آشنایی با روش‌های پایش دما و ارتعاش یاتاقان"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "بار محوری بسیار بزرگ روتور",
                    bodyFa = "اختلاف فشار گسترده میان بخش‌های کمپرسور و توربین باعث ایجاد نیروی محوری بزرگی بر روی شفت می‌شود. یاتاقان کف‌گرد (Tilting-Pad Thrust Bearing) این نیرو را با توزیع متوازن روی پدهای چرخشی مهار می‌کند."
                )
            ),
            keyTerms = listOf(
                "Hydrodynamic Film" to "لایه نازک پرفشار روغن که مانع تماس فلز با فلز می‌شود",
                "Babbitt" to "آلیاژ نرم روکش پدهای یاتاقان برای محافظت از شفت"
            ),
            relatedComponents = listOf(TurbineComponentId.BEARINGS, TurbineComponentId.LUBRICATION),
            reviewQuestionFa = "نقش اصلی یاتاقان کف‌گرد (Thrust Bearing) چیست؟",
            reviewAnswerFa = "جذب نیروی محوری (Axial Thrust) ناشی از اختلاف فشار سیال و حفظ موقعیت محوری شفت.",
            nextLessonId = "l_pro_4"
        ),
        Lesson(
            id = "l_pro_4",
            orderIndex = 11,
            level = LearningLevel.PROFESSIONAL,
            titleFa = "طراحی و بهره‌برداری سیستم روغن‌کاری صنعتی",
            titleEn = "Industrial Lubrication Oil System",
            durationMinutes = 12,
            moduleTagFa = "سیستم‌های جانبی تخصصی",
            summaryFa = "آرایش پمپ‌های اصلی، کمکی و اضطراری، خنک‌کاری، فیلتراسیون دوبلکس و آنالیز روغن.",
            objectivesFa = listOf(
                "شناخت وظایف سه‌گانه روغن: روان‌کاری، خنک‌کاری و پاک‌سازی",
                "درک اهمیت وجود پمپ اضطراری DC",
                "آشنایی با نشانه‌های اکسیداسیون، آب‌گرفتگی و آلودگی ذرات"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "چرخه روغن از مخزن تا بازگشت",
                    bodyFa = "در مدار روغن‌کاری صنعتی، پمپ اصلی فشار را تأمین کرده و شیر تنظیم فشار (Pressure Regulator) فشار هدر را پایدار نگه می‌دارد. پس از عبور از مبدل حرارتی و فیلترهای دوبلکس (قابل تعویض در حین کار)، روغن به یاتاقان‌ها تزریق شده و با جریان ثقلی به مخزن برمی‌گردد."
                )
            ),
            keyTerms = listOf(
                "Duplex Filter" to "فیلتر دوتایی با قابلیت تغییر مسیر جریان بدون توقف توربین",
                "Rundown Tank / DC Pump" to "تأمین روغن‌کاری ایمن هنگام قطع برق AC در زمان توقف"
            ),
            relatedComponents = listOf(TurbineComponentId.LUBRICATION, TurbineComponentId.BEARINGS),
            reviewQuestionFa = "چرا از فیلترهای دوبلکس در مسیر روغن‌کاری توربین استفاده می‌شود؟",
            reviewAnswerFa = "تا هنگام گرفتگی یک کارتریج بتوان بدون خاموش‌کردن توربین جریان را به شاخه تمیز منتقل کرد.",
            nextLessonId = "l_pro_5"
        ),
        Lesson(
            id = "l_pro_5",
            orderIndex = 12,
            level = LearningLevel.PROFESSIONAL,
            titleFa = "سیستم سوخت‌رسانی، آماده‌سازی و کنترل احتراق",
            titleEn = "Fuel Conditioning & Control Systems",
            durationMinutes = 11,
            moduleTagFa = "سوخت و احتراق",
            summaryFa = "الزامات تمیزی و گرمایش گاز سوخت (Superheat)، اسکرابرها و شیرهای قطع اضطراری.",
            objectivesFa = listOf(
                "درک علت حذف قطرات مایع و ذرات جامد از گاز سوخت",
                "آشنایی با مفهوم دمای نقطه شبنم هیدروکربنی",
                "درک منطق دوتایی قطع ایمن (Block & Bleed)"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "اهمیت آماده‌سازی سوخت",
                    bodyFa = "وجود قطرات مایع در سوخت گازی باعث تغییر ناگهانی انرژی حرارتی و آسیب شدید حرارتی به نازل‌ها و پره‌های توربین می‌شود. استفاده از اسکرابر، فیلتر دقیق و گرم‌کن گاز (برای ایجاد سوپرهیت بالای نقطه شبنم) از الزامات متداول در ایستگاه‌هاست."
                )
            ),
            keyTerms = listOf(
                "Superheat" to "افزایش دمای گاز سوخت بالاتر از نقطه شبنم برای جلوگیری از میعان",
                "Double Block & Bleed" to "آرایش دو شیر قطع و یک شیر تخلیه میانی برای ایزولاسیون ایمن"
            ),
            relatedComponents = listOf(TurbineComponentId.FUEL_INJECTION, TurbineComponentId.COMBUSTION_CHAMBER),
            reviewQuestionFa = "وجود میعانات مایع در گاز سوخت چه خطری دارد؟",
            reviewAnswerFa = "ایجاد جهش ناگهانی گرما، شعله ناپایدار و آسیب حرارتی شدید به آستر و پره‌های توربین.",
            nextLessonId = "l_pro_6"
        ),
        Lesson(
            id = "l_pro_6",
            orderIndex = 13,
            level = LearningLevel.PROFESSIONAL,
            titleFa = "اصول کنترل، ابزار دقیق و حفاظت توربین",
            titleEn = "Control, Instrumentation & Protection Logic",
            durationMinutes = 12,
            moduleTagFa = "کنترل و حفاظت",
            summaryFa = "منطق رأی‌گیری سنسورها (2oo3)، پایش ارتعاش، دما و سرعت و تفاوت آلارم با تریپ.",
            objectivesFa = listOf(
                "شناخت حلقه‌های اصلی کنترل سرعت و دمای اگزوز",
                "درک مفهوم منطق ایمنی ۲ از ۳ (2oo3 Voting)",
                "تمایز بین Alarm، Load Shed و Emergency Trip"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "حفاظت قابل اطمینان بدون تریپ کاذب",
                    bodyFa = "برای جلوگیری از توقف ناخواسته ناشی از خرابی یک سنسور و همچنین تضمین قطع ایمن هنگام خطر واقعی، بسیاری از سیگنال‌های حفاظتی حیاتی مانند بیش‌دور (Overspeed) از معماری افزونه و رأی‌گیری ۲ از ۳ (2oo3) استفاده می‌کنند."
                )
            ),
            keyTerms = listOf(
                "2oo3 Voting" to "صدور فرمان حفاظت در صورت فعال‌شدن حداقل ۲ سنسور از ۳ سنسور",
                "Overspeed Protection" to "حفاظت مستقل برای جلوگیری از آسیب گریز از مرکز به روتور"
            ),
            relatedComponents = listOf(TurbineComponentId.EXHAUST, TurbineComponentId.BEARINGS, TurbineComponentId.TURBINE_ROTOR),
            reviewQuestionFa = "مزیت معماری 2oo3 نسبت به یک سنسور منفرد چیست؟",
            reviewAnswerFa = "کاهش تریپ کاذب ناشی از خطای یک سنسور در کنار حفظ ایمنی بالا در خطرات واقعی.",
            nextLessonId = "l_pro_7"
        ),
        Lesson(
            id = "l_pro_7",
            orderIndex = 14,
            level = LearningLevel.PROFESSIONAL,
            titleFa = "مفاهیم نگهداری، پایش وضعیت و عیب‌یابی سیستماتیک",
            titleEn = "Predictive Maintenance & Systematic Diagnostics",
            durationMinutes = 13,
            moduleTagFa = "نگهداری و عیب‌یابی",
            summaryFa = "تحلیل روند (Trend Analysis)، بورسکوپی، آنالیز روغن و رویکرد مهندسی در ریشه‌یابی عیب.",
            objectivesFa = listOf(
                "درک اهمیت مقایسه داده‌های فعلی با خط مبنا (Baseline)",
                "آشنایی با ابزارهای پایش وضعیت (CBM)",
                "پیروی از روش ایمن و سیستماتیک هنگام تحلیل خطا"
            ),
            sections = listOf(
                LessonSection(
                    headingFa = "عیب‌یابی مبتنی بر روند و شواهد",
                    bodyFa = "یک تغییر تدریجی در دمای اگزوز، فشار تخلیه کمپرسور یا سطح ارتعاش پیش از عبور از حد آلارم می‌تواند نشانه‌گذار عیب در حال شکل‌گیری باشد. مقایسه روند تاریخی با شرایط مرجع محیطی (Ambient Corrected) اساس تشخیص مهندسی صحیح است."
                ),
                LessonSection(
                    headingFa = "هشدار ایمنی و محدوده آموزشی",
                    bodyFa = "هرگونه اقدام عملیاتی، توقف، بازرسی یا تغییر تنظیمات باید منحصراً بر اساس مستندات رسمی سازنده و مجوزهای ایمنی سایت انجام شود. هرگز نباید سیستم‌های حفاظتی را بدون تایید مهندسی غیرفعال یا بای‌پس کرد."
                )
            ),
            keyTerms = listOf(
                "CBM" to "Condition-Based Maintenance — نگهداری مبتنی بر وضعیت واقعی تجهیز",
                "Exhaust Spread" to "اختلاف بین بیشترین و کمترین دمای ترموکوپل‌های اگزوز"
            ),
            relatedComponents = listOf(TurbineComponentId.EXHAUST, TurbineComponentId.COMPRESSOR, TurbineComponentId.BEARINGS, TurbineComponentId.LUBRICATION),
            reviewQuestionFa = "مهم‌ترین مزیت تحلیل روند (Trend Analysis) در پایش وضعیت چیست؟",
            reviewAnswerFa = "شناسایی زودهنگام افت عملکرد یا عیب‌های تدریجی پیش از رسیدن به حد آلارم یا تریپ.",
            nextLessonId = null
        )
    )

    fun byId(id: String): Lesson? = all.find { it.id == id }
    fun byLevel(level: LearningLevel): List<Lesson> = all.filter { it.level == level }
}
