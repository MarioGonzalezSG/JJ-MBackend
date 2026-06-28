package routes

import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import com.example.models.LoginRequest
import com.example.services.AuthService

fun Route.authRoutes() {
    route("/login") {
        post {
            val request = call.receive<LoginRequest>()
            call.respond(AuthService.login(request))
        }
    }
}