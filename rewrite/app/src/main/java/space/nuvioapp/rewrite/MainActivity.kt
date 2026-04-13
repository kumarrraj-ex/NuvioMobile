package space.nuvioapp.rewrite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import space.nuvioapp.rewrite.ui.components.MainScaffold
import space.nuvioapp.rewrite.ui.screens.home.HomeScreen
import space.nuvioapp.rewrite.ui.screens.library.LibraryScreen
import space.nuvioapp.rewrite.ui.screens.search.SearchScreen
import space.nuvioapp.rewrite.ui.screens.settings.SettingsScreen
import space.nuvioapp.rewrite.ui.theme.NuvioRewriteTheme

@dagger.hilt.android.AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NuvioRewriteTheme {
                val windowSizeClass = calculateWindowSizeClass(this)
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LuffyApp(windowSizeClass)
                }
            }
        }
    }
}

@Composable
fun LuffyApp(windowSizeClass: androidx.compose.material3.windowsizeclass.WindowSizeClass) {
    val navController = rememberNavController()

    MainScaffold(
        windowSizeClass = windowSizeClass,
        navController = navController
    ) { modifier ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = modifier
        ) {
            composable("home") { HomeScreen() }
            composable("search") { SearchScreen() }
            composable("library") { LibraryScreen() }
            composable("settings") { SettingsScreen() }
        }
    }
}
