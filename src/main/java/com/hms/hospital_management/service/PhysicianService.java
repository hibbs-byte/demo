package com.hms.hospital_management.service;

public interface PhysicianService {
    Object getDoctorPatients(Integer doctorId);

    Object getTodayAppointments(Integer doctorId);
}
