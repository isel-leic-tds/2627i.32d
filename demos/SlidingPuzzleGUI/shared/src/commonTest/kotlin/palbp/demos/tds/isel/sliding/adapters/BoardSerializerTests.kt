package palbp.demos.tds.isel.sliding.adapters

import palbp.demos.tds.isel.sliding.domain.Board
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class BoardSerializerTests {

    @Test
    fun `deserialize with valid data returns a Board`() {
        // Arrange
        val sut = BoardSerializer()
        val serializedData = "1 2 3 4 5 6 7 8 -"

        // Act
        val board = sut.deserialize(serializedData)

        // Assert
        board.forEachIndexed { index, piece ->
            val expectedValue = index + 1
            if (expectedValue != Board.Piece.UPPER_LIMIT) {
                assertEquals(expected = expectedValue, actual = piece?.value)
            } else {
                assertNull(actual = piece)
            }
        }
    }

    @Test
    fun `serialize with a Board returns valid data`() {
        // Arrange
        val sut = BoardSerializer()
        val board = Board()

        // Act
        val serializedData = sut.serialize(board)

        // Assert
        assertEquals(expected = "1 2 3 4 5 6 7 8 - ", actual = serializedData)
    }
}