package org.nikhil.strategy;

import org.nikhil.entities.Ticket;

import java.time.Duration;
import java.time.Instant;

public class FlatRateFeeStrategy implements FeeStrategy{

    private static final double SLOT_PRICE_PER_HOUR = 10.00;

    @Override
    public double getPrice(Ticket ticket) {

        Instant entry = Instant.ofEpochMilli(ticket.getArrivalTime());
        Instant exit = Instant.ofEpochMilli(ticket.getExitTime());

        long duration = Duration.between(entry, entry).toMinutes();

        long hoursParked = (long) Math.ceil(duration / 60.0) + 1;

        return hoursParked * SLOT_PRICE_PER_HOUR;
    }
}
