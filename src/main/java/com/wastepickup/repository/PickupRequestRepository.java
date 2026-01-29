package com.wastepickup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wastepickup.model.PickupRequest;
import com.wastepickup.model.PickupStatus;
import com.wastepickup.model.User;
import com.wastepickup.model.Vehicle;

public interface PickupRequestRepository extends JpaRepository<PickupRequest, Long> {
    List<PickupRequest> findByUser(User user);
    List<PickupRequest> findByVehicle(Vehicle vehicle);
    List<PickupRequest> findByStatus(PickupStatus status);
    List<PickupRequest> findByUserId(Long userId);
}
