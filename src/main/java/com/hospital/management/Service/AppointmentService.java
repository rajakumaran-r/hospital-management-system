package com.hospital.management.Service;

import com.hospital.management.Appointment;
import com.hospital.management.DTO.AppointmentCreateRequest;
import com.hospital.management.Repository.AppointmentRepository;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public Appointment createAppointment(AppointmentCreateRequest request) {
        Appointment appointment = new Appointment();
        appointment.setDoctorId(request.getDoctorId());
        appointment.setPatientId(request.getPatientId());
        appointment.setDate(request.getDate());
        appointment.setTime(request.getTime());
        appointment.setReason(request.getReason());

        return appointmentRepository.save(appointment);  // save to MongoDB
    }
}
