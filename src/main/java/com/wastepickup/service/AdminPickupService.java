package com.wastepickup.service;

import com.wastepickup.model.PickupRequest;
import com.wastepickup.model.PickupStatus;
import com.wastepickup.model.Vehicle;
import com.wastepickup.repository.PickupRequestRepository;
import com.wastepickup.repository.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminPickupService {

	private final PickupRequestRepository pickupRequestRepository;
	private final VehicleRepository vehicleRepository;

	public AdminPickupService(PickupRequestRepository pickupRequestRepository, VehicleRepository vehicleRepository) {
		this.pickupRequestRepository = pickupRequestRepository;
		this.vehicleRepository = vehicleRepository;
	}

	public PickupRequest assignVehicle(Long pickupId, Long vehicleId) {

		PickupRequest pickup = pickupRequestRepository.findById(pickupId)
				.orElseThrow(() -> new RuntimeException("Pickup not found"));

		Vehicle vehicle = vehicleRepository.findById(vehicleId)
				.orElseThrow(() -> new RuntimeException("Vehicle not found"));

		pickup.setVehicle(vehicle);
		pickup.setStatus(PickupStatus.ASSIGNED);

		return pickupRequestRepository.save(pickup);
	}

	public PickupRequest markCompleted(Long pickupId) {

		PickupRequest pickup = pickupRequestRepository.findById(pickupId)
				.orElseThrow(() -> new RuntimeException("Pickup not found"));

		if (pickup.getStatus() != PickupStatus.ASSIGNED) {
			throw new RuntimeException("Pickup must be ASSIGNED before completing");
		}

		pickup.setStatus(PickupStatus.COMPLETED);
		return pickupRequestRepository.save(pickup);
	}
}