package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SettingsInputComponent
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.SettingsInputComponent
import androidx.compose.material.icons.outlined.ViewInAr
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.screens.AuxiliarySystemsScreen
import com.example.ui.screens.AxialCompressorScreen
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearningHubScreen
import com.example.ui.screens.LessonDetailScreen
import com.example.ui.screens.PhenomenaOverviewScreen
import com.example.ui.screens.PhenomenonDetailScreen
import com.example.ui.screens.ProfileProgressScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SimulatorScreen
import com.example.ui.screens.TroubleshootingScreen
import com.example.ui.screens.TurbineCatalogScreen
import com.example.ui.screens.TurbineDetailScreen
import com.example.ui.screens.Viewer3DScreen
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GasTurbineAcademyTheme
import com.example.ui.theme.LocalTurbineColors
import com.example.ui.viewmodel.AcademyViewModel

object Routes {
    const val HOME = "home"
    const val TURBINES = "turbines"
    const val TURBINE_DETAIL = "turbine_detail/{id}"
    const val AXIAL_COMPRESSOR = "axial_compressor"
    const val VIEWER_3D = "viewer_3d"
    const val COURSES = "courses"
    const val LESSON_DETAIL = "lesson_detail/{id}"
    const val AUXILIARY = "auxiliary"
    const val TROUBLESHOOTING = "troubleshooting"
    const val SIMULATOR = "simulator"
    const val EXAMS = "exams"
    const val PROFILE = "profile"
    const val SETTINGS = "settings"
    const val SEARCH = "search"
    const val BOOKMARKS = "bookmarks"
    const val PHENOMENA = "phenomena"
    const val PHENOMENON_DETAIL = "phenomenon_detail/{id}"

    fun turbineDetail(id: String) = "turbine_detail/$id"
    fun lessonDetail(id: String) = "lesson_detail/$id"
    fun phenomenonDetail(storageId: String) = "phenomenon_detail/$storageId"
}

private data class BottomNavTab(
    val route: String,
    val labelFa: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val mainTabs = listOf(
    BottomNavTab(Routes.HOME, "خانه", Icons.Filled.Home, Icons.Outlined.Home),
    BottomNavTab(Routes.TURBINES, "توربین‌ها", Icons.Filled.SettingsInputComponent, Icons.Outlined.SettingsInputComponent),
    BottomNavTab(Routes.VIEWER_3D, "سه‌بعدی", Icons.Filled.ViewInAr, Icons.Outlined.ViewInAr),
    BottomNavTab(Routes.COURSES, "آموزش", Icons.Filled.School, Icons.Outlined.School),
    BottomNavTab(Routes.PROFILE, "حساب من", Icons.Filled.Person, Icons.Outlined.Person)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: AcademyViewModel = viewModel()
            val settings by vm.settings.collectAsStateWithLifecycle()

            GasTurbineAcademyTheme(
                darkTheme = settings.isDarkTheme,
                fontScale = settings.fontScale
            ) {
                GasTurbineAcademyApp(vm = vm)
            }
        }
    }
}

