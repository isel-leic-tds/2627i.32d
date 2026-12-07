package palbp.demos.tds.isel.sliding.adapters

import okio.FileSystem
import okio.Path.Companion.toPath
import palbp.demos.tds.isel.sliding.domain.Board
import palbp.demos.tds.isel.sliding.domain.ports.Storage

/**
 * Implementation of the [Storage] interface that uses files to persist data.
 * Files are accessed using the OKIO library with blocking I/O operations. This
 * means that this implementation is not safe to be used from the main thread.
 */
class FileStorage(private val serializer: BoardSerializer) : Storage<String, Board> {

    /**
     * Creates a new file with the given path containing the given board.
     * @param key the path of the file to create
     * @param data the board to store in the file
     * @throws okio.IOException if the file cannot be created, written or already exists
     */
    override fun create(key: String, data: Board) {
        val path = key.toPath()
        path.parent?.let { FileSystem.SYSTEM.createDirectories(it) }
        FileSystem.SYSTEM.write(path, mustCreate = true) {
            println("Writing file $key in thread ${Thread.currentThread().name}")
            writeUtf8(serializer.serialize(data) + "\n")
        }
    }

    /**
     * Reads the board stored in the file with the given path.
     * @param key the path of the file to read
     * @return the board stored in the file, or null if the file does not exist or is empty
     * @throws okio.IOException if the file cannot be read
     * TODO: What happens if the file's contents are invalid?
     */
    override fun read(key: String): Board? =
        FileSystem.SYSTEM.read(key.toPath()) {
            println("Reading file $key in thread ${Thread.currentThread().name}")
            readUtf8Line()?.let { it: String ->
                serializer.deserialize(it)
            }
        }

    /**
     * Updates the board stored in the file with the given path.
     * @param key the path of the file to update
     * @param data the board to store in the file
     * @throws okio.IOException if the file cannot be written
     */
    override fun update(key: String, data: Board) {
        val path = key.toPath()
        path.parent?.let { FileSystem.SYSTEM.createDirectories(it) }
        FileSystem.SYSTEM.write(path, mustCreate = false) {
            println("Writing file $key in thread ${Thread.currentThread().name}")
            writeUtf8(serializer.serialize(data) + "\n")
        }
    }

    /**
     * Deletes the file with the given path.
     * @param key the path of the file to delete
     * @throws okio.IOException if the file cannot be deleted
     */
    override fun delete(key: String) {
        FileSystem.SYSTEM.delete(key.toPath())
    }

    /**
     * Checks if the file with the given path exists.
     * @param key the path of the file to check
     * @return true if the file exists, false otherwise
     */
    override fun exists(key: String): Boolean = FileSystem.SYSTEM.exists(key.toPath())
}