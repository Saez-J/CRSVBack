package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.PacientesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface PacientesRepository extends JpaRepository<PacientesEntity, Long> {
    Optional<PacientesEntity> findByDui(String dui);
    Optional<PacientesEntity> findByDue(String due);
    List<PacientesEntity> findByMunicipioContainingIgnoreCase(String municipio);
}
