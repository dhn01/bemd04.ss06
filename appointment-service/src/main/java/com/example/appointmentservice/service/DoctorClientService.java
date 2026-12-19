package com.example.appointmentservice.service;

import com.example.appointmentservice.dto.res.DoctorResponseDTO;
import org.springframework.http.ResponseEntity;

public interface DoctorClientService {
    DoctorResponseDTO getDoctorWithCircuitBreaker(Long doctorId);
}
