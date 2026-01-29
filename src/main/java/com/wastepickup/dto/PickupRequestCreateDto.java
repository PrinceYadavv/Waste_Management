package com.wastepickup.dto;

import com.wastepickup.model.WasteType;
import java.time.LocalDate;

public class PickupRequestCreateDto {

    private String email;          // 👈 REQUIRED
    private WasteType wasteType;
    private LocalDate pickupDate;
    private String timeSlot;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public WasteType getWasteType() {
        return wasteType;
    }

    public void setWasteType(WasteType wasteType) {
        this.wasteType = wasteType;
    }

    public LocalDate getPickupDate() {
        return pickupDate;
    }

    public void setPickupDate(LocalDate pickupDate) {
        this.pickupDate = pickupDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }
}