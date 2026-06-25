package org.nikhil.strategy;

import org.nikhil.entities.Ticket;
import org.nikhil.enums.VehicleType;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

public class SlotWiseFeeStrategy implements FeeStrategy{

    private Map<VehicleType, Double> slotPrice = Map.of(
            VehicleType.BIKE, 5.0,
            VehicleType.CAR, 10.0,
            VehicleType.TRUCK, 15.0
    );

    @Override
    public double getPrice(Ticket ticket) {

        Instant entry = Instant.ofEpochMilli(ticket.getArrivalTime());
        Instant exit = Instant.ofEpochMilli(ticket.getExitTime());

        long duration = Duration.between(entry, entry).toMinutes();

        long hoursParked = (long) Math.ceil(duration / 60.0) + 1;

        return hoursParked * slotPrice.get(ticket.getSlotType());
    }
}
