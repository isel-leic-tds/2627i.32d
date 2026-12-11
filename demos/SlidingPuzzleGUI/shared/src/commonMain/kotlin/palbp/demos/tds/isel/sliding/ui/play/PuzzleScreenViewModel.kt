package palbp.demos.tds.isel.sliding.ui.play

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import palbp.demos.tds.isel.sliding.domain.Board
import palbp.demos.tds.isel.sliding.domain.findSolution
import palbp.demos.tds.isel.sliding.domain.ports.Storage
import kotlin.time.Duration.Companion.milliseconds

/**
 * ViewModel for the [PuzzleScreen].
 * The view model is responsible for managing the state of the puzzle screen and handling user interactions,
 * dispatching them to the remaining of the application, that is, the domain and infra-structure layers.
 */
class PuzzleScreenViewModel(
    private val puzzleFile: String,
    private val storage: Storage<String, Board>,
    private val scope: CoroutineScope
) {

    /**
     * the state of the puzzle screen, which is the current board being played.
     */
    val model: MutableState<Board?> = mutableStateOf(null)

    /**
     * Loads the puzzle from the storage, if one exists.
     */
    fun loadPuzzle() {
        // IMPORTANT: The load operation is launched in a coroutine, because it may be a long-running operation,
        // and we don't want to block the UI thread.
        scope.launch(Dispatchers.IO) {
            val board = storage.read(puzzleFile)
            model.value = board
        }
        // The next code MAY (OR MAY NOT) be executed before the save operation is completed, depending on the
        // scheduling of the coroutine.
        println("loadPuzzle returns")
    }

    /**
     * Saves the current puzzle to the storage.
     * If the puzzle does not exist, it is created. If it exists, it is updated.
     */
    fun savePuzzle() {
        // IMPORTANT: The save operation is launched in a coroutine, because it may be a long-running operation,
        // and we don't want to block the UI thread.
        scope.launch(Dispatchers.IO) {
            val currentPuzzle = model.value
            currentPuzzle?.let {
                storage.upsert(puzzleFile, it)
            }
        }
        // The next code MAY (OR MAY NOT) be executed before the save operation is completed, depending on the
        // scheduling of the coroutine.
        println("savePuzzle returns")
    }

    /**
     * Resets the puzzle to its initial state.
     */
    fun reset() {
        model.value = Board.createRandom()
    }

    /**
     * Moves the given piece in the current puzzle, if possible.
     * If the move is not possible, the state of the puzzle remains unchanged.
     * @param piece the piece to move
     */
    fun move(piece: Board.Piece) {
        val currentPuzzle = model.value
        currentPuzzle?.let {
            val newBoard = it.move(piece)
            model.value = newBoard
        }
    }

    /**
     * Solves the current puzzle, if possible.
     */
    fun solve() {
        scope.launch {
            model.value?.let {
                val moves = withContext(Dispatchers.Default) {
                    println("Solving puzzle in thread ${Thread.currentThread().name}...")
                    findSolution(it)
                }

                println("Puzzle solving show in thread ${Thread.currentThread().name}")
                var current = model.value
                moves?.forEach { move ->
                    current = current?.movePieceAt(move)
                    model.value = current
                    delay(1000.milliseconds)
                }
            }
        }
    }
}