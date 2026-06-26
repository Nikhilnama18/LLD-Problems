package org.nikhil.entities;

import org.nikhil.enums.Direction;

import java.util.UUID;

public class Request {
    private final String id;
    private final int source;
    private final int destination;
    private final Direction direction;

    public Request(int source, int destination, Direction direction) {
        this.id = UUID.randomUUID().toString();
        this.source = source;
        this.destination = destination;

        if(direction == Direction.IDLE){
            throw  new IllegalArgumentException("Can't request for idle direction");
        }

        this.direction = direction;
    }

    public int getSource() {
        return source;
    }

    public int getDestination() {
        return destination;
    }

    public Direction getDirection() {
        return direction;
    }
}
