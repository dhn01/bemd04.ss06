package com.example.appointmentservice.client;

import com.example.appointmentservice.dto.res.DoctorResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "doctor-service",
        path = "/api/v1/doctors"
)
public interface DoctorClient {
    @GetMapping("/{id}")
    DoctorResponseDTO getDoctorById(@PathVariable Long id);
}
