package CasoEstudio.PetCare.repository;

import CasoEstudio.PetCare.model.Purchase;

import java.util.List;
import java.util.Optional;

public interface PurchaseRepository {
    Purchase save(Purchase p);
    Optional<Purchase> findById(int id);
    List<Purchase> findAll();
}
