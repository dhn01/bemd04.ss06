package com.example.appointmentservice.client;

import com.example.appointmentservice.dto.res.PatientResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "patient-service",
        path = "/api/v1/patients"
)
public interface PatientClient {
    @GetMapping("/{id}")
    PatientResponseDTO getPatientById(@PathVariable Long id);
}
