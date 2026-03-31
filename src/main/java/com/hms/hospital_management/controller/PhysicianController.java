package com.hms.hospital_management.controller;

import com.hms.hospital_management.dto.response.ApiResponse;
import com.hms.hospital_management.service.PhysicianService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class PhysicianController {

    private final PhysicianService physicianService;
    @GetMapping("/{id}/patients")
    public ApiResponse<Object> getDoctorPatients(@PathVariable Integer id) {
        return ApiResponse.<Object>builder()
                .status("SUCCESS")
                .message("Doctor patients fetched")
                .data(physicianService.getDoctorPatients(id))
                .build();
    }
    @GetMapping("/{id}/appointments/today")
    public ApiResponse<Object> getTodayAppointments(@PathVariable Integer id) {
        return ApiResponse.<Object>builder()
                .status("SUCCESS")
                .message("Today's appointments fetched")
                .data(physicianService.getTodayAppointments(id))
                .build();
    }
}