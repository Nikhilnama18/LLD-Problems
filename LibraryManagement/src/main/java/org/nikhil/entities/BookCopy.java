package org.nikhil.entities;

import org.nikhil.enums.BookStatus;

import java.util.UUID;

public class BookCopy {
    private final String  id;
    private final String bookId;
    private BookStatus status;

    public BookCopy(String  bookId) {
        this.id = UUID.randomUUID().toString();
        this.bookId = bookId;
        this.status = BookStatus.AVAILABLE;
    }

    public String getId() {
        return id;
    }

    public String getBookId() {
        return bookId;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void setStatus(BookStatus status){
        this.status = status;
    }
}
