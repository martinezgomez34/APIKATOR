package com.eduard034

import com.eduard034.config.DatabaseFactory
import com.eduard034.repositories.BookRepositoryImpl
import com.eduard034.routes.authorRoutes
import com.eduard034.routes.bookRoutes
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    DatabaseFactory.init()
    install(ContentNegotiation) {
        json()
    }

    val bookRepository = BookRepositoryImpl()

    routing {
        bookRoutes(bookRepository)
        authorRoutes()
        
        get("/") {
            call.respond("API Connected to PostgreSQL")
        }
    }
}