package palbp.demos.tds.isel.sliding.ui.play

import androidx.compose.runtime.mutableStateOf
import palbp.demos.tds.isel.sliding.domain.Board

class PuzzleScreenViewModel {

    val model = mutableStateOf(Board())

    fun move(piece: Board.Piece) {
        val newBoard = model.value.move(piece)
        model.value = newBoard
    }
}