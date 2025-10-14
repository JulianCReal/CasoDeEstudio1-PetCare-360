package CasoEstudio.PetCare.service;

import CasoEstudio.PetCare.model.Pet;
import CasoEstudio.PetCare.repository.InMemPetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetServiceImpl implements PetService {
    private final InMemPetRepository repo;

    public PetServiceImpl(InMemPetRepository repo) {
        this.repo = repo;
    }

    @Override
    public Pet create(Pet pet) {
        if (pet == null) throw new IllegalArgumentException("Pet is null");
        return repo.save(pet);
    }

    @Override
    public Pet get(int id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Pet not found"));
    }

    @Override
    public List<Pet> list() {
        return repo.findAll();
    }
}
