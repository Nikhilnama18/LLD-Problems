package org.nikhil.entities;

import java.util.UUID;

public class Book {
    private String id;
    private final String name;
    private final String author;
    private final String ISBN;

    public Book(String name, String author, String ISBN) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.author = author;
        this.ISBN = ISBN;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public String getISBN() {
        return ISBN;
    }
}
