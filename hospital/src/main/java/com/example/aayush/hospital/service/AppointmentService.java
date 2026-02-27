package com.example.aayush.hospital.service;

import com.example.aayush.hospital.models.Appointment;
import com.example.aayush.hospital.repository.AppointmentRepository;
import com.example.aayush.hospital.repository.BillRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorService.class);

    @Autowired
    private AppointmentRepository appointmentRepository;

    public Page<Appointment> getAllAppointments(int page, int size){
        try{
            System.out.println("into appointment service layer");
            Pageable pageable = PageRequest.of(page, size);
            return appointmentRepository.findAll(pageable);
        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while fetching all appointments : {}", e.getMessage());
            return null;
        }
    }

    public Appointment getAppointmentById(Long id){
        try{
            return null;
        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while getting doctor by ID {}: {}", id, e.getMessage());
            return null;
        }
    }

    public Appointment createAppointment(Appointment appointment){
        try{
            return null;
        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while creating appointment : {}", e.getMessage());
            return null;
        }
    }

    public void deleteAppointment(Long id){
        try{

        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while deleting doctor by ID {}: {}", id, e.getMessage());
        }
    }

    public void updateAppointment(Long id, Appointment appointment){
        try{

        }
        catch(Exception e){
            System.out.println("Error message" + e.getMessage());
            logger.error("An error occured while updating doctor by ID {}: {}", id, e.getMessage());
        }
    }



}
