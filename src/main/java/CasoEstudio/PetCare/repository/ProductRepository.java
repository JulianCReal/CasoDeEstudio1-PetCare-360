package CasoEstudio.PetCare.repository;

import CasoEstudio.PetCare.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product p);
    Optional<Product> findById(int id);
    List<Product> findAll();
}
