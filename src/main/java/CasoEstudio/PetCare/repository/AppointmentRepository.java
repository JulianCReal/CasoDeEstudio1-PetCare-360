package CasoEstudio.PetCare.repository;


import CasoEstudio.PetCare.model.Appointment;

import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {
    Appointment save(Appointment appointment);
    Optional<Appointment> findById(int id);
    void deleteById(int id);
    List<Appointment> findAll();
}