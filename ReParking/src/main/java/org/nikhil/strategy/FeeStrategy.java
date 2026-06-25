package org.nikhil.strategy;

import org.nikhil.entities.Ticket;

import java.util.UUID;

public interface FeeStrategy {
    public double getPrice(Ticket ticket);
}
