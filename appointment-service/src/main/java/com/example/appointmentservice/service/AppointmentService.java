package com.example.appointmentservice.service;

import com.example.appointmentservice.dto.req.AppointmentRequestDTO;
import com.example.appointmentservice.dto.res.AppointmentResponseDTO;
import com.example.appointmentservice.entity.Appointment;

public interface AppointmentService {
    AppointmentResponseDTO createAppointment(AppointmentRequestDTO appointmentRequestDTO);
}
