package com.app.note.navigation

import android.transition.Fade
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.app.note.components.globalComponents.NavBar
import com.app.note.components.globalComponents.scaffoldPaddingForBottomBar
import com.app.note.screens.backupsScreen.ui.backupsScreenRoot
import com.app.note.screens.settingsScreen.ui.settingsScreenRoot
import com.app.note.screens.themesScreen.ui.themesScreenRoot
import com.app.note.screens.todoListScreen.ui.todolistScreenRoot
import kotlinx.coroutines.delay


@Composable
fun mainNavigation(){

        val currentBackStack= rememberNavBackStack(Routes.todo.home)
        val todoNavBackStack = rememberNavBackStack(Routes.todo.home)
        val settingsNavBackStack = rememberNavBackStack(Routes.settings.home)


        val backStack = when(currentBackStack){
            Routes.todo -> todoNavBackStack
            Routes.settings -> settingsNavBackStack
            else -> {todoNavBackStack}
        }


        val entryProvider : (NavKey) -> NavEntry<NavKey> =  entryProvider {
            todo(backStack)
            settings(backStack)
        }

        val currentEntry = entryProvider(backStack.last())


        Scaffold(
            bottomBar = {


                    if(currentEntry.metadata["showBottomBar"] == true){
                        NavBar(selected = backStack.last(),
                            onselect = {location->
                                backStack.add(location)
                            })
                    }


            }
        )
        {paddingValues ->

            NavDisplay(
                modifier = scaffoldPaddingForBottomBar(paddingValues),
                backStack = backStack,
                onBack = {
                    backStack.removeLastOrNull()
                },
                entryDecorators = listOf(
                    rememberSaveableStateHolderNavEntryDecorator(),
                    rememberSharedViewModelStoreNavEntryDecorator(),
                    rememberViewModelStoreNavEntryDecorator()
                ),
                entryProvider =entryProvider
            )
        }




}