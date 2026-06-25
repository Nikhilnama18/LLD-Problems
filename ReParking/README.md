## Parking Lot

### Requirements
* Design a Parking lot that has multiple floors & provides 3 kinds of parking slots (BIKE, CAR, JEEP)
* A vehicle can park in an available parking spot & if no parking spot of similar vehicle type is available it can occupy larger parking spot.
* We will charge 5, 10 & 15 as parking fees for each parking slot respectively
* A vehicle should be allocated nearest parking slot available

### Entities
* ParkingFloor
  * id
  * Map<VehicleType, List<ParkingSlot>>slotsByType
  * getSlotFor(VehicleType)

* ParkingSlot
  * id
  * slotType
  * vehicle
  * isAvailable()
  * parkVehicle(Vehicle)
  * unparkVehicle()

* Vehicle
  * id
  * licenseNumber
  * vehicleType
  * getLicenceNumber()
  * getVehicleType()

* Ticket
  * id
  * vehicleLicenseNumber
  * parkingSlotId
  * parkingFloor
  * vehicleType
  * slotType
  * arrivalTime
  * leavingTime
  * getArrivalTime()
  * getLeavingTime()
  * getParkingSlotType()

* ParkingService
  * List<ParkingFloor>parkingFloors
  * Map<ticketId, Ticket>Tickets
  * List<Vehicle>vehicles
  * parkVehicle(Vehicle)
  * unparkVehicle(ticketId)
  * getPrice(ticketId)

* Fee
  * Map<VehicleType, Int>priceForSlot
  * getPrice(ticketId)****

### ENUM
* VehicleType
  * CAR
  * BIKE
  * TRUCK