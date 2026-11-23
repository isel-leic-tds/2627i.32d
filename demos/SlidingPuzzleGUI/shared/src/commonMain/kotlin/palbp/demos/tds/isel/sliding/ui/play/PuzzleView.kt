package palbp.demos.tds.isel.sliding.ui.play

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import palbp.demos.tds.isel.sliding.domain.Board

@Composable
fun PuzzleView(
    model: Board,
    onPieceClick: (Board.Piece) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        repeat(times = Board.SIDE) { row ->
            Row {
                repeat(times = Board.SIDE) { column ->
                    val maybePiece = model[row, column]
                    if (maybePiece != null) {
                        PieceView(value = maybePiece.value, onClick = { onPieceClick(maybePiece) })
                    }
                    else {
                        SpaceView()
                    }
                    if (column < Board.SIDE - 1)
                        Spacer(modifier = Modifier.size(4.dp))
                }
            }

            if (row < Board.SIDE - 1)
                Spacer(modifier = Modifier.size(4.dp))
        }
    }
}

@Composable
@Preview
fun PuzzleViewPreview() {
    PuzzleView(
        model = Board(),
        onPieceClick = {}
    )
}
