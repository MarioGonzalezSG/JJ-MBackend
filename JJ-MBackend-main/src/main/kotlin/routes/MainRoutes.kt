package routes

import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.mainRoutes() {

    get("/") {

        call.respond(
            mapOf(
                "status" to "online",
                "project" to "JJM Academic Backend"
            )
        )
    }
}