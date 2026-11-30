package palbp.demos.tds.isel.sliding

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import palbp.demos.tds.isel.sliding.ui.about.AboutScreen
import palbp.demos.tds.isel.sliding.ui.play.PuzzleScreen
import palbp.demos.tds.isel.sliding.ui.play.PuzzleScreenViewModel
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun App(currentRoute: Route) {
    MaterialTheme {
        when (currentRoute) {
            Route.MAIN -> { }
            Route.PUZZLE -> {
                val puzzleVM = remember { PuzzleScreenViewModel() }
                PuzzleScreen(puzzleVM)
            }
            Route.ABOUT -> {
                AboutScreen()
            }
            Route.LOADING -> {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.fillMaxSize()
                ) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}