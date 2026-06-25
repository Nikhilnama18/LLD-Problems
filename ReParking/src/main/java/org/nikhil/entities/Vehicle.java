package org.nikhil.entities;

import org.nikhil.enums.VehicleType;

import java.util.UUID;

public class Vehicle {
    private final UUID id;
    private final String licenseNumber;
    private final VehicleType vehicleType;

    public Vehicle(String licenseNumber, VehicleType vehicleType) {
        this.id = UUID.randomUUID();
        this.licenseNumber = licenseNumber;
        this.vehicleType = vehicleType;
    }

    public UUID getId() {
        return id;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }
}
