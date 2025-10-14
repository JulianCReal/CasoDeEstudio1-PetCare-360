package CasoEstudio.PetCare.service;

import CasoEstudio.PetCare.model.Veterinarian;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class VeterinarianServiceImpl implements VeterinarianService {
    private final List<Veterinarian> veterinarians = new ArrayList<>();
    private int idCounter = 0;

    @Override
    public Veterinarian registerVeterinarian(Veterinarian veterinarian) {
        veterinarian.setId(idCounter++);
        veterinarians.add(veterinarian);
        return veterinarian;
    }

    @Override
    public List<Veterinarian> listVeterinarians() {
        return veterinarians;
    }
}
