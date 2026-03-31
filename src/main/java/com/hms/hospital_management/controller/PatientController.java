package com.hms.hospital_management.controller;

import com.hms.hospital_management.dto.response.ApiResponse;
import com.hms.hospital_management.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;
    @GetMapping("/{ssn}")
    public ApiResponse<Object> getProfile(@PathVariable Integer ssn) {
        return ApiResponse.<Object>builder()
                .status("SUCCESS")
                .message("Patient profile fetched")
                .data(patientService.getPatientProfile(ssn))
                .build();
    }
    @GetMapping("/{ssn}/prescriptions")
    public ApiResponse<Object> getPrescriptions(@PathVariable Integer ssn) {
        return ApiResponse.<Object>builder()
                .status("SUCCESS")
                .message("Prescriptions fetched")
                .data(patientService.getPatientPrescriptions(ssn))
                .build();
    }

    @GetMapping("/{ssn}/appointments")
    public ApiResponse<Object> getAppointments(@PathVariable Integer ssn) {
        return ApiResponse.<Object>builder()
                .status("SUCCESS")
                .message("Appointments fetched")
                .data(patientService.getPatientAppointments(ssn))
                .build();
    }
}