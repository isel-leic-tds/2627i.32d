package palbp.demos.tds.isel.sliding

import androidx.compose.runtime.*
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.MenuBar
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import palbp.demos.tds.isel.sliding.adapters.BoardSerializer
import palbp.demos.tds.isel.sliding.adapters.FileStorage
import palbp.demos.tds.isel.sliding.ui.play.PuzzleScreenViewModel

/**
 * Script for next lecture.
 * 1 - Discuss the implementation of the [FileStorage] and the [PuzzleSerializer]
 * 2 - Discuss new Routes representation
 * 3 - Present system environment variables and the System.getProperty() method
 * 4 - Wire up the menus and the routes, using the new Route representation (naive implementation)
 *      4.1 - Dependencies required by the [PuzzleScreenViewModel] should be injected through its constructor
 *      4.2 - The [PuzzleScreenViewModel] should be created in the [App] composable, and passed to the [PuzzleScreen] composable
 *      4.3 - Discuss the lifecycle of the [PuzzleScreenViewModel] and the [PuzzleScreen] composable, and how to manage the state of the application
 * 5 - Fixing the current implementation according to the concurrency model (i.e. launching coroutines in the [PuzzleScreenViewModel])
 * 6 - Adding support for automatic solving of the puzzle, using the solver implemented in the domain layer
 * 5 - NEW REQUIREMENT: Title of the window should include the name of the displayed route
 */
fun main() {

    application {

        val scope = rememberCoroutineScope()
        val puzzleViewModel = remember {
            PuzzleScreenViewModel(
                puzzleFile = System.getProperty("user.home") + "/puzzle.txt",
                storage = FileStorage(BoardSerializer()),
                scope = scope
            )
        }

        Window(
            onCloseRequest = ::exitApplication,
            state = rememberWindowState(size = DpSize(600.dp, 600.dp)),
            title = "Sliding Puzzle",
        ) {
            var currentRoute: Route by remember { mutableStateOf(Route.Main) }
            MenuBar {
                Menu("Puzzle") {
                    Item(
                        text = "New",
                        onClick = {
                            if (currentRoute != Route.Puzzle)
                                currentRoute = Route.Puzzle
                            puzzleViewModel.reset()
                        }
                    )
                    Item(
                        text = "Load",
                        onClick = {
                            if (currentRoute != Route.Puzzle)
                                currentRoute = Route.Puzzle
                            puzzleViewModel.loadPuzzle()
                        }
                    )
                    Item(
                        text = "Save",
                        enabled = currentRoute == Route.Puzzle,
                        onClick = { puzzleViewModel.savePuzzle() }
                    )
                }
                Menu("About") {
                    Item("About", onClick = { currentRoute = Route.About })
                    Item("Exit", onClick = ::exitApplication)
                }
            }
            App(currentRoute = currentRoute, puzzleVM = puzzleViewModel)
        }
    }
}

@SuppressWarnings("unused")
private fun printEnvironmentVariables() {
    println("Environment variables:")
    System.getenv().forEach { (key, value) ->
        println("$key=$value")
    }
    println("System properties:")
    System.getProperties().forEach { (key, value) ->
        println("$key=$value")
    }
}