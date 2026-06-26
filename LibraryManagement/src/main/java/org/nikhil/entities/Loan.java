package org.nikhil.entities;

import java.time.LocalDateTime;
import java.util.UUID;

public class Loan {
    private String id;
    private String bookId;
    private String bookCopyId;
    private String userId;
    private LocalDateTime borrowedOn;
    private LocalDateTime returnedOn;

    public Loan(String bookId, String bookCopyId, String userId) {
        this.id = UUID.randomUUID().toString();
        this.bookId = bookId;
        this.bookCopyId = bookCopyId;
        this.userId = userId;
        this.borrowedOn = LocalDateTime.now();
    }

    public void setReturned() {
        this.returnedOn = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getBookCopyId() {
        return bookCopyId;
    }
}
