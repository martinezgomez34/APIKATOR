package com.eduard034.repositories

import com.eduard034.config.DatabaseFactory.dbQuery
import com.eduard034.models.Book
import com.eduard034.models.BooksTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq

interface BookRepository {
    suspend fun allBooks(): List<Book>
    suspend fun bookById(id: Int): Book?
    suspend fun createBook(book: Book): Book
    suspend fun updateBook(id: Int, book: Book): Boolean
    suspend fun deleteBook(id: Int): Boolean
}

class BookRepositoryImpl : BookRepository {

    private fun resultRowToBook(row: ResultRow) = Book(
        id = row[BooksTable.id],
        title = row[BooksTable.title],
        authorId = row[BooksTable.authorId],
        year = row[BooksTable.year]
    )

    override suspend fun allBooks(): List<Book> = dbQuery {
        BooksTable.selectAll().map(::resultRowToBook)
    }

    override suspend fun bookById(id: Int): Book? = dbQuery {
        BooksTable
            .selectAll() 
            .where { BooksTable.id eq id } 
            .map(::resultRowToBook)
            .singleOrNull()
    }

    override suspend fun createBook(book: Book): Book = dbQuery {
        val insertStatement = BooksTable.insert {
            it[title] = book.title
            it[authorId] = book.authorId
            it[year] = book.year
        }
        insertStatement.resultedValues?.single()?.let(::resultRowToBook)!!
    }

    override suspend fun updateBook(id: Int, book: Book): Boolean = dbQuery {
        BooksTable.update({ BooksTable.id eq id }) {
            it[title] = book.title
            it[authorId] = book.authorId
            it[year] = book.year
        } > 0
    }

    override suspend fun deleteBook(id: Int): Boolean = dbQuery {
        BooksTable.deleteWhere { BooksTable.id eq id } > 0
    }
}