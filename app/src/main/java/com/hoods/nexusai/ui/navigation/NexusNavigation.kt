package com.hoods.nexusai.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.hoods.nexusai.ui.NoteViewModel
import com.hoods.nexusai.ui.screens.AddEditNoteScreen
import com.hoods.nexusai.ui.screens.HomeScreen

enum class Routes{
    HOME,
    ADD_EDIT_NOTE
}

@Composable
fun NexusNavigation(
    navController: NavHostController,
    viewModel: NoteViewModel
) {
    NavHost(navController = navController, startDestination = Routes.HOME.name) {
        composable(Routes.HOME.name) {
            HomeScreen(
                viewModel = viewModel,
                onOpenAgentMode = { viewModel.toggleAgentSheet(true) },
                onNavigateToAddNote = { navController.navigate(Routes.ADD_EDIT_NOTE.name) },
                onNavigateToEditNote = { noteId: Long ->
                    navController.navigate("${Routes.ADD_EDIT_NOTE.name}?noteId=$noteId")
                }
            )
        }
        composable(
            route = "${Routes.ADD_EDIT_NOTE.name}?noteId={noteId}",
            arguments = listOf(
                navArgument("noteId") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) { backStackEntry ->
            val noteId = backStackEntry.arguments?.getLong("noteId") ?: -1L
            AddEditNoteScreen(
                viewModel = viewModel,
                noteId = if (noteId == -1L) null else noteId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
