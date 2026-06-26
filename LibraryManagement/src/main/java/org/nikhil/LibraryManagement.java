package org.nikhil;

import org.nikhil.entities.Book;
import org.nikhil.entities.LibraryService;
import org.nikhil.entities.Member;

import java.util.Optional;

public class LibraryManagement {
    public static void main(){
        LibraryService libraryService = LibraryService.getInstance();

        libraryService.createBook("Tick", "John", "12B1", 3);
        libraryService.createBook("Boom", "Laurcane", "342W1", 2);

        Member nick = libraryService.createMember("Nick");
        Member Suhas = libraryService.createMember("Suhas");
        Member Vihar = libraryService.createMember("Vihar");

        Optional<Book> tickOp = libraryService.searchByName("Tick");
        if(tickOp.isPresent()){
            Book tick = tickOp.get();
            libraryService.borrowBook(nick,tick.getId());
        }




    }
}
