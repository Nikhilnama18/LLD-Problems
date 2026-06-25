package org.nikhil;

import org.nikhil.entities.ParkingService;
import org.nikhil.entities.Ticket;
import org.nikhil.entities.Vehicle;
import org.nikhil.enums.VehicleType;
import org.nikhil.strategy.SlotWiseFeeStrategy;

import java.util.Optional;

public class ParkingLotDemo {
    public static void main(){
        ParkingService parkingService = ParkingService.getInstance();

        Vehicle car1 = new Vehicle("TG15", VehicleType.TRUCK);
        Optional<Ticket> ticket = parkingService.parkVehicle(car1);
        if(ticket.isPresent()){
            Ticket parkingTicket = ticket.get();
        }
        parkingService.setFeeStrategy(new SlotWiseFeeStrategy());
        parkingService.unparkVehicle("TG15");
    }
}
