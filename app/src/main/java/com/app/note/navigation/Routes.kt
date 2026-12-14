package com.app.note.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Routes : NavKey{

    @Serializable
    data object todo{

        @Serializable
        data object  home : Routes


        @Serializable
        data object addTodoScreen : Routes{

            @Serializable
            data object addTodoDetails : Routes

            @Serializable
            data object addNote : Routes

        }

        @Serializable
        data class seeTodoScreen(val id : String): Routes

        @Serializable
        data object update: Routes{

            @Serializable
            data class updateTodoDetails(val id : String): Routes

            @Serializable
            data class updateNote(val id : String): Routes

        }

    }


    @Serializable
    data object settings: Routes{

        @Serializable
        data object home : Routes

        @Serializable
        data object themesScreen : Routes

        @Serializable
        data object trash : Routes{

            @Serializable
            data object trashScreen : Routes

            @Serializable
            data class seetrashDataScreen(val id : String) : Routes

        }

        @Serializable
        data object backupsScreen : Routes

    }



}

