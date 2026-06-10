package routes

import io.ktor.server.routing.*
import io.ktor.server.response.*
import models.Vacancy

fun Route.vacancyRoutes() {

    route("/vacancies") {

        get {

            val vacancies = listOf(
                Vacancy(
                    id = 1,
                    title = "Desarrollador Android Jr",
                    company = "Tech Solutions",
                    location = "Querétaro"
                ),
                Vacancy(
                    id = 2,
                    title = "Diseñador UX",
                    company = "Creative Studio",
                    location = "CDMX"
                ),
                Vacancy(
                    id = 3,
                    title = "Backend Kotlin",
                    company = "JJM Academic",
                    location = "Remoto"
                )
            )

            call.respond(vacancies)
        }
    }
}