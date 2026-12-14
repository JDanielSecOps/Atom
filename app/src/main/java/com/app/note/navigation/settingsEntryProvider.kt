package com.app.note.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.app.note.screens.backupsScreen.ui.backupsScreenRoot
import com.app.note.screens.settingsScreen.ui.settingsScreenRoot
import com.app.note.screens.themesScreen.ui.themesScreenRoot
import com.app.note.screens.trashScreen.ui.trashScreenRoot
import com.app.note.screens.viewTrashDataScreen.ui.viewTrashDataScreenRoot
import com.app.note.viewModels.backupsScreenViewmodel
import com.app.note.viewModels.themesScreenViewModel
import com.app.note.viewModels.trashScreenViewModel
import com.app.note.viewModels.viewTodoScreenViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf


fun EntryProviderScope<NavKey>.settings(
    backStack: NavBackStack<NavKey>
){

    entry<Routes.settings.home> (
        metadata = {
            mapOf("showBottomBar" to true)
        }
    ){

        settingsScreenRoot(
            navToThemes ={
                backStack.add(Routes.settings.themesScreen)
            },
            navToTrash={
                backStack.add(Routes.settings.trash.trashScreen)
            },
            navToBackup = {
                backStack.add(Routes.settings.backupsScreen)
            })
    }

    entry<Routes.settings.trash.trashScreen>{



        trashScreenRoot(
            navToTrashDataScreen ={id ->
                backStack.add(Routes.settings.trash.seetrashDataScreen(id))
            },
            navToSettings = {

                if(backStack.size >1){
                    backStack.remove(Routes.settings.trash.trashScreen)
                }

            },
        )
    }

    entry<Routes.settings.themesScreen>{

        val viewmodel = koinViewModel<themesScreenViewModel>()

        themesScreenRoot(
            navToSettings = {

                if(backStack.size >1){
                    backStack.remove(Routes.settings.themesScreen)
                }

            },
            viewModel = viewmodel
        )
    }

    entry<Routes.settings.backupsScreen>{

        val viewmodel = koinViewModel<backupsScreenViewmodel>()

        backupsScreenRoot(
            navToSetting = {

                if(backStack.size >1){
                    backStack.remove(Routes.settings.backupsScreen)
                }

            },
            viewmodel = viewmodel
        )
    }

    entry<Routes.settings.trash.seetrashDataScreen> {routes ->

        val viewmodel =koinViewModel<viewTodoScreenViewModel>(
            parameters = {parametersOf(routes.id)}
        )

        viewTrashDataScreenRoot(
                    navtoTrashScreen = {
                        if(backStack.size >1){
                            backStack.removeLastOrNull()
                        }
                    },
                    viewModel =viewmodel
        )
    }

}
