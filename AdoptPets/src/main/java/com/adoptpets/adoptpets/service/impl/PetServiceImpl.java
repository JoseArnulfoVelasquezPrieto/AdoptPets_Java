package com.adoptpets.adoptpets.service.impl;

import com.adoptpets.adoptpets.entity.Pet;
import com.adoptpets.adoptpets.repository.PetRepository;
import com.adoptpets.adoptpets.service.PetService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;

    public PetServiceImpl(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    @Override
    public List<Pet> findAll() {
        return petRepository.findAll();
    }

    @Override
    public List<Pet> filterPets(String especie, String sexo, Integer edad) {

        boolean especieVacia = (especie == null || especie.isEmpty());
        boolean sexoVacio = (sexo == null || sexo.isEmpty());
        boolean edadVacia = (edad == null);

        // Sin filtros
        if (especieVacia && sexoVacio && edadVacia) {
            return petRepository.findAll();
        }

        // Solo especie
        if (!especieVacia && sexoVacio && edadVacia) {
            return petRepository.findByEspecie(especie);
        }

        // Solo sexo
        if (especieVacia && !sexoVacio && edadVacia) {
            return petRepository.findBySexo(sexo);
        }

        // Solo edad
        if (especieVacia && sexoVacio && !edadVacia) {
            return petRepository.findByEdad(edad);
        }

        // Especie + sexo
        if (!especieVacia && !sexoVacio && edadVacia) {
            return petRepository.findByEspecieAndSexo(especie, sexo);
        }

        // Especie + sexo + edad
        return petRepository.findByEspecieAndSexoAndEdad(especie, sexo, edad);
    }
}