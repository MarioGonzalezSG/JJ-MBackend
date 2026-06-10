package routes

import io.ktor.server.response.*
import io.ktor.server.routing.*
import models.User

fun Route.userRoutes() {

    get("/users") {

        call.respond(
            listOf(
                User(
                    id = 1,
                    name = "Mario",
                    role = "Student"
                )
            )
        )
    }
}