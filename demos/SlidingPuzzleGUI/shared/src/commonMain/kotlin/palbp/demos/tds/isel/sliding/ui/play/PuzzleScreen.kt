package palbp.demos.tds.isel.sliding.ui.play

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun PuzzleScreen(viewModel: PuzzleScreenViewModel) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        println("Puzzle screen rendered")
        val currentBoard = viewModel.model.value
        currentBoard?.let { board ->
            PuzzleView(
                model = board,
                onPieceClick = { piece -> viewModel.move(piece) }
            )

            Button(
                onClick = { viewModel.solve() }
            ) {
                Text("Solve")
            }
        }
    }
}
