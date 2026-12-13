package com.example.patientservice.dto.res;

public record PatientResponseDTO(
        Long id,
        String fullName,
        String address,
        String medicalHistory
) {
}
