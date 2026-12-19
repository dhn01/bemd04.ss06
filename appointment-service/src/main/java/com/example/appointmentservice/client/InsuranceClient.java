package com.example.appointmentservice.client;

import com.example.appointmentservice.dto.res.InsuranceResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "insurance-service",
        path = "/api/v1/insurance"
)
public interface InsuranceClient {

    @GetMapping("/{patientId}")
    InsuranceResponseDTO getInsuranceBPatientId(@PathVariable Long patientId);
}
