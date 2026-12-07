package palbp.demos.tds.isel.sliding

import palbp.demos.tds.isel.sliding.domain.Board

/**
 * The routes (associated to screens) available in the application.
 */
sealed interface Route {
    object Main : Route

    object Puzzle : Route

    object About : Route
}
