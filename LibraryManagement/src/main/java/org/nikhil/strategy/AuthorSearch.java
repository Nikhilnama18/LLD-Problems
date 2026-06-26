package org.nikhil.strategy;

import org.nikhil.entities.Book;

import java.util.Map;
import java.util.Optional;

public class AuthorSearch implements SearchStrategy{
    @Override
    public Optional<Book> search(Map<String, Book> books, String searchString) {
        Book book = books.get(searchString);
        if(book==null)
            return Optional.empty();

        return Optional.of(book);
    }
}
