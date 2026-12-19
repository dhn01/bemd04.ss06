package com.example.appointmentservice.dto.res;

public record InsuranceResponseDTO(
        Long patientId,
        Boolean isValid,
        Boolean isCover
) {
}
