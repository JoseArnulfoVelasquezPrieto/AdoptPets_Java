package com.adoptpets.adoptpets.service;

import com.adoptpets.adoptpets.entity.Pet;
import java.util.List;

public interface PetService {

    List<Pet> findAll();

    List<Pet> filterPets(String especie, String sexo, Integer edad);
}