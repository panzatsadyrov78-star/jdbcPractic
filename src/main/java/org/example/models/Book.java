package org.example.models;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class Book {
    private Long id;
    private String name;
    private LocalDate publishedYear;
    private int price;
    private Long authorId;

    public Book(Long id, String name, LocalDate publishedYear, int price, Long authorId) {
        this.id = id;
        this.name = name;
        this.publishedYear = publishedYear;
        this.price = price;
        this.authorId = authorId;
    }

    public Book(String name, LocalDate publishedYear, int price, Long authorId) {
        this.name = name;
        this.publishedYear = publishedYear;
        this.price = price;
        this.authorId = authorId;
    }


    }



