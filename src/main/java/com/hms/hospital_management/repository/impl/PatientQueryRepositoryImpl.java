package com.hms.hospital_management.repository.impl;

import com.hms.hospital_management.repository.query.PatientQueryRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PatientQueryRepositoryImpl implements PatientQueryRepository {

    private final EntityManager em;

    public List<Object[]> getPatientProfile(Integer ssn) {
        return em.createNativeQuery("""
            SELECT p.name, p.address, p.phone, ph.name
            FROM patient p
            JOIN physician ph ON p.pcp = ph.employeeid
            WHERE p.ssn = :ssn
        """).setParameter("ssn", ssn).getResultList();
    }

    public List<Object[]> getPatientPrescriptions(Integer ssn) {
        return em.createNativeQuery("""
            SELECT m.name, pr.date
            FROM prescribes pr
            JOIN medication m ON pr.medication = m.code
            WHERE pr.patient = :ssn
        """).setParameter("ssn", ssn).getResultList();
    }

    public List<Object[]> getPatientAppointments(Integer ssn) {
        return em.createNativeQuery("""
            SELECT appointmentid, starto
            FROM appointment
            WHERE patient = :ssn
        """).setParameter("ssn", ssn).getResultList();
    }

    public List<Object[]> getPatientCountunderPhysician(Integer ssn) {
        return em.createNativeQuery("""
            SELECT count(DISTINCT a.p)
            FROM appointment
            WHERE patient = :ssn
        """).setParameter("ssn", ssn).getResultList();
    }


}


