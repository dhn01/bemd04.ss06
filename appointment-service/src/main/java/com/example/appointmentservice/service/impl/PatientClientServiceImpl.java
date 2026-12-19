package com.example.appointmentservice.service.impl;

import com.example.appointmentservice.client.PatientClient;
import com.example.appointmentservice.dto.res.DoctorResponseDTO;
import com.example.appointmentservice.dto.res.PatientResponseDTO;
import com.example.appointmentservice.service.PatientClientService;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientClientServiceImpl implements PatientClientService {
    private final PatientClient patientClient;

    @Retry(
            name = "patientRetry",
            fallbackMethod = "getPatientFallback"
    )
    @Override
    public PatientResponseDTO getPatientById(Long patientId) {

        return patientClient.getPatientById(patientId);
    }

    public PatientResponseDTO getPatientFallback(Exception e) {
        log.warn("Patient-Service is unavailable: {}", e.getMessage());
        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Hiện tại không thể kiểm tra thông tin bệnh nhân, vui lòng thử lại sau vài giây",
                e
        );
    }
}
