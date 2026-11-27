package palbp.demos.tds.isel.sliding

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import palbp.demos.tds.isel.sliding.ui.about.AboutScreen
import palbp.demos.tds.isel.sliding.ui.play.PuzzleScreen
import palbp.demos.tds.isel.sliding.ui.play.PuzzleScreenViewModel

@Composable
fun App(currentRoute: Route) {
    MaterialTheme {
        println("Running composition")
        when (currentRoute) {
            Route.MAIN -> { }
            Route.PUZZLE -> {
                val puzzleVM = remember { PuzzleScreenViewModel() }
                PuzzleScreen(puzzleVM)
            }
            Route.ABOUT -> {
                AboutScreen()
            }
        }
    }
}