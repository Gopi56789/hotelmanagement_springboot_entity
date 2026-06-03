package com.example.hospitalManagement.service;
import com.example.hospitalManagement.entity.Insurance;
import com.example.hospitalManagement.entity.Patient;
import com.example.hospitalManagement.repository.InsuranceRepository;
import com.example.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final PatientRepository patientRepository;
    private final InsuranceRepository insuranceRepository;
//    private PatientRepository patientRepository;


    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientID){
        Patient patient = patientRepository.findById(patientID)
                .orElseThrow(() -> new EntityNotFoundException("Patient with the ID not found" + patientID));

//        As this in transactional context, it does dirty checking.
//        Still insurance is in Transient state, not saved eventhough it is Transactional block. Need to Cascade properly
        patient.setInsurance(insurance);

        insurance.setPatient(patient);  // Just to maintain the bidirectional consistency maintainence.

        return patient;
    }


    @Transactional
    public Patient disassociateInsuranceFromPatient(Long patientId){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient with the ID not found" + patientId));

//        Here Patient becomes dirty and Cascade.ALL does remove Insurance and saves the patient as this is in Transactional block.
        patient.setInsurance(null);
        return patient;
    }
}
