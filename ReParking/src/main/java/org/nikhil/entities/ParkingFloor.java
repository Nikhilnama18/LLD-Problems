package org.nikhil.entities;

import org.nikhil.enums.VehicleType;

import java.util.*;

public class ParkingFloor {
    private UUID id;
    private Map<VehicleType, List<ParkingSlot>>parkingSlots;

    public ParkingFloor() {
        this.id = UUID.randomUUID();
        parkingSlots = new HashMap<>();
    }

    public void addSlot(ParkingSlot parkingSlot){

        parkingSlots.computeIfAbsent(parkingSlot.getSlotType(), key-> new ArrayList<>()).add(parkingSlot);
    }

    public Optional<ParkingSlot> getParkingSlot(VehicleType reqSlotType){
        List<ParkingSlot>slots = parkingSlots.get(reqSlotType);

        for(int i=0; i<slots.size(); i++){
            if(slots.get(i).isAvailable()){
                return Optional.ofNullable(slots.get(i));
            }
        }

        return Optional.empty();
    }

    public UUID getId() {
        return id;
    }
}