@Composable
private fun GasTurbineAcademyApp(vm: AcademyViewModel) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showMainChrome = currentRoute in mainTabs.map { it.route }

    val settings by vm.settings.collectAsStateWithLifecycle()
    val progressMap by vm.lessonProgressMap.collectAsStateWithLifecycle()
    val quizAttempts by vm.quizAttempts.collectAsStateWithLifecycle()
    val recentActivities by vm.recentActivities.collectAsStateWithLifecycle()
    val bookmarks by vm.bookmarks.collectAsStateWithLifecycle()
    val simInputs by vm.simInputs.collectAsStateWithLifecycle()
    val simOutputs by vm.simOutputs.collectAsStateWithLifecycle()
    val simHistory by vm.simHistory.collectAsStateWithLifecycle()
    val activeQuiz by vm.activeQuiz.collectAsStateWithLifecycle()
    val focus3DComponent by vm.focus3DComponent.collectAsStateWithLifecycle()

    val extra = LocalTurbineColors.current

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = extra.bgDeep,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (showMainChrome && !useNavRail) {
                    NavigationBar(
                        containerColor = if (extra.isDark) Color(0xFF0A1B30) else MaterialTheme.colorScheme.surface,
                        windowInsets = WindowInsets.navigationBars,
                        tonalElevation = 6.dp
                    ) {
                        mainTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.labelFa
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.labelFa,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = CyanAccent,
                                    selectedTextColor = CyanAccent,
                                    indicatorColor = ElectricBlue.copy(alpha = 0.22f),
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showMainChrome && useNavRail) {
                    NavigationRail(
                        containerColor = if (extra.isDark) Color(0xFF0A1B30) else MaterialTheme.colorScheme.surface,
                        modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
                    ) {
                        mainTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.labelFa
                                    )
                                },
                                label = {
                                    Text(tab.labelFa, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = CyanAccent,
                                    selectedTextColor = CyanAccent,
                                    indicatorColor = ElectricBlue.copy(alpha = 0.22f),
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier.weight(1f).fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    AcademyNavHost(
                        navController = navController,
                        vm = vm,
                        settings = settings,
                        progressMap = progressMap,
                        quizAttempts = quizAttempts,
                        recentActivities = recentActivities,
                        bookmarks = bookmarks,
                        simInputs = simInputs,
                        simOutputs = simOutputs,
                        simHistory = simHistory,
                        activeQuiz = activeQuiz,
                        focus3DComponent = focus3DComponent,
                        onNavigateTab = ::navigateToTab,
                        modifier = Modifier
                            .fillMaxSize()
                            .then(if (useNavRail) Modifier.widthIn(max = 920.dp) else Modifier)
                    )
                }
            }
        }
    }
}

