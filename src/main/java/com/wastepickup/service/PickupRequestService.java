package com.wastepickup.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.wastepickup.dto.PickupRequestCreateDto;
import com.wastepickup.model.PickupRequest;
import com.wastepickup.model.PickupStatus;
import com.wastepickup.model.User;
import com.wastepickup.repository.PickupRequestRepository;

@Service
public class PickupRequestService {

    private final PickupRequestRepository pickupRequestRepository;

    public PickupRequestService(PickupRequestRepository pickupRequestRepository) {
        this.pickupRequestRepository = pickupRequestRepository;
    }

    public PickupRequest createPickup(User user, PickupRequestCreateDto dto) {

        PickupRequest pickup = new PickupRequest();
        pickup.setUser(user);
        pickup.setWasteType(dto.getWasteType());
        pickup.setPickupDate(dto.getPickupDate());
        pickup.setTimeSlot(dto.getTimeSlot());
        pickup.setStatus(PickupStatus.REQUESTED);
        pickup.setCreatedAt(LocalDateTime.now());

        return pickupRequestRepository.save(pickup);
    }
    
    public List<PickupRequest> getUserPickups(User user) {
        return pickupRequestRepository.findByUser(user);
    }

    // Get pickup by ID
    public PickupRequest getPickupById(Long pickupId) {
        return pickupRequestRepository.findById(pickupId)
                .orElseThrow(() -> new RuntimeException("Pickup not found with ID: " + pickupId));
    }

    // Get user's completed pickups
    public List<PickupRequest> getUserCompletedPickups(User user) {
        return pickupRequestRepository.findByUser(user).stream()
                .filter(p -> p.getStatus() == PickupStatus.COMPLETED)
                .collect(Collectors.toList());
    }

    // Get user's pending pickups
    public List<PickupRequest> getUserPendingPickups(User user) {
        return pickupRequestRepository.findByUser(user).stream()
                .filter(p -> p.getStatus() == PickupStatus.REQUESTED)
                .collect(Collectors.toList());
    }

    // Get user's assigned pickups
    public List<PickupRequest> getUserAssignedPickups(User user) {
        return pickupRequestRepository.findByUser(user).stream()
                .filter(p -> p.getStatus() == PickupStatus.ASSIGNED)
                .collect(Collectors.toList());
    }

    // Cancel pickup request
    public PickupRequest cancelPickup(Long pickupId) {
        PickupRequest pickup = getPickupById(pickupId);

        if (pickup.getStatus() != PickupStatus.REQUESTED) {
            throw new RuntimeException("Can only cancel REQUESTED pickups");
        }

        pickup.setStatus(PickupStatus.CANCELLED);
        return pickupRequestRepository.save(pickup);
    }

    // Get all pickups by status
    public List<PickupRequest> getPickupsByStatus(PickupStatus status) {
        return pickupRequestRepository.findByStatus(status);
    }

    // Count pickups by status
    public long countPickupsByStatus(PickupStatus status) {
        return pickupRequestRepository.findByStatus(status).size();
    }

    // Count user's pickups
    public long countUserPickups(User user) {
        return pickupRequestRepository.findByUser(user).size();
    }
}
