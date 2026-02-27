package com.example.aayush.hospital.service;

import com.example.aayush.hospital.models.Doctor;
import com.example.aayush.hospital.repository.DoctorRepository;
import com.example.aayush.hospital.repository.PatientRepository;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import org.slf4j.Logger;

@Service
public class DoctorService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorService.class);

    @Autowired
    private DoctorRepository doctorRepository;

    public Page<Doctor> getAllDoctors(int page, int size){
        try{
            System.out.println("into doctor service layer");
            Pageable pageable = PageRequest.of(page, size);
            return doctorRepository.findAll(pageable);
        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while fetching all doctors: {}", e.getMessage());
            return null;
        }
    }

    public Doctor getDoctorById(Long id){
        try{
            return null;
        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while getting doctor by ID {}: {}", id, e.getMessage());
            return null;
        }
    }

    public Doctor createDoctor(Doctor Doctor){
        try{
            return null;
        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while creating doctor: {}", e.getMessage());
            return null;
        }
    }

    public void deleteDoctor(Long id){
        try{

        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while deleting doctor by ID {}: {}", id, e.getMessage());
        }
    }

    public void updateDoctor(Long id, Doctor doctor){
        try{

        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while updating doctor by ID {}: {}", id, e.getMessage());
        }
    }



}
