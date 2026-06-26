package org.nikhil.entities;

import org.nikhil.enums.Direction;

import java.util.Collections;
import java.util.TreeSet;
import java.util.UUID;

public class Elevator {
    private final String id;
    private int currentFloor;
    private Direction direction;

    private TreeSet<Integer>upRequests;
    private TreeSet<Integer>downRequests;

    public Elevator(int currentFloor, Direction direction) {
        this.id = UUID.randomUUID().toString();
        this.currentFloor = currentFloor;
        this.direction = direction;

        upRequests = new TreeSet<>();
        downRequests = new TreeSet<>(Collections.reverseOrder());
    }

    public String getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public boolean isIdle(){
        return direction == Direction.IDLE;
    }

    public int getPendingRequests(){
        return  upRequests.size() + downRequests.size();
    }

    public TreeSet<Integer> getUpRequests() {
        return upRequests;
    }

    public TreeSet<Integer> getDownRequests() {
        return downRequests;
    }

    public void addRequest(int floor){

        if(floor < this.currentFloor){
            this.downRequests.add(floor);
        } else if (floor > this.currentFloor) {
            this.upRequests.add(floor);
        }else{
            System.out.println("Elevator & user is in same floor");
            return ;
        }

        if(direction == Direction.IDLE){
            move();
        }
    }

    private void moveUp(){
        if(upRequests.isEmpty()){
            if(!downRequests.isEmpty()){
                direction = Direction.DOWN;
                move();
            }else{
                direction = Direction.IDLE;
            }
            return ;
        }

        direction = Direction.UP;
        changeFloor(upRequests.pollFirst());

        if(upRequests.isEmpty()){
            if(!downRequests.isEmpty()){
                direction = Direction.DOWN;
                move();
            }else{
                direction = Direction.IDLE;
            }
        }
    }

    private void moveDown(){
        if(downRequests.isEmpty()){
            if(!upRequests.isEmpty()){
                direction = Direction.UP;
                move();
            }else{
                direction = Direction.IDLE;
            }
            return ;
        }

        direction = Direction.DOWN;
        changeFloor(downRequests.pollFirst());

        if(downRequests.isEmpty()){
            if(!upRequests.isEmpty()){
                direction = Direction.UP;
                move();
            }else{
                direction = Direction.IDLE;
            }
        }
    }

//    public void move(){
//        if(this.direction == Direction.UP){
//            moveUp();
//        }else if(direction == Direction.DOWN){
//            moveDown();
//        }else{
//
//            if(upRequests.isEmpty() && downRequests.isEmpty()){
//                direction = Direction.IDLE;
//                return ;
//            }else if(upRequests.isEmpty()){
//                moveDown();
//                return ;
//            }else if(downRequests.isEmpty()){
//                moveUp();
//                return ;
//            }
//
//            int distanceUp = Math.abs(currentFloor - upRequests.first());
//            int distanceDown = Math.abs(currentFloor - downRequests.first());
//
//            if(distanceUp < distanceDown){
//                moveUp();
//            }else{
//                moveDown();
//            }
//        }
//    }

    public void move() {
        while (!upRequests.isEmpty() || !downRequests.isEmpty()) {
            if (direction == Direction.IDLE) {
                chooseDirection();
            }

            if (direction == Direction.UP) {
                moveUp();
            } else if (direction == Direction.DOWN) {
                moveDown();
            }
        }

        direction = Direction.IDLE;
        System.out.println("Elevator " + id + " is now idle at floor " + currentFloor);
    }

    private void chooseDirection() {
        if (upRequests.isEmpty() && downRequests.isEmpty()) {
            direction = Direction.IDLE;
            return;
        }

        if (upRequests.isEmpty()) {
            direction = Direction.DOWN;
            return;
        }

        if (downRequests.isEmpty()) {
            direction = Direction.UP;
            return;
        }

        int nearestUpFloor = upRequests.first();
        int nearestDownFloor = downRequests.first();

        int distanceUp = Math.abs(currentFloor - nearestUpFloor);
        int distanceDown = Math.abs(currentFloor - nearestDownFloor);

        if (distanceUp <= distanceDown) {
            direction = Direction.UP;
        } else {
            direction = Direction.DOWN;
        }
    }

    private void changeFloor(Integer floor){
        System.out.println("Elevator " + id + " moved from " + currentFloor + " to floor " + floor );
        this.currentFloor = floor;
    }
}
