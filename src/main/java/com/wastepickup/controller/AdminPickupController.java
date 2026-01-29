package com.wastepickup.controller;

import com.wastepickup.model.PickupRequest;
import com.wastepickup.model.PickupStatus;
import com.wastepickup.model.Vehicle;
import com.wastepickup.service.AdminPickupService;
import com.wastepickup.service.PickupRequestService;
import com.wastepickup.service.VehicleService;
import com.wastepickup.repository.PickupRequestRepository;
import com.wastepickup.repository.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/admin")
public class AdminPickupController {

	private final PickupRequestRepository pickupRequestRepository;
	private final AdminPickupService adminPickupService;
	private final VehicleRepository vehicleRepository;
	private final VehicleService vehicleService;
	private final PickupRequestService pickupRequestService;

	public AdminPickupController(PickupRequestRepository pickupRequestRepository,
			AdminPickupService adminPickupService,
			VehicleRepository vehicleRepository,
			VehicleService vehicleService,
			PickupRequestService pickupRequestService) {
		this.pickupRequestRepository = pickupRequestRepository;
		this.adminPickupService = adminPickupService;
		this.vehicleRepository = vehicleRepository;
		this.vehicleService = vehicleService;
		this.pickupRequestService = pickupRequestService;
	}

	// ============ PICKUP MANAGEMENT ============
	// 1️⃣ View pending pickup requests
	@GetMapping("/pickups/pending")
	public List<PickupRequest> getPendingPickups() {
		return pickupRequestRepository.findByStatus(PickupStatus.REQUESTED);
	}

	// 2️⃣ View assigned pickups
	@GetMapping("/pickups/assigned")
	public List<PickupRequest> getAssignedPickups() {
		return pickupRequestRepository.findByStatus(PickupStatus.ASSIGNED);
	}

	// 3️⃣ View completed pickups
	@GetMapping("/pickups/completed")
	public List<PickupRequest> getCompletedPickups() {
		return pickupRequestRepository.findByStatus(PickupStatus.COMPLETED);
	}

	// 4️⃣ View all pickups
	@GetMapping("/pickups/all")
	public List<PickupRequest> getAllPickups() {
		return pickupRequestRepository.findAll();
	}

	// 5️⃣ Get pickup by ID
	@GetMapping("/pickups/{pickupId}")
	public PickupRequest getPickupById(@PathVariable Long pickupId) {
		return pickupRequestService.getPickupById(pickupId);
	}

	// 6️⃣ Assign vehicle
	@PostMapping("/pickups/{pickupId}/assign/{vehicleId}")
	public PickupRequest assignVehicle(@PathVariable Long pickupId, @PathVariable Long vehicleId) {
		return adminPickupService.assignVehicle(pickupId, vehicleId);
	}

	// 7️⃣ Complete pickup
	@PostMapping("/pickups/{pickupId}/complete")
	public PickupRequest completePickup(@PathVariable Long pickupId) {
		return adminPickupService.markCompleted(pickupId);
	}

	// 8️⃣ Reassign vehicle to a pickup
	@PostMapping("/pickups/{pickupId}/reassign/{vehicleId}")
	public PickupRequest reassignVehicle(@PathVariable Long pickupId, @PathVariable Long vehicleId) {
		PickupRequest pickup = pickupRequestService.getPickupById(pickupId);
		Vehicle vehicle = vehicleService.getVehicleById(vehicleId);
		pickup.setVehicle(vehicle);
		return pickupRequestRepository.save(pickup);
	}

	// ============ VEHICLE MANAGEMENT ============
	// 9️⃣ Get all vehicles
	@GetMapping("/vehicles")
	public List<Vehicle> getAllVehicles() {
		return vehicleService.getAllVehicles();
	}

	// 🔟 Get vehicles by area
	@GetMapping("/vehicles/area/{area}")
	public List<Vehicle> getVehiclesByArea(@PathVariable String area) {
		return vehicleService.getVehiclesByArea(area);
	}

	// 1️⃣1️⃣ Get vehicle by ID
	@GetMapping("/vehicles/{vehicleId}")
	public Vehicle getVehicleById(@PathVariable Long vehicleId) {
		return vehicleService.getVehicleById(vehicleId);
	}

	// 1️⃣2️⃣ Create new vehicle
	@PostMapping("/vehicles")
	public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle vehicle) {
		Vehicle createdVehicle = vehicleService.createVehicle(vehicle);
		return new ResponseEntity<>(createdVehicle, HttpStatus.CREATED);
	}

	// 1️⃣3️⃣ Update vehicle
	@PutMapping("/vehicles/{vehicleId}")
	public Vehicle updateVehicle(@PathVariable Long vehicleId, @RequestBody Vehicle vehicleDetails) {
		return vehicleService.updateVehicle(vehicleId, vehicleDetails);
	}

	// 1️⃣4️⃣ Deactivate vehicle
	@PatchMapping("/vehicles/{vehicleId}/deactivate")
	public Vehicle deactivateVehicle(@PathVariable Long vehicleId) {
		return vehicleService.deactivateVehicle(vehicleId);
	}

	// 1️⃣5️⃣ Activate vehicle
	@PatchMapping("/vehicles/{vehicleId}/activate")
	public Vehicle activateVehicle(@PathVariable Long vehicleId) {
		return vehicleService.activateVehicle(vehicleId);
	}

	// 1️⃣6️⃣ Delete vehicle
	@DeleteMapping("/vehicles/{vehicleId}")
	public ResponseEntity<String> deleteVehicle(@PathVariable Long vehicleId) {
		vehicleService.deleteVehicle(vehicleId);
		return ResponseEntity.ok("Vehicle deleted successfully");
	}

	// ============ STATISTICS & REPORTS ============
	// 1️⃣7️⃣ Get dashboard statistics
	@GetMapping("/statistics")
	public ResponseEntity<Map<String, Object>> getStatistics() {
		Map<String, Object> stats = new HashMap<>();
		stats.put("totalPickups", pickupRequestRepository.findAll().size());
		stats.put("pendingPickups", pickupRequestService.countPickupsByStatus(PickupStatus.REQUESTED));
		stats.put("assignedPickups", pickupRequestService.countPickupsByStatus(PickupStatus.ASSIGNED));
		stats.put("completedPickups", pickupRequestService.countPickupsByStatus(PickupStatus.COMPLETED));
		stats.put("cancelledPickups", pickupRequestService.countPickupsByStatus(PickupStatus.CANCELLED));
		stats.put("totalVehicles", vehicleService.getAllVehicles().size());
		stats.put("activeVehicles", vehicleService.getAllVehicles().stream().filter(Vehicle::isActive).count());
		return ResponseEntity.ok(stats);
	}

	// 1️⃣8️⃣ Get pickups by status count
	@GetMapping("/pickups/status/{status}")
	public ResponseEntity<Map<String, Object>> getPickupCountByStatus(@PathVariable String status) {
		Map<String, Object> response = new HashMap<>();
		try {
			PickupStatus pickupStatus = PickupStatus.valueOf(status.toUpperCase());
			long count = pickupRequestService.countPickupsByStatus(pickupStatus);
			response.put("status", pickupStatus);
			response.put("count", count);
			return ResponseEntity.ok(response);
		} catch (IllegalArgumentException e) {
			response.put("error", "Invalid status: " + status);
			return ResponseEntity.badRequest().body(response);
		}
	}
}
