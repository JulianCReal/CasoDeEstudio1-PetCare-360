package CasoEstudio.PetCare.repository;

import CasoEstudio.PetCare.model.Pet;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemPetRepository implements PetRepository {
    private final Map<Long, Pet> store = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public Pet save(Pet pet) {
        if (pet.getId() == null) pet.setId(idCounter.getAndIncrement());
        store.put(pet.getId(), pet);
        return pet;
    }

    @Override
    public Optional<Pet> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Pet> findAll() {
        return new ArrayList<>(store.values());
    }
}