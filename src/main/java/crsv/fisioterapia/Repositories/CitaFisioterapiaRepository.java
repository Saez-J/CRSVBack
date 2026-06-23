package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.CitaFisioterapiaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaFisioterapiaRepository extends JpaRepository<CitaFisioterapiaEntity, Long> {
    // Hereda automáticamente todos los métodos de CRUD (save, findById, findAll, delete)
}