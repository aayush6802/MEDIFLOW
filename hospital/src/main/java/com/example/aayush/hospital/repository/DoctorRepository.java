package com.example.aayush.hospital.repository;

import com.example.aayush.hospital.models.Doctor;
import com.example.aayush.hospital.models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
