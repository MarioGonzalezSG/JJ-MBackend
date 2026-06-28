package com.example

import io.ktor.server.application.*
import io.ktor.server.routing.*
import routes.*

fun Application.configureRouting() {
    routing {
        mainRoutes()
        userRoutes()
        vacancyRoutes()
        companyRoutes()
        authRoutes()
    }
}