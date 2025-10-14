package CasoEstudio.PetCare.service;

import CasoEstudio.PetCare.model.Veterinarian;

import java.util.List;

public interface VeterinarianService {
    Veterinarian registerVeterinarian(Veterinarian veterinarian);
    List<Veterinarian> listVeterinarians();

    Veterinarian getVeterinarian(int id);
}
