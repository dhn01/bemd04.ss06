package com.example.appointmentservice.service;

import com.example.appointmentservice.dto.res.PatientResponseDTO;

public interface PatientClientService {
    PatientResponseDTO getPatientById(Long patientId);
}
