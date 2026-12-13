package com.example.appointmentservice.dto.res;

import java.time.LocalDateTime;

public record AppointmentResponseDTO(
        Long id,
        LocalDateTime appointmentDate,
        String reason,
        String status
) {
}
