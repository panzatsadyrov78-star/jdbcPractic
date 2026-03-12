package org.example.dao;

import org.example.models.Book;

import java.util.List;

public interface BookDao {
    void createTable();
    void  dropTable();
    // TODO CRUD
    String insertBook(Book book);
    String updateBook(Long id, Book book);
    void deleteBook(long id);
    Book getById(long id);
    List<Book> getAllBooks();
    List<Book> getBooksByAuthorId(Long id);
}
