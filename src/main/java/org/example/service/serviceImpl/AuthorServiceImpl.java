package org.example.service.serviceImpl;

import org.example.models.Author;
import org.example.dao.AuthorDao;
import org.example.dao.daoImpl.AuthorDaoImpl;
import org.example.service.AuthorService;

import java.util.List;

public class AuthorServiceImpl implements AuthorService {
    private final AuthorDao authorDao=new AuthorDaoImpl();
    @Override
    public void createTable() {
        authorDao.createTable();

    }

    @Override
    public void dropTable() {
        authorDao.dropTable();

    }

    @Override
    public String insertAuthor(Author author) {

        return authorDao.insertAuthor(author);
    }

    @Override
    public String updateAuthor(Long id, Author author) {
        return authorDao.updateAuthor(id,author);
    }

    @Override
    public String deleteAuthor(Long id) {
        return "";
    }

    @Override
    public Author getById(Long id) {

        return authorDao.getById(id);
    }

    @Override
    public List<Author> getAllAuthors() {

        return  authorDao.getAllAuthors();
    }

    @Override
    public List<Author> getAuthorsByCountry(String country) {
        return authorDao.getAuthorsByCountry(country);
    }
}
