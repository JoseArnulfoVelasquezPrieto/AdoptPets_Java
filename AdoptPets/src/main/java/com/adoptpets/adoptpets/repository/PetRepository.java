package com.adoptpets.adoptpets.repository;

import com.adoptpets.adoptpets.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {

    List<Pet> findByEspecie(String especie);

    List<Pet> findBySexo(String sexo);

    List<Pet> findByEdad(Integer edad);

    List<Pet> findByEspecieAndSexo(String especie, String sexo);

    List<Pet> findByEspecieAndSexoAndEdad(String especie, String sexo, Integer edad);
}