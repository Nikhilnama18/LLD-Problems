package org.nikhil.entities;

import org.nikhil.enums.VehicleType;
import org.nikhil.strategy.FeeStrategy;
import org.nikhil.strategy.FlatRateFeeStrategy;

import java.util.*;

public class ParkingService {
    private static ParkingService parkingServiceInstance;
    private List<ParkingFloor> parkingFloors;
    private Map<String, Ticket> tickets;
    private FeeStrategy feeStrategy;
    private Map<UUID, ParkingSlot>parkedSlots;

    private ParkingService(){
        parkingFloors = new ArrayList<>();
        tickets = new HashMap<>();
        feeStrategy = null;
        parkedSlots = new HashMap<>();
        init();
    };

    public void setFeeStrategy(FeeStrategy feeStrategy) {
        this.feeStrategy = feeStrategy;
    }

    public static synchronized ParkingService getInstance(){
        if(parkingServiceInstance == null){
            parkingServiceInstance = new ParkingService();
        }
        return parkingServiceInstance;
    }

    private ParkingFloor createParkingFloor(){
        ParkingFloor floor = new ParkingFloor();

        for(int i=0; i<10;i++){
            VehicleType vehicleType = VehicleType.getRandomType();
            ParkingSlot slot = new ParkingSlot(vehicleType);
            floor.addSlot(slot);
        }

        return floor;
    }

    private void init(){
        for(int i=0; i<3; i++){
            parkingFloors.add(createParkingFloor());
        }
    }

    public Optional<Ticket> parkVehicle(Vehicle vehicle){
        Optional<ParkingSlot> availableSlot = null;
        for(int i =0; i<parkingFloors.size(); i++){
            availableSlot = parkingFloors.get(i).getParkingSlot(vehicle.getVehicleType());

            if(availableSlot.isPresent()){
                ParkingSlot slot = availableSlot.get();
                slot.parkVehicle(vehicle);
                Ticket ticket = new Ticket(parkingFloors.get(i).getId(), slot.getId(), vehicle.getId(), slot.getSlotType() );
                tickets.put(vehicle.getLicenseNumber(), ticket);
                parkedSlots.put(slot.getId(), slot);
                return Optional.of(ticket);
            }
        }
        return Optional.empty();
    }


    public Optional<Double> unparkVehicle(String vehicleNumber){
        Ticket ticket = tickets.remove(vehicleNumber);

        if(ticket == null){
            System.out.println("Ticket not found");
            return Optional.empty();
        }

        ticket.setExitTime();
        ParkingSlot slot = parkedSlots.get(ticket.getSlotId());
        slot.unparkVehicle();

        if(feeStrategy == null){
            this.feeStrategy = new FlatRateFeeStrategy();
        }

        Double price = feeStrategy.getPrice(ticket);
        System.out.println("Parking price is " + price);
        return Optional.of(price);
    }








}
