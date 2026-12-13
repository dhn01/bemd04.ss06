package com.example.appointmentservice.dto.res;

public record PatientResponseDTO(
        Long id,
        String fullName,
        String address,
        String medicalHistory
) {
}
