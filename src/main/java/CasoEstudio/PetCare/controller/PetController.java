package CasoEstudio.PetCare.controller;

import CasoEstudio.PetCare.model.Pet;
import CasoEstudio.PetCare.service.PetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pets")
public class PetController {
    private final PetService service;

    public PetController(PetService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Pet> create(@RequestBody Pet pet) {
        return ResponseEntity.ok(service.create(pet));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pet> get(@PathVariable int id) {
        return ResponseEntity.ok(service.get(id));
    }

    @GetMapping
    public ResponseEntity<List<Pet>> list() {
        return ResponseEntity.ok(service.list());
    }
}