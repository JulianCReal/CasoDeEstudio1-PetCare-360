package CasoEstudio.PetCare.repository;

import CasoEstudio.PetCare.model.Veterinarian;

import java.util.List;
import java.util.Optional;

public interface VeterinarianRepository {
    Veterinarian save(Veterinarian v);

    Optional<Veterinarian> findById(int id);

    List<Veterinarian> findAll();
}
