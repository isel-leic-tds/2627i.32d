package palbp.demos.tds.isel.todelete

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform