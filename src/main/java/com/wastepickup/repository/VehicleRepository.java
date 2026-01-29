package com.wastepickup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wastepickup.model.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
	List<Vehicle> findByAreaAndActiveTrue(String area);
}
