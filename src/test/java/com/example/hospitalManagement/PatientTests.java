package com.example.hospitalManagement;
import com.example.hospitalManagement.dto.BloodGroupCountResponseEntity;
import com.example.hospitalManagement.entity.Patient;
import com.example.hospitalManagement.entity.type.BloodGroupType;
import com.example.hospitalManagement.repository.PatientRepository;
import com.example.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;


@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){
        List<Patient> patientList =  patientRepository.findAll();
        System.out.println(patientList + "^^^^^^^^^^^^");
    }

    @Test
    public void testPatientPersistenceContext(){
//        Patient p = patientService.getPatient(1L);
//        System.out.println(p);


//        Query Method calls from PatientRepository ----------------------------------------------------------
//        Patient patient = patientRepository.findByName("Diya Patel");

//        List<Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(1988, 3, 15), "diya.patel@example.com");


//        List<Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(1988, 3, 15), "diya.patel@example.com");

//        List<Patient> patientList = patientRepository.findByNameContaining("Di");

//        List<Patient> patientList = patientRepository.findByNameContainingOrderByIdDesc("Di");

//        List<Patient> patientList = patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);

//        List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1988, 3, 14));
//        for (Patient patient : patientList)
//        {
//            System.out.println(patient + "^^^^^^^^^^^^^^^^");
//        }

//        List<Object[]> bloodGroupAndCounts = patientRepository.countEachBloodGroupType();
//        for (Object[] object : bloodGroupAndCounts){
//            System.out.println(object[0] + "  " +object[1] + "************************");
//        }

//        List<Patient> allPatients = patientRepository.findAllPatients();
//        for (Patient patient : allPatients)
//        {
//            System.out.println(patient + "^^^^^^^^^^^^^^^^");
//        }

//        int rowsUpdated = patientRepository.updateNameWithId("Arav", 1L);
//        System.out.println(rowsUpdated + "############");

//        Using DTO projection ------------------------------------------------------
//        List<BloodGroupCountResponseEntity> bloodGroupAndCounts = patientRepository.countEachBloodGroupType();
//        for (BloodGroupCountResponseEntity object : bloodGroupAndCounts){
//            System.out.println(object.getBloodGroupType() + "  " +object.getCount() + "************************&&&");
//        }

        Page<Patient> allPatients = patientRepository.findAllPatients(PageRequest.of(1, 2, Sort.by("name")));
        for (Patient patient : allPatients)
        {
            System.out.println(patient + "^^^^^^^^^^^^^^^^######");
        }

    }
}
