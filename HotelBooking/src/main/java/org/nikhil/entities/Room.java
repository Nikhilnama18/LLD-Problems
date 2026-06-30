package org.nikhil.entities;

import org.nikhil.enums.RoomStatus;
import org.nikhil.enums.RoomType;

import java.util.UUID;

public class Room {
    private final String id;
    private final RoomType type;
    private RoomStatus status;

    public Room(RoomType type, RoomStatus status) {
        this.id = UUID.randomUUID().toString();
        this.type = type;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public RoomType getType() {
        return type;
    }

    public RoomStatus getStatus() {
        return status;
    }

    public void setStatus(RoomStatus status){
        this.status = status;
    }
}
