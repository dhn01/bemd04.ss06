package com.example.appointmentservice.service;

import com.example.appointmentservice.dto.res.InsuranceResponseDTO;

import java.util.concurrent.CompletableFuture;

public interface InsuranceClientService {
    CompletableFuture<InsuranceResponseDTO> getInsuranceByPatientId(Long patientId);
}
