package palbp.demos.tds.isel.sliding

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.MenuBar
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.time.Duration.Companion.milliseconds

/**
 * Script for next lecture.
 * 0 - Talk about the bug from last class (revisit composables lifecycle and the composition tree)
 * 1 - Add menus to the window. Docs: https://kotlinlang.org/docs/multiplatform/compose-desktop-components.html
 *      1.1 - Add Puzzle menu with the following entries
 *          - New - Start a new puzzle
 *          - Load - Load the last saved puzzle
 *          - Save - Save the current puzzle, if one exists
 *      1.2 - Add About menu with the following entries
 *          - About - Display the About screen
 *          - Exit - Exit the application
 *      1.3 - Remove the MainScreen and wire up the menus (except the load and save)
 *      1.4 - REQUIREMENT: Title of the window should include the name of the displayed route
 *  2 - Add support for loading and saving puzzles (only one puzzle is stored at a time)
 *      2.1 - Add OKIO dependency (already added, but show it). Docs: https://lysine.dev/okio/
 *      2.2 - Create Storage<Key, Data> abstraction with CRUD operations
 *      2.3 - Create Serializer<Data> abstraction
 *      2.4 - Implement PuzzleSerializer
 *      2.4 - Implement TextFileStorage using OKIO and Serializer
 *      2.5 - Wire up the load and save menu entries
 * 3 - Concurrency model and the problems with the current implementation
 */
fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        state = rememberWindowState(size = DpSize(600.dp, 600.dp)),
        title = "Sliding Puzzle",
    ) {
        var currentRoute: Route by remember { mutableStateOf(Route.MAIN) }
        val scope = rememberCoroutineScope()

        MenuBar {
            Menu("Puzzle") {
                Item("New", onClick = { currentRoute = Route.PUZZLE })
                Item("Load", onClick = {
                    currentRoute = Route.LOADING
                    scope.launch {
                        while(true) {
                            withContext(Dispatchers.IO) {
                                println("Loading...")
                                Thread.sleep(5000)
                            }
                        }
                    }
                    println("onClick ends")
                })
                Item("Save", onClick = {

                })
            }
            Menu("About") {
                Item("About", onClick = { currentRoute = Route.ABOUT })
                Item("Exit", onClick = ::exitApplication)
            }
        }
        App(currentRoute)
    }
}
