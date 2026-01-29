package com.wastepickup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wastepickup.model.User;
import com.wastepickup.model.Vehicle;
import com.wastepickup.repository.VehicleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    // Create a new vehicle
    public Vehicle createVehicle(Vehicle vehicle) {
        if (vehicleRepository.findAll().stream()
                .anyMatch(v -> v.getVehicleNumber().equals(vehicle.getVehicleNumber()))) {
            throw new RuntimeException("Vehicle with this number already exists");
        }
        return vehicleRepository.save(vehicle);
    }

    // Get vehicle by ID
    public Vehicle getVehicleById(Long vehicleId) {
        return vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with ID: " + vehicleId));
    }

    // Get all vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Get vehicles by area
    public List<Vehicle> getVehiclesByArea(String area) {
        return vehicleRepository.findByAreaAndActiveTrue(area);
    }

    // Update vehicle
    public Vehicle updateVehicle(Long vehicleId, Vehicle vehicleDetails) {
        Vehicle vehicle = getVehicleById(vehicleId);
        
        if (vehicleDetails.getVehicleNumber() != null) {
            vehicle.setVehicleNumber(vehicleDetails.getVehicleNumber());
        }
        if (vehicleDetails.getArea() != null) {
            vehicle.setArea(vehicleDetails.getArea());
        }
        
        return vehicleRepository.save(vehicle);
    }

    // Deactivate vehicle
    public Vehicle deactivateVehicle(Long vehicleId) {
        Vehicle vehicle = getVehicleById(vehicleId);
        vehicle.setActive(false);
        return vehicleRepository.save(vehicle);
    }

    // Activate vehicle
    public Vehicle activateVehicle(Long vehicleId) {
        Vehicle vehicle = getVehicleById(vehicleId);
        vehicle.setActive(true);
        return vehicleRepository.save(vehicle);
    }

    // Delete vehicle
    public void deleteVehicle(Long vehicleId) {
        if (!vehicleRepository.existsById(vehicleId)) {
            throw new RuntimeException("Vehicle not found with ID: " + vehicleId);
        }
        vehicleRepository.deleteById(vehicleId);
    }
}
