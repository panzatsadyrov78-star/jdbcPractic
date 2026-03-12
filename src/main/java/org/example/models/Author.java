package org.example.models;

import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

public class Author {
    private Long id;
    private String fullName;
    private String email;
    private String country;
    private LocalDate birthDate;

    public Author(String fullName, String email, String country, LocalDate birthDate) {
        this.fullName = fullName;
        this.email = email;
        this.country = country;
        this.birthDate = birthDate;
    }
}
