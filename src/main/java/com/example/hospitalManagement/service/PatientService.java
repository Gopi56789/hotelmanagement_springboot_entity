package com.example.hospitalManagement.service;
import com.example.hospitalManagement.entity.Patient;
import com.example.hospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

//    This is like transaction.ataomic() in Django
    @Transactional
    public Patient getPatient(Long id){
        Patient p1 = patientRepository.findById(id).orElseThrow();
        Patient p2 = patientRepository.findById(id).orElseThrow();

//        It gives true if we use @Transactional. Because trasactional creates the stores the data in PersistenceContext.
//        So when p1 object is fetched it is treated like 1st layer of cache in spring boot. So p2 also points to the same object in the PersistenceContext memory.
        System.out.println((p1 == p2) + "Both p1 and p2 are same");

//        Changing the name is Transactional block, because it is PersistenceContext. So we don't need to do
//        patientRepository.save(p1). It automatically detects the changes and updates accordingly.
        p1.setName("Krishna");
        return p1;
    }
}
