package com.example.doctorservice.service;

import com.example.doctorservice.dto.res.DoctorResponseDTO;

import java.util.List;

public interface DoctorService {
    List<DoctorResponseDTO> getAllDoctors();

    DoctorResponseDTO getDoctorById(Long id);
}
