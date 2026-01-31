package com.hospitalmanagement.service;

import com.hospitalmanagement.entity.Patient;

import java.util.List;

public interface PatientService {
    Patient savePatient(Patient patient);
    List<Patient> getAllPatientList();

    Patient getPatientById(int id);

    String deletePatientById(int id);

}
