package com.example.appointmentservice.dto.req;

import java.time.LocalDateTime;

public record AppointmentRequestDTO(
        Long patientId,
        Long doctorId,
        String reason
) {
}
