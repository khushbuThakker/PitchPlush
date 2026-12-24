package com.pitchpulse.ai.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pitchpulse.ai.ui.screens.analysis.AnalysisScreen
import com.pitchpulse.ai.ui.screens.analysis.AnalysisViewModel
import com.pitchpulse.ai.ui.screens.approval.ApprovalScreen
import com.pitchpulse.ai.ui.screens.approval.ApprovalViewModel
import com.pitchpulse.ai.ui.screens.approved.ApprovedProjectsScreen
import com.pitchpulse.ai.ui.screens.approved.ApprovedProjectsViewModel
import com.pitchpulse.ai.ui.screens.home.HomeNavigationEvent
import com.pitchpulse.ai.ui.screens.home.HomeScreen
import com.pitchpulse.ai.ui.screens.home.HomeViewModel

object PitchPulseRoutes {
    const val HOME = "home"
    const val APPROVED_PROJECTS = "approved_projects"
    const val ANALYSIS = "analysis/{pitchId}"
    const val APPROVAL = "approval/{pitchId}"

    fun analysis(pitchId: String): String = "analysis/$pitchId"
    fun approval(pitchId: String): String = "approval/$pitchId"
}

@Composable
fun PitchPulseNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = PitchPulseRoutes.HOME,
    ) {
        composable(route = PitchPulseRoutes.HOME) {
            val viewModel: HomeViewModel = hiltViewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(viewModel) {
                viewModel.navigationEvents.collect { event ->
                    when (event) {
                        is HomeNavigationEvent.OpenAnalysis -> {
                            navController.navigate(PitchPulseRoutes.analysis(event.pitchId))
                        }
                    }
                }
            }

            HomeScreen(
                uiState = uiState,
                onPitchChanged = viewModel::onPitchChanged,
                onTargetCustomerChanged = viewModel::onTargetCustomerChanged,
                onSampleSelected = viewModel::onSampleSelected,
                onToggleDemoMode = viewModel::onToggleDemoMode,
                onOpenApprovedProjects = {
                    navController.navigate(PitchPulseRoutes.APPROVED_PROJECTS)
                },
                onValidateClick = viewModel::onValidateClick,
            )
        }

        composable(route = PitchPulseRoutes.APPROVED_PROJECTS) {
            val viewModel: ApprovedProjectsViewModel = hiltViewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            ApprovedProjectsScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onRetry = viewModel::retry,
                onProjectClick = { pitchId ->
                    navController.navigate(PitchPulseRoutes.analysis(pitchId))
                },
                onValidateNewClick = {
                    navController.popBackStack(
                        route = PitchPulseRoutes.HOME,
                        inclusive = false,
                    )
                },
            )
        }

        composable(
            route = PitchPulseRoutes.ANALYSIS,
            arguments = listOf(navArgument("pitchId") { type = NavType.StringType }),
        ) { backStackEntry ->
            val pitchId = backStackEntry.arguments?.getString("pitchId").orEmpty()
            val viewModel: AnalysisViewModel = hiltViewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            AnalysisScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onRetry = viewModel::retryAnalysis,
                onReviewAndApprove = {
                    navController.navigate(PitchPulseRoutes.approval(pitchId))
                },
            )
        }

        composable(
            route = PitchPulseRoutes.APPROVAL,
            arguments = listOf(navArgument("pitchId") { type = NavType.StringType }),
        ) {
            val viewModel: ApprovalViewModel = hiltViewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            ApprovalScreen(
                uiState = uiState,
                onBack = { navController.popBackStack() },
                onQuestionChanged = viewModel::onQuestionChanged,
                onReplaceQuestion = viewModel::onReplaceQuestion,
                onRemoveQuestion = viewModel::onRemoveQuestion,
                onAddQuestion = viewModel::onAddQuestion,
                onApproveClick = viewModel::onApproveClick,
                onStartNewValidation = {
                    navController.popBackStack(
                        route = PitchPulseRoutes.HOME,
                        inclusive = false,
                    )
                },
            )
        }
    }
}
