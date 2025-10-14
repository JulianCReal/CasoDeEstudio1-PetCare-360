package CasoEstudio.PetCare.repository;

import CasoEstudio.PetCare.model.Pet;

import java.util.List;
import java.util.Optional;

public interface PetRepository {
    Pet save(Pet pet);
    Optional<Pet> findById(int id);
    List<Pet> findAll();
}
