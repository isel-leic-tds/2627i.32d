package palbp.demos.tds.isel.sliding.adapters

import palbp.demos.tds.isel.sliding.domain.Board
import palbp.demos.tds.isel.sliding.domain.ports.Storage

class FileStorage : Storage<String, Board> {
    override fun create(key: String, data: Board) {
        // There be lions and dragons
        TODO("Not yet implemented")
    }

    override fun read(key: String): Board? {
        TODO("Not yet implemented")
    }

    override fun update(key: String, data: Board) {
        TODO("Not yet implemented")
    }

    override fun delete(key: String) {
        TODO("Not yet implemented")
    }
}