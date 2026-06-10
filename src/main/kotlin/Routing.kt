package com.example

import io.ktor.server.application.*
import io.ktor.server.routing.*
import routes.companyRoutes
import routes.mainRoutes
import routes.userRoutes
import routes.vacancyRoutes

fun Application.configureRouting() {

    routing {

        mainRoutes()

        userRoutes()
        vacancyRoutes()
        companyRoutes()
    }
}
