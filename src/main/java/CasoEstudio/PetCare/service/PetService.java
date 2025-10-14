package CasoEstudio.PetCare.service;

import CasoEstudio.PetCare.model.Pet;

import java.util.List;

public interface PetService {
    Pet create(Pet pet);
    Pet get(int id);
    List<Pet> list();
}
