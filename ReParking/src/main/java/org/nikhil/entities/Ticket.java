package org.nikhil.entities;

import org.nikhil.enums.VehicleType;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

public class Ticket {
    private final UUID id;
    private final UUID vehicleId;
    private final UUID slotId;
    private final UUID floorId;
    private final VehicleType slotType;
    private final long arrivalTime;
    private long exitTime;

    public Ticket(UUID floorId, UUID slotId, UUID vehicleId, VehicleType slotType) {
        this.id = UUID.randomUUID();
        this.floorId = floorId;
        this.slotId = slotId;
        this.vehicleId = vehicleId;
        this.slotType = slotType;
        this.arrivalTime = new Date().getTime();
    }

    public UUID getSlotId() {
        return slotId;
    }

    public long getArrivalTime() {
        return arrivalTime;
    }

    public long getExitTime() {
        return exitTime;
    }

    public void setExitTime() {
        this.exitTime = new Date().getTime();
    }

    public VehicleType getSlotType() {
        return slotType;
    }
}
