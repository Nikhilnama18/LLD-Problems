package org.nikhil.entities;

import java.time.LocalDate;
import java.util.UUID;

public class Reservation {
    private final String id;
    private Room room;
    private Member member;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Reservation(Room room, Member member, LocalDate checkIn, LocalDate checkOut) {
        this.id = UUID.randomUUID().toString();
        this.room = room;
        this.member = member;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public String getId() {
        return id;
    }

    public Room getRoom() {
        return room;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public boolean isOverlap(LocalDate newCheckIn, LocalDate newCheckOut){
        return checkIn.isBefore(newCheckOut) && newCheckIn.isBefore(checkOut);
    }
}
