package palbp.demos.tds.isel.sliding.domain.ports

/**
 * Characterizes the contract for a storage of data. The contract comprises the CRUD operations.
 * @param Key the type of the key used to identify the data
 * @param Data the type of the data stored
 */
interface Storage<Key, Data> {

    fun create(key: Key, data: Data)

    fun read(key: Key): Data?

    fun update(key: Key, data: Data)

    fun delete(key: Key)
}