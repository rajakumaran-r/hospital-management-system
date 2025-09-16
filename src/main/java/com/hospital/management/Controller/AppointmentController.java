package com.hospital.management.Controller;

import com.hospital.management.Appointment;
import com.hospital.management.DTO.AppointmentCreateRequest;
import com.hospital.management.Service.AppointmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {
    private final AppointmentService appointmentService;

    public AppointmentController( AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }
    @PostMapping
    public ResponseEntity<?> createAppointment (
        @Valid @RequestBody AppointmentCreateRequest request){
        Appointment appointment = appointmentService.createAppointment(request);
        return ResponseEntity.ok(appointment);

        }
    }

