package palbp.demos.tds.isel.sliding.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import palbp.demos.tds.isel.sliding.domain.Board

@Composable
fun PuzzleScreen() {
    var model by remember { mutableStateOf(Board()) }
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        PuzzleView(
            model = model,
            onPieceClick = {
                println("Piece clicked: ${it.value}")
                model = model.move(it)
                println("Model after move: $model")
            }
        )
    }
}