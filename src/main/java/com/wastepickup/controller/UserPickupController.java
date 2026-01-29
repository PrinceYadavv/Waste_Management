package com.wastepickup.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wastepickup.dto.PickupRequestCreateDto;
import com.wastepickup.model.PickupRequest;
import com.wastepickup.service.CurrentUserService;
import com.wastepickup.service.PickupRequestService;

@RestController
@RequestMapping("/user/pickups")
public class UserPickupController {

    private final PickupRequestService pickupRequestService;
    private final CurrentUserService currentUserService;

    public UserPickupController(PickupRequestService pickupRequestService,
                                CurrentUserService currentUserService) {
        this.pickupRequestService = pickupRequestService;
        this.currentUserService = currentUserService;
    }

    // 1️⃣ Create new pickup request
    @PostMapping
    public ResponseEntity<PickupRequest> createPickup(@RequestBody PickupRequestCreateDto dto) {
        PickupRequest pickup = pickupRequestService.createPickup(
                currentUserService.getCurrentUser(), dto);
        return new ResponseEntity<>(pickup, HttpStatus.CREATED);
    }

    // 2️⃣ Get all user's pickups
    @GetMapping("/my")
    public ResponseEntity<List<PickupRequest>> myPickups() {
        List<PickupRequest> pickups = pickupRequestService.getUserPickups(
                currentUserService.getCurrentUser());
        return ResponseEntity.ok(pickups);
    }

    // 3️⃣ Get pending pickups
    @GetMapping("/pending")
    public ResponseEntity<List<PickupRequest>> getPendingPickups() {
        List<PickupRequest> pendingPickups = pickupRequestService.getUserPendingPickups(
                currentUserService.getCurrentUser());
        return ResponseEntity.ok(pendingPickups);
    }

    // 4️⃣ Get assigned pickups
    @GetMapping("/assigned")
    public ResponseEntity<List<PickupRequest>> getAssignedPickups() {
        List<PickupRequest> assignedPickups = pickupRequestService.getUserAssignedPickups(
                currentUserService.getCurrentUser());
        return ResponseEntity.ok(assignedPickups);
    }

    // 5️⃣ Get completed pickups
    @GetMapping("/completed")
    public ResponseEntity<List<PickupRequest>> getCompletedPickups() {
        List<PickupRequest> completedPickups = pickupRequestService.getUserCompletedPickups(
                currentUserService.getCurrentUser());
        return ResponseEntity.ok(completedPickups);
    }

    // 6️⃣ Get pickup by ID
    @GetMapping("/{pickupId}")
    public ResponseEntity<PickupRequest> getPickupById(@PathVariable Long pickupId) {
        PickupRequest pickup = pickupRequestService.getPickupById(pickupId);
        return ResponseEntity.ok(pickup);
    }

    // 7️⃣ Cancel pickup request
    @PostMapping("/{pickupId}/cancel")
    public ResponseEntity<PickupRequest> cancelPickup(@PathVariable Long pickupId) {
        PickupRequest cancelledPickup = pickupRequestService.cancelPickup(pickupId);
        return ResponseEntity.ok(cancelledPickup);
    }

    // 8️⃣ Get user's pickup statistics
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getUserPickupStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalPickups", pickupRequestService.countUserPickups(
                currentUserService.getCurrentUser()));
        stats.put("pendingPickups", pickupRequestService.getUserPendingPickups(
                currentUserService.getCurrentUser()).size());
        stats.put("assignedPickups", pickupRequestService.getUserAssignedPickups(
                currentUserService.getCurrentUser()).size());
        stats.put("completedPickups", pickupRequestService.getUserCompletedPickups(
                currentUserService.getCurrentUser()).size());
        return ResponseEntity.ok(stats);
    }
}
