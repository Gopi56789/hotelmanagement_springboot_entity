package com.example.hospitalManagement;
import com.example.hospitalManagement.entity.Appointment;
import com.example.hospitalManagement.entity.Insurance;
import com.example.hospitalManagement.entity.Patient;
import com.example.hospitalManagement.service.AppointmentService;
import com.example.hospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;


@SpringBootTest
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

//    @Test
//    public void testInsurance(){
//        Insurance insurance = Insurance.builder()
//                .policyNumber("HDFC_1234")
//                .provider("HDFC")
//                .validUntil(LocalDate.of(2030, 12, 12))
//                .build();
//
//        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
//        System.out.println(patient + "From insurance testtssssssssssssssssss");
//    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025, 11, 1, 14, 0, 0))
                .reason("Fever")
                .build();

        var newAppointment = appointmentService.createNewAppointement(appointment, 2L, 1L);
        System.out.println(newAppointment + "##########");

        var updatedAppointment = appointmentService.assignAppointmentToOtherDoctor(newAppointment.getId(), 3L);
        System.out.println(updatedAppointment + "^^^^^^^^^^^^^^^^^^^^^^^^, updated appointment");
    }


    @Test
    public void testInsurance(){
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030, 12, 12))
                .build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient + "From insurance testtssssssssssssssssss");

//        This gives patient without any insurance
        var newPatient = insuranceService.disassociateInsuranceFromPatient(patient.getId());

        System.out.println(newPatient + "new Patienttt without insurance");
    }
}
