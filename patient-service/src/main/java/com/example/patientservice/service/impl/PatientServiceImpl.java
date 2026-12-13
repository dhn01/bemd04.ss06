package com.example.patientservice.service.impl;

import com.example.patientservice.dto.req.PatientCreateRequestDTO;
import com.example.patientservice.dto.res.PatientResponseDTO;
import com.example.patientservice.entity.Patient;
import com.example.patientservice.exception.ResourceNotFoundException;
import com.example.patientservice.repository.PatientRepository;
import com.example.patientservice.service.PatientService;
import com.example.patientservice.utils.mappers.PatientMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    @Override
    public PatientResponseDTO createPatient(PatientCreateRequestDTO patientCreateRequestDTO) {
        Patient patient = patientMapper.toPatient(patientCreateRequestDTO);
        patient = patientRepository.save(patient);
        return patientMapper.toPatientResponseDTO(patient);
    }

    @Override
    public PatientResponseDTO getPatientById(Long id) {
        Patient patient = patientRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Patient not found")
        );
        return patientMapper.toPatientResponseDTO(patient);
    }
}
