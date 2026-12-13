package com.example.doctorservice.utils.mappers;

import com.example.doctorservice.dto.res.DoctorResponseDTO;
import com.example.doctorservice.entity.Doctor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DoctorMapper {
    DoctorResponseDTO toDoctorResponseDTO(Doctor doctor);
}
