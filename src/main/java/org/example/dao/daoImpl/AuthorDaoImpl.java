package org.example.dao.daoImpl;

import org.example.models.Author;
import org.example.config.DatabaseConfig;
import org.example.dao.AuthorDao;

import java.sql.*;

import java.util.ArrayList;
import java.util.List;

public class AuthorDaoImpl implements AuthorDao {
    private final Connection connection = DatabaseConfig.getConnection();

    @Override
    public void createTable() {
        String sgl = "create table if not exists authors(id serial primary key," +
                "full_name varchar(50)," +
                "country varchar," +
                "email varchar(50) unique," +
                "birth_date date)";
        try {
            Statement statement = connection.createStatement();
            int i = statement.executeUpdate(sgl);
            System.out.println("Sussess " + i);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public void dropTable() {
        String sql = "drop table if exists authors";
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
            System.out.println("Table authors dropped");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    @Override
    public String insertAuthor(Author author) {
        String sql = "insert into authors(full_name,email,country,Birth_date) values(?,?,?,?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, author.getFullName());
            preparedStatement.setString(2, author.getEmail());
            preparedStatement.setString(3, author.getCountry());
            preparedStatement.setDate(4, Date.valueOf(author.getBirthDate()));
            preparedStatement.executeUpdate();
            return "Successfull inserted";
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return "Error";
        }

    }

    @Override
    public String updateAuthor(Long id, Author author) {
        String sql = "update authors set full_name = ?, email = ?, country=?, birth_date = ? where id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, author.getFullName());
            preparedStatement.setString(2, author.getEmail());
            preparedStatement.setString(3, author.getCountry());
            preparedStatement.setDate(4, Date.valueOf(author.getBirthDate()));
            preparedStatement.setLong(5, id);

            int result = preparedStatement.executeUpdate();

            if (result > 0) {
                return "Author updated successfully";
            } else {
                return "Author not found";
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return "Error while updating";
        }
    }

    @Override
    public String deleteAuthor(Long id) {
        return "";
    }

    @Override
    public Author getById(Long id) {
        String sql = "select * from authors where id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            Author author = new Author();
            while (resultSet.next()) {
                author.setId(resultSet.getLong("id"));
                author.setFullName(resultSet.getString("full_name"));
                author.setEmail(resultSet.getString("email"));
                author.setCountry(resultSet.getString("country"));
                author.setBirthDate(resultSet.getDate("birth_date").toLocalDate());
            }
            return author;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return getById(1L);

    }

    @Override
    public List<Author> getAllAuthors() {
        String sql = "select * from authors";
        List<Author> authors = new ArrayList<>();

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Author author = new Author();

                author.setId(resultSet.getLong("id"));
                author.setFullName(resultSet.getString("full_name"));
                author.setEmail(resultSet.getString("email"));
                author.setCountry(resultSet.getString("country"));
                author.setBirthDate(resultSet.getDate("birth_date").toLocalDate());

                authors.add(author);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return authors;


    }

    @Override
    public List<Author> getAuthorsByCountry(String country) {
        String sql = "select * from authors where country = ?";
        List<Author> authors = new ArrayList<>();

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, country);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Author author = new Author();

                author.setId(resultSet.getLong("id"));
                author.setFullName(resultSet.getString("full_name"));
                author.setEmail(resultSet.getString("email"));
                author.setCountry(resultSet.getString("country"));
                author.setBirthDate(resultSet.getDate("birth_date").toLocalDate());

                authors.add(author);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return authors;
    }
}
