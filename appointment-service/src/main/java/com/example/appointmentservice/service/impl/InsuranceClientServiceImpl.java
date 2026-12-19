package com.example.appointmentservice.service.impl;

import com.example.appointmentservice.client.InsuranceClient;
import com.example.appointmentservice.dto.res.InsuranceResponseDTO;
import com.example.appointmentservice.service.InsuranceClientService;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeoutException;

@Service
@RequiredArgsConstructor
@Slf4j
public class InsuranceClientServiceImpl implements InsuranceClientService {
    private final InsuranceClient insuranceClient;

    @TimeLimiter(
            name = "insuranceTimeout",
            fallbackMethod = "getInsuranceFallback"
    )
    @Override
    public CompletableFuture<InsuranceResponseDTO> getInsuranceByPatientId(
            Long patientId
    ) {
        return CompletableFuture.supplyAsync(() -> {

            return insuranceClient.getInsuranceBPatientId(patientId);
        });
    }

    public CompletableFuture<InsuranceResponseDTO> getInsuranceFallback(
            Long patientId,
            TimeoutException e
    ) {
        log.warn(
                "Insurance-Service timeout for patientId={}. Skip insurance check.",
                patientId
        );

        throw new ResponseStatusException(
                HttpStatus.REQUEST_TIMEOUT,
                "Yêu cầu quá thời gian, vui lòng thử lại sau vài giây",
                e
        );
    }
}
