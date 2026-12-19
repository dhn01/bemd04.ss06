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

    public DoctorResponseDTO doctorServiceCBFallback(Long doctorId, Throwable ex) {
        log.warn("'doctorServiceCB' have been blocked for call doctorId {}", doctorId);
        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "'doctorServiceCB' blocked by Circuit Breaker",
                ex
        );
    }
}
