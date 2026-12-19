package com.example.appointmentservice.service.impl;

import com.example.appointmentservice.client.DoctorClient;
import com.example.appointmentservice.dto.res.DoctorResponseDTO;
import com.example.appointmentservice.service.DoctorClientService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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
    public DoctorResponseDTO getDoctorWithCircuitBreaker(Long doctorId) {

        return doctorClient.getDoctorById(doctorId);
    }

    public DoctorResponseDTO getDoctorFallback(Long doctorId, Throwable e) {
        log.warn("Doctor-Service is unavailable: {}", e.getMessage());
        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Hiện tại không thể kiểm tra thông tin bác sĩ, vui lòng thử lại sau vài giây",
                e
        );
    }
}
