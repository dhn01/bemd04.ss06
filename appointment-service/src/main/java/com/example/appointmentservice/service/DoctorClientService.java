package com.example.appointmentservice.service;

import com.example.appointmentservice.dto.res.DoctorResponseDTO;

public interface DoctorClientService {
    DoctorResponseDTO getDoctorWithCircuitBreaker(Long doctorId);
}
