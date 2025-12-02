package com.adoptpets.adoptpets.repository;

import com.adoptpets.adoptpets.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MascotaRepository extends JpaRepository<Pet, Long> {

    // FILTROS SIMPLES
    List<Pet> findByEspecieContainingIgnoreCase(String especie);

    List<Pet> findBySexo(String sexo);

    List<Pet> findByRazaContainingIgnoreCase(String raza);

    List<Pet> findByEdad(Integer edad);

    // FILTRO MÚLTIPLE
    @Query("SELECT p FROM Pet p " +
           "WHERE (:especie IS NULL OR p.especie = :especie) " +
           "AND (:sexo IS NULL OR p.sexo = :sexo) " +
           "AND (:edad IS NULL OR p.edad = :edad)")
    List<Pet> filtrar(
            @Param("especie") String especie,
            @Param("sexo") String sexo,
            @Param("edad") Integer edad
    );
}