package org.nikhil.exceptions;

public class InvalidParking extends RuntimeException {
    public InvalidParking(String message) {
        super(message);
    }
}
