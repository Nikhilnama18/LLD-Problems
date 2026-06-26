package org.nikhil;

import org.nikhil.entities.Elevator;
import org.nikhil.entities.Request;
import org.nikhil.entities.Scheduler;
import org.nikhil.enums.Direction;

import java.util.ArrayList;
import java.util.List;

public class ElevatorService {
    private static ElevatorService elevatorServiceInstance = null;
    private List<Elevator> elevators;
    private Scheduler scheduler;

    private ElevatorService(){
        elevators = new ArrayList<>();
        scheduler = new Scheduler();
    }

    public static ElevatorService getInstance(){
        if(elevatorServiceInstance == null){
            elevatorServiceInstance = new ElevatorService();
        }
        return elevatorServiceInstance;
    }

    public void addElevator(Elevator elevator){
        elevators.add(elevator);
    }

    public Elevator externalRequest(int source, Direction direction){
        Request request = new Request(source, source, direction);
        Elevator elevator = scheduler.findNearestElevator(elevators, request);

        System.out.println("Elevator " + elevator.getId() + " is assigned");
        elevator.addRequest(source);
        return elevator;
    }

    public void internalRequest(String  elevatorId, int destination){
        Elevator elevator = getElevator(elevatorId);

        if(elevator == null){
            throw new IllegalArgumentException("Invalid elevator id " + elevatorId);
        }

        elevator.addRequest(destination);
    }

    private Elevator getElevator(String elevatorId){
        for(Elevator elevator : elevators){
            if(elevator.getId() == elevatorId){
                return  elevator;
            }
        }
        return null;
    }


}
