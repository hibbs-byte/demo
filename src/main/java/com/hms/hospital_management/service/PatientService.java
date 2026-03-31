package com.hms.hospital_management.service;

public interface PatientService
{
    Object getPatientProfile(Integer ssn);

    Object getPatientPrescriptions(Integer ssn);

    Object getPatientAppointments(Integer ssn);
}

