package com.eduard034.routes

import com.eduard034.models.Author
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.util.concurrent.atomic.AtomicInteger


val authorsDB = mutableListOf<Author>()
val idAuthorCounter = AtomicInteger(1)

fun Route.authorRoutes() {
    route("/authors") {
        get {
            call.respond(authorsDB)
        }
        post {
            val newAuthor = call.receive<Author>()
            val savedAuthor = newAuthor.copy(id = idAuthorCounter.getAndIncrement())
            authorsDB.add(savedAuthor)
            call.respond(HttpStatusCode.Created, savedAuthor)
        }
    }
}