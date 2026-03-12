package org.example;

import org.example.models.Author;
import org.example.models.Book;
import org.example.service.AuthorService;
import org.example.service.BookService;
import org.example.service.serviceImpl.AuthorServiceImpl;
import org.example.service.serviceImpl.BookServiceImpl;

import java.time.LocalDate;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
     AuthorService authorService=new AuthorServiceImpl();
        BookService bookService = new BookServiceImpl();

//        authorService.createTable();
//        authorService.insertAuthor(new Author("scsccc","dcsd@gmail.com",
//                "csccs", LocalDate.of(1930,2,12)));
////
//        System.out.println(authorService.getAllAuthors());
//        System.out.println(authorService.getAuthorsByCountry("USA"));

//        Author author = new Author("Onore de Balzak", "balzak@gmail.com", "Франция",
//                LocalDate.of(1799, 5, 20));
//
//        System.out.println(authorService.updateAuthor(10L, author));

        bookService.createTable();
        String s = bookService.insertBook(new Book("Война и мир", LocalDate.of(1877, 5, 21), 3, 1L));
    }
}
