package CasoEstudio.PetCare.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Appointment {
    private int id;
    private Pet pet;
    private Veterinarian veterinarian;
    private ServiceType service;
    private LocalDateTime dateTime;
    private String reason;

    public Appointment() {}

    public Appointment(int id, Pet pet, Veterinarian veterinarian, ServiceType service, LocalDateTime dateTime, String reason) {
        this.id = id;
        this.pet = pet;
        this.veterinarian = veterinarian;
        this.service = service;
        this.dateTime = dateTime;
        this.reason = reason;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Pet getPet() { return pet; }
    public void setPet(Pet pet) { this.pet = pet; }
    public Veterinarian getVeterinarian() { return veterinarian; }
    public void setVeterinarian(Veterinarian veterinarian) { this.veterinarian = veterinarian; }
    public ServiceType getService() { return service; }
    public void setService(ServiceType service) { this.service = service; }
    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}