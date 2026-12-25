
package com.healthcare.eureka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.eureka.entity.Appointment;
import com.healthcare.eureka.repository.AppointmentRepository;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentRepository repository;

    // Get the port of the current Appointment Service instance
    @Value("${server.port}")
    private String port;

    public AppointmentController(AppointmentRepository repository) {
        this.repository = repository;
    }

    // LOAD BALANCER TEST ENDPOINT
    @GetMapping("/instance")
    public String getInstance() {
        return "Appointment Service running on port: " + port;
    }

    // CREATE APPOINTMENT
    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {

        if (appointment.getStatus() == null ||
                appointment.getStatus().isBlank()) {
            appointment.setStatus("BOOKED");
        }

        return repository.save(appointment);
    }

    // GET ALL APPOINTMENTS
    @GetMapping
    public List<Appointment> getAllAppointments() {
        return repository.findAll();
    }

    // GET APPOINTMENT BY ID
    @GetMapping("/{id}")
    public Appointment getAppointment(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE APPOINTMENT
    @PutMapping("/{id}")
    public Appointment updateAppointment(
            @PathVariable Long id,
            @RequestBody Appointment appointment) {

        Appointment existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setPatientId(appointment.getPatientId());
            existing.setDoctorName(appointment.getDoctorName());
            existing.setAppointmentDate(appointment.getAppointmentDate());
            existing.setAppointmentTime(appointment.getAppointmentTime());
            existing.setReason(appointment.getReason());
            existing.setStatus(appointment.getStatus());

            return repository.save(existing);
        }

        return null;
    }

    // DELETE APPOINTMENT
    @DeleteMapping("/{id}")
    public String deleteAppointment(@PathVariable Long id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Appointment deleted successfully";
        }

        return "Appointment not found";
    }
}
