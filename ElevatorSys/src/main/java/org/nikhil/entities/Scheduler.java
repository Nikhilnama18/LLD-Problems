package org.nikhil.entities;

import org.nikhil.enums.Direction;

import java.util.List;

public class Scheduler {
    public Elevator findNearestElevator(List<Elevator> elevators, Request request){

        Elevator bestElevator = null;
        Integer shortestDistance = Integer.MAX_VALUE;

        for (Elevator elevator: elevators){
            int distance = getDistance(elevator, request);

            if(distance < shortestDistance){
                bestElevator = elevator;
                shortestDistance = distance;
            }
        }

        return bestElevator;
    }

    private int getDistance(Elevator elevator, Request request){

        int distance = Math.abs(elevator.getCurrentFloor() - request.getSource());
        if(elevator.isIdle()){
            return distance;
        }

        if(canPickOnTheWay(elevator, request)){
            return distance;
        }

        return distance * 100;
    }

    private boolean canPickOnTheWay(Elevator elevator, Request request){
        if(elevator.getDirection() != request.getDirection())
            return  false;

        if(elevator.getDirection() == Direction.DOWN){
            return elevator.getCurrentFloor() >= request.getSource();
        }

        if(elevator.getDirection() == Direction.UP){
            return elevator.getCurrentFloor() <= request.getSource();
        }

        return false;
    }
}
