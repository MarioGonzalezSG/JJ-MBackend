package routes

import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import models.LoginRequest
import models.LoginResponse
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

    post("/login") {

        val credentials = call.receive<LoginRequest>()

        if (
            credentials.email == "admin@jjm.com" &&
            credentials.password == "1234"
        ) {

            call.respond(
                LoginResponse(
                    success = true,
                    message = "Login correcto"
                )
            )

        } else {

            call.respond(
                LoginResponse(
                    success = false,
                    message = "Credenciales incorrectas"
                )
            )
        }
    }
}