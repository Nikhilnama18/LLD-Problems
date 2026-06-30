package org.nikhil.service;

import org.nikhil.entities.Member;
import org.nikhil.entities.Reservation;
import org.nikhil.entities.Room;
import org.nikhil.enums.RoomStatus;
import org.nikhil.enums.RoomType;

import java.time.LocalDate;
import java.util.*;

public class ReservationService {
    private static ReservationService service = null;
    private Map<String, Room>rooms;
    private Map<String, Member>members;
    private Map<String, Reservation>reservations;

    private Map<String, List<Reservation>>reservationsByRoomId;
    private Map<RoomType, List<Room>>roomsByRoomType;

    private ReservationService() {
        rooms = new HashMap<>();
        members = new HashMap<>();
        reservations = new HashMap<>();

        reservationsByRoomId = new HashMap<>();
        roomsByRoomType = new HashMap<>();
    }

    public static ReservationService getInstance(){
        if(service == null){
            service = new ReservationService();
        }
        return service;
    }

    public Member createMember(String name){
        Member member = new Member(name);
        members.put(member.getId(), member);
        return member;
    }

    public Room createRoom(RoomType roomType){
        Room room = new Room(roomType, RoomStatus.AVAILABLE);
        rooms.put(room.getId(), room);
        roomsByRoomType.computeIfAbsent(roomType, key-> new ArrayList<>()).add(room);
        return room;
    }

    public Reservation createReservation(String memberId, RoomType roomType, LocalDate checkIn, LocalDate checkOut){

        Member member = members.get(memberId);

        if(member == null){
            throw new IllegalArgumentException("Member does not exist");
        }

        Optional<Room> availableRoom = this.getAvailableRoom(roomType, checkIn, checkOut);

        if(availableRoom.isPresent()){
            Room room = availableRoom.get();

            Reservation res = new Reservation(room, member, checkIn, checkOut);
            reservations.put(res.getId(), res);
            reservationsByRoomId.computeIfAbsent(room.getId(), key-> new ArrayList<>()).add(res);
            return res;
        }

        System.out.println("No rooms available");
        return null;
    }

    public Room roomCheckIn(String reservationId){
        Reservation reservation = reservations.get(reservationId);

        if(reservation == null){
            throw new IllegalArgumentException("Reservation doesn't exist");
        }

        Room room = reservation.getRoom();
        room.setStatus(RoomStatus.OCCUPIED);
        return room;
    }

    public void roomCheckOut(String reservationId){
        Reservation reservation = reservations.get(reservationId);

        if(reservation == null){
            throw new IllegalArgumentException("Reservation doesn't exist");
        }

        Room room = reservation.getRoom();
        room.setStatus(RoomStatus.MAINTENANCE);
    }

    private Optional<Room> getAvailableRoom(RoomType roomType, LocalDate checkIn, LocalDate checkOut){
        List<Room>roomsOfType = roomsByRoomType.get(roomType);

        if(roomsOfType == null || roomsOfType.isEmpty()){
            return Optional.empty();
        }


        Optional<Room> availableRoom = roomsOfType.stream().
                filter(room -> {
                    List<Reservation> res = reservationsByRoomId.get(room.getId());
                    if(res ==null || res.isEmpty())
                        return true;
                    for(Reservation reservation: res){
                        if(reservation.isOverlap(checkIn, checkOut))
                            return false;
                    }
                    return true;
                }).findFirst();
        return availableRoom;
    }
}
