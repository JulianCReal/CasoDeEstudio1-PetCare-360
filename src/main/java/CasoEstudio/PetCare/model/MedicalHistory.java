package CasoEstudio.PetCare.model;

import java.time.LocalDate;

public class MedicalHistory {
    private String id;
    private LocalDate date;
    private String diagnosis;
    private String treatment;

    public MedicalHistory() {}

    public MedicalHistory(String id, LocalDate date, String diagnosis, String treatment) {
        this.id = id;
        this.date = date;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public String getTreatment() { return treatment; }
    public void setTreatment(String treatment) { this.treatment = treatment; }
}
