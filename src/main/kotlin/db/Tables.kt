package com.example.db

import org.jetbrains.exposed.sql.Table

object Users : Table("users") {
    val id = integer("id").autoIncrement()
    val name = varchar("name", 100)
    val email = varchar("email", 150).uniqueIndex()
    val passwordHash = varchar("password_hash", 255)
    val role = varchar("role", 30) // "Student", "Company", "Admin"
    override val primaryKey = PrimaryKey(id)
}

object Companies : Table("companies") {
    val id = integer("id").autoIncrement()
    val name = varchar("name", 150)
    override val primaryKey = PrimaryKey(id)
}

object Vacancies : Table("vacancies") {
    val id = integer("id").autoIncrement()
    val title = varchar("title", 150)
    val company = varchar("company", 150)
    val location = varchar("location", 150)
    override val primaryKey = PrimaryKey(id)
}

object Documents : Table("documents") {
    val id = integer("id").autoIncrement()
    val name = varchar("name", 150)
    override val primaryKey = PrimaryKey(id)
}