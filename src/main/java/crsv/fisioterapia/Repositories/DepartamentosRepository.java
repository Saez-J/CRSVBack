package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.DepartamentosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartamentosRepository extends JpaRepository<DepartamentosEntity, Long> {

    // Opcional: Por si necesitas buscar un departamento por su nombre exacto
    Optional<DepartamentosEntity> findByNombre(String nombre);
}