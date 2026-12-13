package com.example.patientservice.dto.res;

public record PatientResponseDTO(
        String fullName,
        String address,
        String medicalHistory
) {
}
