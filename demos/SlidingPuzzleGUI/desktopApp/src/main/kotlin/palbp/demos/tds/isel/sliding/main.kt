package palbp.demos.tds.isel.sliding

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

/**
 * Script for next lecture.
 * 0 - Talk about the bug from last class (revisit composables lifecycle and the composition tree)
 * 1 - Add menus to the window. Docs: https://kotlinlang.org/docs/multiplatform/compose-desktop-components.html
 *      1.1 - Add Puzzle menu with the following entries
 *          - New - Start a new puzzle
 *          - Load - Load the last saved puzzle
 *          - Save - Save the current puzzle, if one exists
 *      1.2 - Add About menu with the following entries
 *          - About - Display the About dialog
 *          - Exit - Exit the application
 *      1.3 - Remove the MainScreen and wire up the menus
 *  2 - Add support for loading and saving puzzles (only one puzzle is stored at a time)
 *      2.1 - Add OKIO dependency (already added, but show it). Docs: https://lysine.dev/okio/
 *      2.2 - Create Storage<Key, Data> abstraction with CRUD operations
 *      2.3 - Create Serializer<Data> abstraction
 *      2.4 - Implement PuzzleSerializer
 *      2.4 - Implement TextFileStorage using OKIO and Serializer
 * 3 - Concurrency model and the problems with the current implementation
 */
fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        state = rememberWindowState(size = DpSize(600.dp, 600.dp)),
        title = "Sliding Puzzle",
    ) {
        App()
    }
}
