package com.example.aayush.hospital.controllers;

import com.example.aayush.hospital.models.Doctor;
import com.example.aayush.hospital.models.Patient;
import com.example.aayush.hospital.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public Page<Doctor> getAllDoctors(@RequestParam(defaultValue ="0") int page,
                                      @RequestParam(defaultValue = "2") int size){
        System.out.println("Fetching the Doctors");
        return doctorService.getAllDoctors(page, size);
    }

    @PostMapping
    public Doctor createPatient(@RequestBody Doctor doctor){
        System.out.println("Creating doctor");
        return doctorService.createDoctor(doctor);
    }

    @GetMapping("/{id}")
    public Doctor getPatientById(@PathVariable Long id){
        System.out.println("Fetching the Doctor by id");
        return doctorService.getDoctorById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id){
        System.out.println("Deleting the Doctor by id");
        doctorService.deleteDoctor(id);
    }

    @PutMapping("/{id}")
    public void updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor){
        System.out.println("Update the Doctor by id" + id);
        doctorService.updateDoctor(id, doctor);
    }

}
