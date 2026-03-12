package org.example.service.serviceImpl;

import org.example.dao.BookDao;
import org.example.dao.daoImpl.BookDaoImpl;
import org.example.models.Book;
import org.example.service.BookService;

import java.util.List;

public class BookServiceImpl implements BookService {

    private final BookDao bookDao = new BookDaoImpl();
    @Override
    public void createTable() {
        bookDao.createTable();

    }

    @Override
    public void dropTable() {

    }

    @Override
    public String insertBook(Book book) {
        return bookDao.insertBook(book);
    }

    @Override
    public String updateBook(Long id, Book book) {
        return "";
    }

    @Override
    public void deleteBook(long id) {

    }

    @Override
    public Book getById(long id) {
        return null;
    }

    @Override
    public List<Book> getAllBooks() {
        return null;
    }

    @Override
    public List<Book> getBooksByAuthorId(Long id) {
        return null;
    }
}
