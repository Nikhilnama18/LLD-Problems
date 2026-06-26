package org.nikhil;

import org.nikhil.entities.Elevator;
import org.nikhil.enums.Direction;

public class ElevatorDemo {
    public static void main(){
        ElevatorService elevatorService = ElevatorService.getInstance();

        Elevator e1 = new Elevator(0, Direction.IDLE);
        Elevator e2 = new Elevator(0, Direction.IDLE);
        Elevator e3 = new Elevator(0, Direction.IDLE);

        elevatorService.addElevator(e1);
        elevatorService.addElevator(e2);
        elevatorService.addElevator(e3);

        Elevator ele = elevatorService.externalRequest(3, Direction.DOWN);
        elevatorService.externalRequest(4, Direction.UP);
        elevatorService.externalRequest(1, Direction.DOWN);
        elevatorService.internalRequest(ele.getId(), 1);
    }
}
