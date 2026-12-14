package com.app.note

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.splashscreen.SplashScreenViewProvider
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.note.repository.settingsDataStore
import com.app.note.ui.theme.NoteTheme
import com.app.note.viewModels.themeMainViewmodel
import com.app.note.viewModels.themesScreenViewModel
import org.koin.android.ext.android.inject
import org.koin.androidx.compose.koinViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {

    private val themeViewModel : themeMainViewmodel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {

        val splash =installSplashScreen()

        super.onCreate(savedInstanceState)

        splash.setKeepOnScreenCondition { themeViewModel.theme.value == null }

        enableEdgeToEdge()

        setContent {


                val theme by themeViewModel.theme.collectAsStateWithLifecycle()
                theme?.let { it ->
                    NoteTheme(themes =it){
                        App()
                    }
                }

        }
    }
}

