package CasoEstudio.PetCare.controller;

import CasoEstudio.PetCare.model.Appointment;
import CasoEstudio.PetCare.service.AppointmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping("/appointments")
    public ResponseEntity<Appointment> schedule(@RequestBody Appointment appointment) {
        Appointment created = service.makeAppointment(appointment);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/appointments/{id}")
    public ResponseEntity<Appointment> get(@PathVariable int id) {
        Appointment a = service.getAppointment(id);
        return ResponseEntity.ok(a);
    }

    @DeleteMapping("/appointments/{id}")
    public ResponseEntity<Void> cancel(@PathVariable int id) {
        service.cancelAppointment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/veterinarians/{id}/appointments")
    public ResponseEntity<List<Appointment>> byVet(@PathVariable int id) {
        return ResponseEntity.ok(service.AppointmentsPerVeterinarian(id));
    }

    @GetMapping("/pets/{id}/appointments")
    public ResponseEntity<List<Appointment>> byPet(@PathVariable int id) {
        return ResponseEntity.ok(service.AppointmentsPet(id));
    }
}
