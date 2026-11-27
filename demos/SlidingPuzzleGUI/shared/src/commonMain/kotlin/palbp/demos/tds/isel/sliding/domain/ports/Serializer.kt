package palbp.demos.tds.isel.sliding.domain.ports

/**
 * Characterizes the contract for a serializer of data.
 * data == deserialize(serialize(data))
 */
interface Serializer<Data> {

    /*
    * Serializes the given data into a string.
    */
    fun serialize(data: Data): String

    /**
     * Deserializes the given string into data.
     */
    fun deserialize(data: String): Data
}