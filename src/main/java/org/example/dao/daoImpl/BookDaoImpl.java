package org.example.dao.daoImpl;

import org.example.config.DatabaseConfig;
import org.example.dao.BookDao;
import org.example.models.Book;

import java.sql.*;
import java.util.List;

public class BookDaoImpl implements BookDao {
    private final Connection connection= DatabaseConfig.getConnection();
    @Override
    public void createTable() {
        String sql = "create table if not exists books(" +
                "id serial primary key," +
                "name varchar(50)," +
                "published_year date," +
                "price int," +
                "author_id bigint)";


        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
            System.out.println("Books table created");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    @Override
    public void dropTable() {

    }

    @Override
    public String insertBook(Book book) {
        String sql = "insert into books(name,published_year,price,author_id) values(?,?,?,?)";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, book.getName());
            preparedStatement.setDate(2, Date.valueOf(book.getPublishedYear()));
            preparedStatement.setInt(3, book.getPrice());
            preparedStatement.setLong(4, book.getAuthorId());

            preparedStatement.executeUpdate();

            return "Book inserted";

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return "Error";
        }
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
