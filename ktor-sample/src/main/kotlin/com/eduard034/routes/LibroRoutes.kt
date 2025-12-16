package com.eduard034.routes

import com.eduard034.models.Book
import com.eduard034.repositories.BookRepository
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.bookRoutes(repository: BookRepository) {
    
    route("/books") {
        
        get {
            val books = repository.allBooks()
            call.respond(books)
        }

        get("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "Invalid ID")
                return@get
            }
            
            val book = repository.bookById(id)
            if (book != null) call.respond(book)
            else call.respond(HttpStatusCode.NotFound, "Book not found")
        }

        post {
            val params = call.receive<Book>()
            val createdBook = repository.createBook(params)
            call.respond(HttpStatusCode.Created, createdBook)
        }

        put("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            val params = call.receive<Book>()
            if (id == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@put
            }

            val updated = repository.updateBook(id, params)
            if (updated) call.respond(HttpStatusCode.OK, "Book updated")
            else call.respond(HttpStatusCode.NotFound)
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id != null && repository.deleteBook(id)) {
                call.respond(HttpStatusCode.OK, "Book deleted")
            } else {
                call.respond(HttpStatusCode.NotFound)
            }
        }
    }
}