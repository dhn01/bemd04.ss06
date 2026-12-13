package com.example.patientservice.utils.mappers;

import com.example.patientservice.dto.req.PatientCreateRequestDTO;
import com.example.patientservice.dto.res.PatientResponseDTO;
import com.example.patientservice.entity.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "birthDate", ignore = true)
    @Mapping(target = "gender", ignore = true)
    @Mapping(target = "phoneNumber", ignore = true)
    Patient toPatient(PatientCreateRequestDTO patientCreateRequestDTO);

    PatientResponseDTO toPatientResponseDTO(Patient patient);
}
