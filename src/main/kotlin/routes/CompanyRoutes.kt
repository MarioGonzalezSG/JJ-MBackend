package routes

import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import services.CompanyService

fun Route.companyRoutes() {

    route("/companies") {

        get {

            val companies = CompanyService.getCompanies()

            call.respond(companies)
        }
    }
}
