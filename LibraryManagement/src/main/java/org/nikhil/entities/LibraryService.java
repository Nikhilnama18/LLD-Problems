package org.nikhil.entities;

import org.nikhil.enums.BookStatus;
import org.nikhil.strategy.AuthorSearch;
import org.nikhil.strategy.ISBNSearch;
import org.nikhil.strategy.NameSearch;
import org.nikhil.strategy.SearchStrategy;

import java.util.*;

public class LibraryService {
    private static LibraryService libraryServiceInstance;
    private Map<String, Book>books;

    private Map<String , Book> authorToBook;
    private Map<String, Book> nameToBook;
    private Map<String, Book> isbnToBook;

    private Map<String, Member> members;

    private Map<String, List<BookCopy>> bookCopies;
    private Map<String, BookCopy> copyById;

    private Map<String, Loan>borrows;


    private LibraryService(){
        books = new HashMap<>();
        authorToBook = new HashMap<>();
        nameToBook = new HashMap<>();
        isbnToBook = new HashMap<>();
        members = new HashMap<>();
        bookCopies = new HashMap<>();
        copyById = new HashMap<>();
        borrows = new HashMap<>();
    }

    public static LibraryService getInstance(){
        if(libraryServiceInstance == null){
            libraryServiceInstance = new LibraryService();
        }
        return libraryServiceInstance;
    }

    public Book createBook(String title, String author, String isbn, int copies){
        Book book = new Book(title, author, isbn);
        books.put(book.getId(), book);

        for(int i=0; i<copies; i++){
            BookCopy copy= new BookCopy(book.getId());
            copyById.put(copy.getId(), copy);
            bookCopies.computeIfAbsent(book.getId(), key-> new ArrayList<>()).add(copy);
        }

        authorToBook.put(author, book);
        nameToBook.put(title, book);
        isbnToBook.put(isbn, book);

        return book;
    }

    public Member createMember(String name){
        Member mem = new Member(name);
        members.put(mem.getId(), mem);

        return mem;
    }

    public Optional<Book> searchByName(String name){
        SearchStrategy searchStrategy = new NameSearch();
        return searchStrategy.search(nameToBook, name);
    }

    public Optional<Book> searchByAuthor(String author){
        SearchStrategy searchStrategy = new AuthorSearch();
        return searchStrategy.search(authorToBook, author);
    }

    public Optional<Book> searchByISBN(String isbn){
        SearchStrategy searchStrategy = new ISBNSearch();
        return searchStrategy.search(isbnToBook, isbn);
    }

    public Optional<BookCopy> borrowBook(Member member, String bookId){
        List<BookCopy>copies = bookCopies.get(bookId);

        Optional<BookCopy> copy = copies.stream().filter(cy-> {
            if(cy.getId() == bookId && cy.getStatus() == BookStatus.AVAILABLE)
                return true;
            return false;
        }).findFirst();

        if(copy.isPresent()){
            BookCopy bookCopy = copy.get();
            Loan loan = new Loan(bookCopy.getBookId(), bookCopy.getId(), member.getId());
            bookCopy.setStatus(BookStatus.BORROWED);
            borrows.put(loan.getId(), loan);
        }
        return copy;
    }

    public void returnBook(String loanId){
        Loan loan = borrows.get(loanId);

        if(loan == null){
            throw  new IllegalArgumentException("Invalid Load Id");
        }

        BookCopy copy = copyById.get(loan.getBookCopyId());
        copy.setStatus(BookStatus.AVAILABLE);
        loan.setReturned();
    }
}
