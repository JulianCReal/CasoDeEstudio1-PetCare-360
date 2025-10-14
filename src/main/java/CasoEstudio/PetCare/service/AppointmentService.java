package CasoEstudio.PetCare.service;

import CasoEstudio.PetCare.model.Appointment;

import java.util.List;

public interface AppointmentService {
    Appointment makeAppointment(Appointment appointment);
    Appointment getAppointment(int id);
    void cancelAppointment(int id);
    List<Appointment> AppointmentsPerVeterinarian(int idVeterinarian);
    List<Appointment> AppointmentsPet(int idPet);
}
