package com.example.aayush.hospital.controllers;

import com.example.aayush.hospital.models.Appointment;
import com.example.aayush.hospital.models.Patient;
import com.example.aayush.hospital.service.AppointmentService;
import com.example.aayush.hospital.service.WebhookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private WebhookService webhookService;

    @GetMapping
    public Page<Appointment> getAllAppointments(@RequestParam(defaultValue = "0") int page,
                                                @RequestParam(defaultValue = "2") int size){
        System.out.println("Fetching the patients");
        return appointmentService.getAllAppointments(page, size);
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointmentRequest){
        System.out.println("Creating appointment");

        Appointment appointment= appointmentService.createAppointment(appointmentRequest);

        //Prepare the webhook payload
        Map<String, Object> payload = new HashMap<>();
        payload.put("appointmentId" , appointment.getId());
        payload.put("patientId" , appointment.getPatientId());
        payload.put("doctorId" , appointment.getDoctorId());
        payload.put("appointmentDate" , appointment.getDate());

        //Send the webhook
        String webhookUrl = "http://localhost:8081/webhook"; //Replace with your actual webhook
        webhookService.sendWebhook(webhookUrl, payload);

        return appointment;
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id){
        System.out.println("Fetching the Appointment by id");
        return appointmentService.getAppointmentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id){
        System.out.println("Deleting the Appointment by id");
        appointmentService.deleteAppointment(id);
    }

    @PutMapping("/{id}")
    public void updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment){
        System.out.println("Update the Appointment by id"+ id);
        appointmentService.updateAppointment(id, appointment);
    }

}
