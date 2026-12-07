package palbp.demos.tds.isel.sliding.adapters

import palbp.demos.tds.isel.sliding.domain.Board
import palbp.demos.tds.isel.sliding.domain.ports.Serializer

/**
 * Serializer for the [palbp.demos.tds.isel.sliding.domain.Board] domain object.
 */
class BoardSerializer : Serializer<Board> {
    override fun serialize(data: Board): String {
        var result = ""
        data.forEach { piece ->
            result += piece?.value?.toString() ?: "-"
            result += " "
        }
        return result
    }

    override fun deserialize(data: String): Board {
        val pieces = mutableListOf<Board.Piece?>()
        val serializedPieces = data.trim().split(" ")
        serializedPieces.forEach { elem ->
            val maybePiece = if (elem == "-") null else Board.Piece(elem.toInt())
            pieces.add(maybePiece)
        }
        return Board(pieces)
    }
}