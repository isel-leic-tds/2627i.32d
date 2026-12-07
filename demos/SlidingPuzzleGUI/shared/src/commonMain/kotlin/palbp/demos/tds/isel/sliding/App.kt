package palbp.demos.tds.isel.sliding

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import palbp.demos.tds.isel.sliding.ui.about.AboutScreen
import palbp.demos.tds.isel.sliding.ui.play.PuzzleScreen
import palbp.demos.tds.isel.sliding.ui.play.PuzzleScreenViewModel

@Composable
fun App(
    currentRoute: Route,
    puzzleVM: PuzzleScreenViewModel
) {
    MaterialTheme {
        when (currentRoute) {
            is Route.Main -> { }
            is Route.Puzzle -> {
                PuzzleScreen(puzzleVM)
            }
            is Route.About -> {
                AboutScreen()
            }
        }
    }
}