package com.eduard034.models

import kotlinx.serialization.Serializable
import org.jetbrains.exposed.sql.Table

@Serializable
data class Book(
    val id: Int,
    val title: String,
    val authorId: Int,
    val year: Int
)

object BooksTable : Table("books") {
    val id = integer("id").autoIncrement()
    val title = varchar("title", 128)
    val authorId = integer("author_id")
    val year = integer("year")

    override val primaryKey = PrimaryKey(id)
}