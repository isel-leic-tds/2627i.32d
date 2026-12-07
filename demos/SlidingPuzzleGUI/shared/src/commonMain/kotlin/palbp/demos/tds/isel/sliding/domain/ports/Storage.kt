package palbp.demos.tds.isel.sliding.domain.ports

/**
 * Characterizes the contract for a storage of data. The contract comprises the CRUD operations.
 * @param Key the type of the key used to identify the data
 * @param Data the type of the data stored
 */
interface Storage<Key, Data> {

    /**
     * Creates a new data with the given key and data. If the key already exists, an error is produced
     * If the key does not exist, a new entry is created.
     * @param key the key of the data to create
     * @param data the data to create
     * TODO: Define domain errors for the storage operations, and specify them in the contract
     */
    fun create(key: Key, data: Data)

    /**
     * Reads the data with the given key. If the key does not exist, returns null.
     * @param key the key of the data to read
     */
    fun read(key: Key): Data?

    /**
     * Updates the data with the given key and data. If the key does not exist, a new entry is created.
     * @param key the key of the data to update
     */
    fun update(key: Key, data: Data)

    /**
     * Deletes the data with the given key. If the key does not exist, does nothing.
     * @param key the key of the data to delete
     */
    fun delete(key: Key)

    /**
     * Checks if the data with the given key exists.
     * @param key the key of the data to check
     * @return true if the data with the given key exists, false otherwise
     */
    fun exists(key: Key): Boolean

    /**
     * Creates a new data with the given key and data if the key does not exist, or updates the data with the given
     * key and data if the key already exists.
     */
    fun upsert(key: Key, data: Data) {
        if (!exists(key)) {
            create(key, data)
        } else {
            update(key, data)
        }
    }
}