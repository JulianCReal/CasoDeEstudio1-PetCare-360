package CasoEstudio.PetCare.controller;

import CasoEstudio.PetCare.model.Veterinarian;
import CasoEstudio.PetCare.service.VeterinarianService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veterinarians")
public class VeterinarianController {

    private final VeterinarianService service;

    public VeterinarianController(VeterinarianService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Veterinarian> create(@RequestBody Veterinarian vet) {
        return ResponseEntity.ok(service.registerVeterinarian(vet));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Veterinarian> get(@PathVariable int id) {
        return ResponseEntity.ok(service.getVeterinarian(id));
    }

    @GetMapping
    public ResponseEntity<List<Veterinarian>> list() {
        return ResponseEntity.ok(service.listVeterinarians());
    }
}
