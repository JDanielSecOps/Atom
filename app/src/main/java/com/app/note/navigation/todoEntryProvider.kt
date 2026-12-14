package com.app.note.navigation

import android.util.Log
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.app.note.screens.addTodoScreen.ui.addNoteScreenRoot
import com.app.note.screens.addTodoScreen.ui.addTodoScreenRoot
import com.app.note.screens.todoListScreen.ui.todolistScreenRoot
import com.app.note.screens.updateTodoScreen.ui.ui.updateNoteScreenRoot
import com.app.note.screens.updateTodoScreen.ui.ui.updateTodoScreenRoot
import com.app.note.screens.viewTodoScreen.ui.viewTodoScreenRoot
import com.app.note.viewModels.addTodoScreenViewModel
import com.app.note.viewModels.updateTodoViewModel
import com.app.note.viewModels.viewTodoScreenViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf


fun EntryProviderScope<NavKey>.todo(
    backStack: NavBackStack<NavKey>
){

    entry<Routes.todo.home>(
        metadata = {
            mapOf("showBottomBar" to true)
        }
    ){ routes->
        todolistScreenRoot(
            navToAddTodo = {
                backStack.add(Routes.todo.addTodoScreen.addTodoDetails)
            },
            navtoseeTodo = { id ->
                backStack.add(Routes.todo.seeTodoScreen(id))
            },
            navtoUpdateTodo ={id->
                backStack.add(Routes.todo.update.updateTodoDetails(id))
            }
        )
    }

    entry<Routes.todo.addTodoScreen.addTodoDetails>(
        clazzContentKey = {key ->
            key.toContentKey()
        }
    ){

        val viewmodel = koinViewModel<addTodoScreenViewModel>()



        addTodoScreenRoot(
            viewModel = viewmodel,
            navtoNoteScreen = {
                backStack.add(Routes.todo.addTodoScreen.addNote)
            },
            navtoTodoListScreen ={
                backStack.remove(Routes.todo.addTodoScreen.addTodoDetails)
            }
        )

    }

    entry<Routes.todo.addTodoScreen.addNote>(
        metadata = SharedViewModelStoreNavEntryDecorator.parent(Routes.todo.addTodoScreen.addTodoDetails.toContentKey())
    ){

        val viewmodel = koinViewModel<addTodoScreenViewModel>(
            viewModelStoreOwner = LocalSharedViewModelStoreOwner.current
        )



        addNoteScreenRoot(
            viewModel = viewmodel,
            navtoaddTodoScreen ={
                if(backStack.size>1){
                    backStack.removeLastOrNull()
                }
            },
            navtoTodoListScreen ={
                if(backStack.size>1){
                    backStack.removeAll {
                        it == Routes.todo.addTodoScreen.addTodoDetails ||
                        it == Routes.todo.addTodoScreen.addNote
                    }
                }
            }
        )
    }

    entry<Routes.todo.seeTodoScreen>{route ->

        val viewmodel = koinViewModel<viewTodoScreenViewModel>(
            parameters = {parametersOf(route.id)}
        )

        viewTodoScreenRoot(
            navToTodoListScreen = {
                backStack.remove(route)
            },
            navToUpdate ={ id->
                backStack.add(Routes.todo.update.updateTodoDetails(id))
            },
            viewModel =viewmodel
        )

    }

    entry<Routes.todo.update.updateTodoDetails>(
        clazzContentKey = {key ->
            key.toContentKey()
        }
    ){route ->

        val viewmodel = koinViewModel<updateTodoViewModel>(
            parameters = {parametersOf(route.id)}
        )


        updateTodoScreenRoot(
            viewModel = viewmodel,
            navtoNote = {
                backStack.add(Routes.todo.update.updateNote(route.id))
            },
            navtoHome ={
                backStack.remove(route)
            }
        )

    }

    entry<Routes.todo.update.updateNote>(
        metadata = {route ->
            SharedViewModelStoreNavEntryDecorator.parent(
                Routes.todo.update.updateTodoDetails(route.id).toContentKey()
            )
        }
    ){route ->

        val viewmodel = koinViewModel<updateTodoViewModel>(
            viewModelStoreOwner = LocalSharedViewModelStoreOwner.current,
        )



        updateNoteScreenRoot(
            navToUpdateTodo = {
                backStack.remove(Routes.todo.update.updateNote(route.id))
            },
            navToRoot = {
                backStack.removeAll{
                    it == Routes.todo.update.updateTodoDetails(route.id) ||
                    it == Routes.todo.update.updateNote(route.id)
                }
            },
            viewModel=viewmodel
        )

    }



}