package org.nikhil.strategy;

import org.nikhil.entities.Book;

import java.util.Map;
import java.util.Optional;

public interface SearchStrategy {
    public Optional<Book> search(Map<String, Book>books, String searchString);
}
