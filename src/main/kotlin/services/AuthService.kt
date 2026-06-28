package com.example.services


import com.example.db.Users
import com.example.models.LoginRequest
import com.example.models.LoginResponse
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import org.mindrot.jbcrypt.BCrypt

object AuthService {

    fun login(request: LoginRequest): LoginResponse = transaction {
        val row = Users.selectAll()
            .where { Users.email eq request.email }
            .singleOrNull()

        when {
            row == null -> LoginResponse(false, "Usuario no encontrado")
            !BCrypt.checkpw(request.password, row[Users.passwordHash]) ->
                LoginResponse(false, "Contraseña incorrecta")
            else -> LoginResponse(
                success = true,
                message = "Acceso correcto",
                role = row[Users.role],
                name = row[Users.name]
            )
        }
    }
}