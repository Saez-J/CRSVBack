package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.ExpedientesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ExpedientesRepository extends JpaRepository<ExpedientesEntity, Long> {

    // Útil para cuando quieras buscar si un número de expediente ya existe
    Optional<ExpedientesEntity> findByNumeroExpediente(Long numeroExpediente);
}