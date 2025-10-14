package CasoEstudio.PetCare.service;

import CasoEstudio.PetCare.model.Appointment;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AppointmentSerImp implements AppointmentService {

    private final List<Appointment> appointments = new ArrayList<>();
    private int idCounter = 0;

    @Override
    public Appointment makeAppointment(Appointment appointment) {
        boolean busy = appointments.stream().anyMatch(a ->
                a.getVeterinarian().getId() == appointment.getVeterinarian().getId() &&
                        a.getDateTime().equals(appointment.getDateTime())
        );

        if (busy) {
            throw new IllegalArgumentException("The veterinarian already has an appointment at that time.");
        }

        appointment.setId(idCounter++);
        appointments.add(appointment);
        return appointment;
    }

    @Override
    public Appointment getAppointment(int id) {
        return appointments.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void cancelAppointment(int id) {
        appointments.removeIf(a -> a.getId() == id);
    }

    @Override
    public List<Appointment> AppointmentsPerVeterinarian(int idVeterinarian) {
        return appointments.stream()
                .filter(a -> a.getVeterinarian().getId() == idVeterinarian)
                .toList();
    }

    @Override
    public List<Appointment> AppointmentsPet(int idPet) {
        return appointments.stream()
                .filter(a -> a.getPet().getId() == idPet)
                .toList();
    }
}

