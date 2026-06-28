package com.example


import com.example.db.DatabaseFactory
import io.ktor.server.application.*


fun Application.configureDatabases() {
    DatabaseFactory.init()
}