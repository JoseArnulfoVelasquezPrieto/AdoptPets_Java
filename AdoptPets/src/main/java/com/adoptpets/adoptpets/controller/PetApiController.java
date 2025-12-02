package com.adoptpets.adoptpets.controller;

import com.adoptpets.adoptpets.entity.Pet;
import com.adoptpets.adoptpets.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
@CrossOrigin(origins = "*") // Permite que el frontend acceda
public class PetApiController {

    @Autowired
    private PetRepository petRepository;

    // Obtener todas las mascotas
    @GetMapping
    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    // Obtener una mascota por ID
    @GetMapping("/{id}")
    public Pet getPetById(@PathVariable Long id) {
        return petRepository.findById(id).orElse(null);
    }

    // Crear mascota
    @PostMapping
    public Pet createPet(@RequestBody Pet pet) {
        return petRepository.save(pet);
    }

    // Actualizar mascota
    @PutMapping("/{id}")
    public Pet updatePet(@PathVariable Long id, @RequestBody Pet petDetails) {
        Pet pet = petRepository.findById(id).orElse(null);
        if (pet == null) return null;

        pet.setNombre(petDetails.getNombre());
        pet.setEspecie(petDetails.getEspecie());
        pet.setRaza(petDetails.getRaza());
        pet.setEdad(petDetails.getEdad());
        pet.setSexo(petDetails.getSexo());
        pet.setImageUrl(petDetails.getImageUrl());

        return petRepository.save(pet);
    }

    // Eliminar mascota
    @DeleteMapping("/{id}")
    public void deletePet(@PathVariable Long id) {
        petRepository.deleteById(id);
    }
}