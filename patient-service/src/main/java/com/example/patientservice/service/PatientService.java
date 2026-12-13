package com.example.patientservice.service;

import com.example.patientservice.dto.req.PatientCreateRequestDTO;
import com.example.patientservice.dto.res.PatientResponseDTO;

public interface PatientService {
    PatientResponseDTO createPatient(PatientCreateRequestDTO patientCreateRequestDTO);

    PatientResponseDTO getPatientById(Long id);
}
