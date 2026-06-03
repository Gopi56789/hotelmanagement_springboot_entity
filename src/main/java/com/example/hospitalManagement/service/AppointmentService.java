package com.example.hospitalManagement.service;
import com.example.hospitalManagement.entity.Appointment;
import com.example.hospitalManagement.entity.Doctor;
import com.example.hospitalManagement.entity.Patient;
import com.example.hospitalManagement.repository.AppointmentRepository;
import com.example.hospitalManagement.repository.DoctorRepository;
import com.example.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createNewAppointement(Appointment appointment, Long doctorId, Long patientId){
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        if (appointment.getId() != null) throw new IllegalArgumentException("Appointment cannot be without doctor and patient");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointmentList().add(appointment); // To maintain the bidirectional consistency.

        return appointmentRepository.save(appointment);
    }


    @Transactional
    public Appointment assignAppointmentToOtherDoctor(Long appointmentId, Long doctorId){
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor);                // Dirtied. So no need to call .save method here as we are already in Transactional block. It save automatically if the instance is dirtied(changed).
        doctor.getAppointmentList().add(appointment);  // Just for our bidirectional purpose. Ignore if needed.

        return appointment;
    }
}
