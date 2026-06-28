package com.example.db

import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import org.mindrot.jbcrypt.BCrypt
import java.net.URI

object DatabaseFactory {

    fun init() {
        val rawUrl = System.getenv("DATABASE_URL")

        val jdbcUrl: String
        val user: String
        val password: String

        if (rawUrl != null) {
            // Railway entrega: postgresql://usuario:clave@host:puerto/bd
            val uri = URI(rawUrl)
            val userInfo = uri.userInfo.split(":")
            user = userInfo[0]
            password = userInfo.getOrElse(1) { "" }
            jdbcUrl = "jdbc:postgresql://${uri.host}:${uri.port}${uri.path}"
        } else {
            // fallback para probar en LOCAL sin Railway
            jdbcUrl = "jdbc:postgresql://localhost:5432/jjm_academic"
            user = "postgres"
            password = "postgres"
        }

        Database.connect(url = jdbcUrl, driver = "org.postgresql.Driver", user = user, password = password)

        transaction {
            SchemaUtils.create(Users, Companies, Vacancies, Documents)

            if (Users.selectAll().count() == 0L) {
                Users.insert {
                    it[name] = "Mario"
                    it[email] = "mario@jjm.com"
                    it[passwordHash] = BCrypt.hashpw("12345", BCrypt.gensalt())
                    it[role] = "Student"
                }
                Users.insert {
                    it[name] = "Tech Solutions"
                    it[email] = "empresa@jjm.com"
                    it[passwordHash] = BCrypt.hashpw("12345", BCrypt.gensalt())
                    it[role] = "Company"
                }
            }
        }
    }
}