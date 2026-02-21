package com.library.librarymanagement.entity;

import jakarta.persistence.*;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private String publication;
    private Integer publicationYear;
    private Integer availableCopies;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    // Default constructor )
    public Book() {
    }

    // Constructor without id (creating new book)
    public Book(String title, String author, String publication,
                Integer publicationYear, Integer availableCopies, Genre genre) {
        this.title = title;
        this.author = author;
        this.publication = publication;
        this.publicationYear = publicationYear;
        this.availableCopies = availableCopies;
        this.genre = genre;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublication() {
        return publication;
    }

    public void setPublication(String publication) {
        this.publication = publication;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public Integer getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(Integer availableCopies) {
        this.availableCopies = availableCopies;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }
}