@Composable
private fun AcademyNavHost(
    navController: NavHostController,
    vm: AcademyViewModel,
    settings: com.example.domain.model.AppSettings,
    progressMap: Map<String, com.example.data.local.LessonProgressEntity>,
    quizAttempts: List<com.example.data.local.QuizAttemptEntity>,
    recentActivities: List<com.example.data.local.RecentActivityEntity>,
    bookmarks: List<com.example.data.local.BookmarkEntity>,
    simInputs: com.example.domain.model.SimulatorInputs,
    simOutputs: com.example.domain.model.SimulatorOutputs,
    simHistory: List<com.example.ui.viewmodel.SimTrendPoint>,
    activeQuiz: com.example.ui.viewmodel.ActiveQuizState?,
    focus3DComponent: com.example.domain.model.TurbineComponentId?,
    onNavigateTab: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val lastLesson = recentActivities
        .firstOrNull { it.itemType == "LESSON" }
        ?.let { vm.repository.getLessonById(it.itemId) }
    val completedCount = vm.repository.lessons.count { progressMap[it.id]?.isCompleted == true }

    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                settings = settings,
                lessons = vm.repository.lessons,
                progressMap = progressMap,
                completedLessonsCount = completedCount,
                lastViewedLesson = lastLesson,
                onOpen3DViewer = { onNavigateTab(Routes.VIEWER_3D) },
                onOpenTurbines = { onNavigateTab(Routes.TURBINES) },
                onOpenCourses = { onNavigateTab(Routes.COURSES) },
                onOpenAuxiliary = { navController.navigate(Routes.AUXILIARY) },
                onOpenTroubleshooting = { navController.navigate(Routes.TROUBLESHOOTING) },
                onOpenSimulator = { navController.navigate(Routes.SIMULATOR) },
                onOpenExams = { navController.navigate(Routes.EXAMS) },
                onOpenPhenomena = { navController.navigate(Routes.PHENOMENA) },
                onOpenLesson = { id -> navController.navigate(Routes.lessonDetail(id)) },
                onOpenSearch = { navController.navigate(Routes.SEARCH) },
                onOpenBookmarks = { navController.navigate(Routes.BOOKMARKS) },
                onOpenSettings = { navController.navigate(Routes.SETTINGS) }
            )
        }

        composable(Routes.TURBINES) {
            TurbineCatalogScreen(
                settings = settings,
                models = vm.repository.turbineModels,
                onSelectModel = { id -> navController.navigate(Routes.turbineDetail(id)) },
                onOpen3D = { onNavigateTab(Routes.VIEWER_3D) }
            )
        }

        composable(
            route = Routes.TURBINE_DETAIL,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { entry ->
            val id = entry.arguments?.getString("id") ?: "sgt600"
            val model = vm.repository.getTurbineById(id) ?: vm.repository.turbineModels.first()
            TurbineDetailScreen(
                model = model,
                settings = settings,
                onBack = { navController.popBackStack() },
                onOpen3D = { onNavigateTab(Routes.VIEWER_3D) },
                onOpenLesson = { lid -> navController.navigate(Routes.lessonDetail(lid)) },
                onStartRelatedQuiz = { cat ->
                    vm.startQuiz(category = cat, maxCount = 8)
                    navController.navigate(Routes.EXAMS)
                },
                onOpenAxialCompressor = {
                    navController.navigate(Routes.AXIAL_COMPRESSOR)
                }
            )
        }

        composable(Routes.AXIAL_COMPRESSOR) {
            AxialCompressorScreen(
                settings = settings,
                onBack = { navController.popBackStack() },
                onOpen3DCompressor = {
                    vm.setFocus3DComponent(com.example.domain.model.TurbineComponentId.COMPRESSOR)
                    onNavigateTab(Routes.VIEWER_3D)
                }
            )
        }

        composable(Routes.VIEWER_3D) {
            Viewer3DScreen(
                settings = settings,
                components = vm.repository.components3D,
                initialFocusComponent = focus3DComponent,
                onClearFocusComponent = { vm.setFocus3DComponent(null) },
                onOpenLesson = { lid -> navController.navigate(Routes.lessonDetail(lid)) }
            )
        }

        composable(Routes.COURSES) {
            LearningHubScreen(
                settings = settings,
                lessons = vm.repository.lessons,
                progressMap = progressMap,
                onOpenLesson = { id -> navController.navigate(Routes.lessonDetail(id)) },
                onOpenAuxiliary = { navController.navigate(Routes.AUXILIARY) },
                onOpenTroubleshooting = { navController.navigate(Routes.TROUBLESHOOTING) },
                onOpenSimulator = { navController.navigate(Routes.SIMULATOR) },
                onOpenExams = { navController.navigate(Routes.EXAMS) }
            )
        }

        composable(
            route = Routes.LESSON_DETAIL,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { entry ->
            val id = entry.arguments?.getString("id") ?: vm.repository.lessons.first().id
            val lesson = vm.repository.getLessonById(id) ?: vm.repository.lessons.first()
            val isCompleted = progressMap[lesson.id]?.isCompleted == true
            val isBookmarked = bookmarks.any { it.itemKey == "LESSON_${lesson.id}" }
            LessonDetailScreen(
                lesson = lesson,
                settings = settings,
                isCompleted = isCompleted,
                isBookmarked = isBookmarked,
                onViewed = { vm.markLessonViewed(lesson.id) },
                onToggleComplete = { vm.toggleLessonCompleted(lesson.id) },
                onToggleBookmark = { vm.toggleBookmark("LESSON", lesson.id, lesson.titleFa, lesson.titleEn) },
                onBack = { navController.popBackStack() },
                onOpen3DComponent = { compId ->
                    vm.setFocus3DComponent(compId)
                    onNavigateTab(Routes.VIEWER_3D)
                },
                onOpenNextLesson = { nextId ->
                    navController.navigate(Routes.lessonDetail(nextId)) {
                        popUpTo(Routes.LESSON_DETAIL) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.AUXILIARY) {
            AuxiliarySystemsScreen(
                settings = settings,
                systems = vm.repository.auxiliarySystems,
                onBack = { navController.popBackStack() },
                onOpenLesson = { lid -> navController.navigate(Routes.lessonDetail(lid)) }
            )
        }

        composable(Routes.TROUBLESHOOTING) {
            TroubleshootingScreen(
                settings = settings,
                scenarios = vm.repository.troubleshootingScenarios,
                treeNodes = vm.repository.diagnosticTree,
                onBack = { navController.popBackStack() },
                onOpenLesson = { lid -> navController.navigate(Routes.lessonDetail(lid)) },
                onOpen3DComponent = { compId ->
                    vm.setFocus3DComponent(compId)
                    onNavigateTab(Routes.VIEWER_3D)
                }
            )
        }

        composable(Routes.SIMULATOR) {
            SimulatorScreen(
                settings = settings,
                inputs = simInputs,
                outputs = simOutputs,
                history = simHistory,
                onUpdateInputs = vm::updateSimInputs,
                onReset = vm::resetSimulator,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.EXAMS) {
            QuizScreen(
                settings = settings,
                totalQuestionBank = vm.repository.quizQuestions.size,
                attempts = quizAttempts,
                activeQuiz = activeQuiz,
                onStartQuiz = { cat, diff, cnt -> vm.startQuiz(cat, diff, cnt) },
                onStartWrongReview = vm::startWrongReviewQuiz,
                onSelectOption = vm::selectQuizOption,
                onNextQuestion = vm::nextQuizQuestion,
                onPrevQuestion = vm::prevQuizQuestion,
                onCloseQuiz = vm::closeActiveQuiz,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.PROFILE) {
            ProfileProgressScreen(
                settings = settings,
                lessons = vm.repository.lessons,
                progressMap = progressMap,
                attempts = quizAttempts,
                bookmarks = bookmarks,
                recent = recentActivities,
                packages = vm.repository.contentPackages,
                onOpenLesson = { lid -> navController.navigate(Routes.lessonDetail(lid)) },
                onOpenPhenomenon = { pid -> navController.navigate(Routes.phenomenonDetail(pid)) },
                onOpenBookmarks = { navController.navigate(Routes.BOOKMARKS) },
                onOpenSettings = { navController.navigate(Routes.SETTINGS) }
            )
        }

        composable(Routes.SETTINGS) {
            SettingsScreen(
                settings = settings,
                onToggleDarkTheme = vm::setDarkTheme,
                onToggleEnglish = vm::setShowEnglishTerms,
                onFontScaleChange = vm::setFontScale,
                onAnimSpeedChange = vm::setDefaultAnimationSpeed,
                onLevelChange = vm::setPreferredLevel,
                onResetProgress = vm::resetAllProgress,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.SEARCH) {
            SearchScreen(
                settings = settings,
                lessons = vm.repository.lessons,
                components = vm.repository.components3D,
                models = vm.repository.turbineModels,
                scenarios = vm.repository.troubleshootingScenarios,
                onOpenLesson = { lid -> navController.navigate(Routes.lessonDetail(lid)) },
                onOpenTurbine = { tid -> navController.navigate(Routes.turbineDetail(tid)) },
                onOpen3DComponent = { compId ->
                    vm.setFocus3DComponent(compId)
                    onNavigateTab(Routes.VIEWER_3D)
                },
                onOpenTroubleshooting = { navController.navigate(Routes.TROUBLESHOOTING) },
                onOpenPhenomenon = { pid -> navController.navigate(Routes.phenomenonDetail(pid)) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.BOOKMARKS) {
            BookmarksScreen(
                bookmarks = bookmarks,
                onOpenLesson = { lid -> navController.navigate(Routes.lessonDetail(lid)) },
                onOpenPhenomenon = { pid -> navController.navigate(Routes.phenomenonDetail(pid)) },
                onRemoveBookmark = { bm -> vm.toggleBookmark(bm.itemType, bm.itemId, bm.titleFa, bm.subtitleEn) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.PHENOMENA) {
            PhenomenaOverviewScreen(
                settings = settings,
                progressMap = progressMap,
                bookmarks = bookmarks,
                onOpenTopic = { topicId ->
                    navController.navigate(Routes.phenomenonDetail(topicId.storageId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.PHENOMENON_DETAIL,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { entry ->
            val sid = entry.arguments?.getString("id") ?: "phenom_surge"
            val topic = com.example.data.content.TurbinePhenomenaContent.byStorageId(sid)
                ?: com.example.data.content.TurbinePhenomenaContent.allTopics.first()
            val isCompleted = progressMap[topic.id.storageId]?.isCompleted == true
            val isBookmarked = bookmarks.any { it.itemKey == "PHENOMENON_${topic.id.storageId}" }
            PhenomenonDetailScreen(
                topic = topic,
                settings = settings,
                isCompleted = isCompleted,
                isBookmarked = isBookmarked,
                onViewed = { vm.markPhenomenonViewed(topic.id) },
                onToggleComplete = { vm.togglePhenomenonCompleted(topic.id) },
                onToggleBookmark = {
                    vm.toggleBookmark("PHENOMENON", topic.id.storageId, topic.titleFa, topic.titleEn)
                },
                onOpen3DComponent = { compId ->
                    vm.setFocus3DComponent(compId)
                    onNavigateTab(Routes.VIEWER_3D)
                },
                onOpenNextTopic = { nextId ->
                    navController.navigate(Routes.phenomenonDetail(nextId.storageId)) {
                        popUpTo(Routes.PHENOMENON_DETAIL) { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
