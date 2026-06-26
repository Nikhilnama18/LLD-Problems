## Elevator
* Design a elevator system that has multiple elevators & accepts requests from user & assigns the nearest/fastest elevator as possible
* A elevator which moves up should continue to move up until it reaches the top or there are no more requests upside before moving down

### Requirements
* Multiple Elevator: The system manages multiple elevators.
* Request Handling: The system can handle requests to move to specific floors in a given direction (UP/DOWN).
* Direction Management: The elevator maintains and updates its current direction (UP, DOWN, IDLE).
* State Management: The elevator tracks its current floor, direction, and pending requests.
* Efficient Movement: The elevator processes requests in an efficient order (e.g., all UP requests, then all DOWN requests).
* Extensibility: Easy to add more elevators or advanced scheduling algorithms.

### Entities
* Request
  * id
  * source
  * destination
  * direction

* Elevator
  * id
  * currentFloor
  * direction
  * upRequests
  * downRequests
  * moveUp()
  * moveDown()

* ElevatorService
  * List<Elevator>elevators 
  * externalRequest()
  * internalRequest()
  * assignElevator()****

### Enum
* Direction
  * UP
  * DOWN
  * IDLE