package org.example.service;

import org.example.models.Author;

import java.util.List;

public interface AuthorService {

    void createTable();
    void dropTable();
    String insertAuthor(Author author);
    String updateAuthor(Long id,Author author);
    String deleteAuthor (Long id);
    Author getById(Long id);
    List<Author> getAllAuthors();
    List<Author> getAuthorsByCountry(String country);



}
