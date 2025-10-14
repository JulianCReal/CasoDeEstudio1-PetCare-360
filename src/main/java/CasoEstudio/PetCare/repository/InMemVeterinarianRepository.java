package CasoEstudio.PetCare.repository;

import CasoEstudio.PetCare.model.Veterinarian;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemVeterinarianRepository implements VeterinarianRepository {
    private final Map<Long, Veterinarian> store = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public Veterinarian save(Veterinarian v) {
        if (v.getId() == null) v.setId(idCounter.getAndIncrement());
        store.put(v.getId(), v);
        return v;
    }

    @Override
    public Optional<Veterinarian> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Veterinarian> findAll() {
        return new ArrayList<>(store.values());
    }
}
