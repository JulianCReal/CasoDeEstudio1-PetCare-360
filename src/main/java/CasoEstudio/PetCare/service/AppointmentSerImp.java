package CasoEstudio.PetCare.service;

import CasoEstudio.PetCare.model.Appointment;
import CasoEstudio.PetCare.repository.AppointmentRepository;
import CasoEstudio.PetCare.validator.AppointmentValidator;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AppointmentSerImp implements AppointmentService {

    private final AppointmentRepository repository;
    private final AppointmentValidator validator;

    public AppointmentSerImp(AppointmentRepository repository, AppointmentValidator validator) {
        this.repository = repository;
        this.validator = validator;
    }

    @Override
    public Appointment makeAppointment(Appointment appointment) {
        if (appointment == null || appointment.getVeterinarian() == null || appointment.getDateTime() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid appointment data");
        }

        boolean available = validator.validateAvailability(appointment.getVeterinarian().getId(), appointment.getDateTime());
        if (!available) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Veterinarian not available at requested time");
        }

        return repository.save(appointment);
    }

    @Override
    public Appointment getAppointment(int id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found"));
    }

    @Override
    public void cancelAppointment(int id) {
        repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found"));
        repository.deleteById(id);
    }

    @Override
    public List<Appointment> AppointmentsPerVeterinarian(int vetId) {
        return repository.findAll().stream()
                .filter(a -> a.getVeterinarian() != null && a.getVeterinarian().getId().equals(vetId))
                .toList();
    }

    @Override
    public List<Appointment> AppointmentsPet(int petId) {
        return repository.findAll().stream()
                .filter(a -> a.getPet() != null && a.getPet().getId().equals(petId))
                .toList();
    }
}

