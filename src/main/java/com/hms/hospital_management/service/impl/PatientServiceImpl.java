package com.hms.hospital_management.service.impl;

import com.hms.hospital_management.repository.query.PatientQueryRepository;
import com.hms.hospital_management.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientQueryRepository patientQueryRepository;

    @Override
    public Object getPatientProfile(Integer ssn) {
        return patientQueryRepository.getPatientProfile(ssn);
    }

    @Override
    public Object getPatientPrescriptions(Integer ssn) {
        return patientQueryRepository.getPatientPrescriptions(ssn);
    }

    @Override
    public Object getPatientAppointments(Integer ssn) {return patientQueryRepository.getPatientAppointments(ssn);

    }
}
