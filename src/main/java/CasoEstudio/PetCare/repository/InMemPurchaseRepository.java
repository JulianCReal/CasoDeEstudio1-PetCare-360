package CasoEstudio.PetCare.repository;

import CasoEstudio.PetCare.model.Purchase;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemPurchaseRepository implements PurchaseRepository {
    private final Map<Long, Purchase> store = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public Purchase save(Purchase p) {
        if (p.getId() == null) p.setId(idCounter.getAndIncrement());
        store.put(p.getId(), p);
        return p;
    }

    @Override
    public Optional<Purchase> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Purchase> findAll() {
        return new ArrayList<>(store.values());
    }
}
