package com.example.patientservice.dto.req;

import jakarta.validation.constraints.NotBlank;

public record PatientCreateRequestDTO(
        @NotBlank(message = "Tên không được để trống")
        String fullName,
        @NotBlank(message = "Địa không được để trống")
        String address,
        String medicalHistory
) {
}
