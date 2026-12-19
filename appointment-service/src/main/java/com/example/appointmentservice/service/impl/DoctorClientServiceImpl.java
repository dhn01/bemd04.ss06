package com.example.appointmentservice.service.impl;

import com.example.appointmentservice.client.DoctorClient;
import com.example.appointmentservice.dto.res.DoctorResponseDTO;
import com.example.appointmentservice.exceptions.ApiResponseError;
import com.example.appointmentservice.service.DoctorClientService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class DoctorClientServiceImpl implements DoctorClientService {

    private final DoctorClient doctorClient;

    @CircuitBreaker(
            name = "doctorServiceCB",
            fallbackMethod = "doctorServiceCBFallback"
    )
    @Override
    public ResponseEntity<?> getDoctorWithCircuitBreaker(Long doctorId) {
        DoctorResponseDTO doctor =
                doctorClient.getDoctorById(doctorId);

        return ResponseEntity.ok(doctor);
    }

    public ResponseEntity<?> getDoctorFallback(Exception e) {
        log.warn("Doctor-Service is unavailable: {}", e.getMessage());

        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(
                ApiResponseError.createError(
                        HttpStatus.SERVICE_UNAVAILABLE.value(),
                        "Service Unavailable",
                        "Hiện tại không thể kiểm tra thông tin bác sĩ, vui lòng thử lại sau vài giây"
                )
        );
    }
}
