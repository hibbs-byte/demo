package com.hms.hospital_management.service.impl;


import com.hms.hospital_management.repository.query.PhysicianQueryRepository;
import com.hms.hospital_management.service.PhysicianService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PhysicianServiceImpl implements PhysicianService {

    private final PhysicianQueryRepository physicianQueryRepository;

    @Override
    public Object getDoctorPatients(Integer doctorId) {
        return physicianQueryRepository.getDoctorPatients(doctorId);
    }

    @Override
    public Object getTodayAppointments(Integer doctorId) {
        return physicianQueryRepository.getTodayAppointments(doctorId);
    }
}