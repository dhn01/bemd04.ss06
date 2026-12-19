package com.example.appointmentservice.service.impl;

import com.example.appointmentservice.client.DoctorClient;
import com.example.appointmentservice.client.PatientClient;
import com.example.appointmentservice.dto.req.AppointmentRequestDTO;
import com.example.appointmentservice.dto.res.AppointmentResponseDTO;
import com.example.appointmentservice.dto.res.DoctorResponseDTO;
import com.example.appointmentservice.dto.res.PatientResponseDTO;
import com.example.appointmentservice.entity.Appointment;
import com.example.appointmentservice.repository.AppointmentRepository;
import com.example.appointmentservice.service.AppointmentService;
import com.example.appointmentservice.utils.mappers.AppointmentMapper;
import feign.FeignException;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;
    private final DoctorClientServiceImpl doctorClientService;
    private final PatientClient patientClient;

    @Override
    public AppointmentResponseDTO createAppointment(AppointmentRequestDTO appointmentRequestDTO) {
        DoctorResponseDTO doctorResponseDTO = doctorClientService.getDoctorWithCircuitBreaker(appointmentRequestDTO.doctorId()).;
        PatientResponseDTO patientResponseDTO = patientClient.getPatientById(appointmentRequestDTO.patientId());

        Appointment appointment = appointmentMapper.toAppointment(appointmentRequestDTO);
        appointment.setStatus("PENDING");
        appointment.setDoctorId(doctorResponseDTO.id());
        appointment.setPatientId(patientResponseDTO.id());
        appointment.setAppointmentDate(LocalDateTime.now());
        appointment = appointmentRepository.save(appointment);

        return appointmentMapper.toAppointmentResponseDTO(appointment);
    }
}
