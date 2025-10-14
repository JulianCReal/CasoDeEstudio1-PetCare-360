package CasoEstudio.PetCare.repository;

import CasoEstudio.PetCare.model.Product;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemProductRepository implements ProductRepository {
    private final Map<Long, Product> store = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public Product save(Product p) {
        if (p.getId() == null) p.setId(idCounter.getAndIncrement());
        store.put(p.getId(), p);
        return p;
    }

    @Override
    public Optional<Product> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }
}
