package com.example.appointmentservice.utils.mappers;

import com.example.appointmentservice.dto.req.AppointmentRequestDTO;
import com.example.appointmentservice.dto.res.AppointmentResponseDTO;
import com.example.appointmentservice.entity.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {

    AppointmentResponseDTO toAppointmentResponseDTO(Appointment appointment);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "appointmentDate", ignore = true)
    Appointment toAppointment(AppointmentRequestDTO appointmentRequestDTO);
}
