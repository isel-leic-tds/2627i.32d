package palbp.demos.tds.isel.todelete

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "toDelete",
    ) {
        App()
    }
}