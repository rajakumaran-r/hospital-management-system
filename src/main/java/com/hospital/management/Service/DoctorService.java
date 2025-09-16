package com.hospital.management.Service;

import com.hospital.management.Doctor;
import com.hospital.management.Repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;
    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }
    public Doctor addDoctor(Doctor doctor){
        return doctorRepository.save(doctor);
    }
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
    public Doctor getdoctorbyid(String id){
        return doctorRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Doctor not found with id: " + id)
        );
    }
    public Doctor updateDoctor(String id, Doctor doctordetails) {
        Doctor doctor = getdoctorbyid(id);



        return doctorRepository.save(doctor);
    }

    public void deleteDoctor(String id) {
        doctorRepository.deleteById(id);
    }
}
