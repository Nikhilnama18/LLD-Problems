package org.nikhil.entities;

import org.nikhil.enums.VehicleType;
import org.nikhil.exceptions.InvalidParking;

import java.util.UUID;

public class ParkingSlot {
    private final UUID id;
    private final VehicleType slotType;
    private Vehicle vehicle;

    public ParkingSlot(VehicleType slotType) {
        this.id = UUID.randomUUID();
        this.slotType = slotType;
    }

    public UUID getId() {
        return id;
    }

    public VehicleType getSlotType() {
        return slotType;
    }

    public  boolean isAvailable(){
        return vehicle==null;
    }

    public void parkVehicle(Vehicle vehicle){
        if(!this.isAvailable()){
            throw new InvalidParking("Parking Slot already occupied");
        }

        if(vehicle.getVehicleType().getValue() > slotType.getValue()){
            throw new InvalidParking("Can't park vehicle "  + vehicle.getVehicleType() + " in slot " + this.getSlotType() );
        }

        this.vehicle = vehicle;
    }

    public Vehicle unparkVehicle(){
        if(this.isAvailable()){
            throw  new InvalidParking("Slot is empty");
        }

        return this.vehicle;
    }
}
