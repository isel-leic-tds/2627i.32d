package palbp.demos.tds.isel.sliding.ui.play

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun PuzzleScreen(viewModel: PuzzleScreenViewModel = PuzzleScreenViewModel()) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        PuzzleView(
            model = viewModel.model.value,
            onPieceClick = {
                println("Piece clicked: ${it.value}")
                viewModel.move(it)
                println("puzzle after move: ${viewModel.model.value}")
            }
        )
    }
}