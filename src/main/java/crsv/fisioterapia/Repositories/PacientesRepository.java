package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.PacientesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface PacientesRepository extends JpaRepository<PacientesEntity, Long> {

    // Buscar por DUI (Para el buscador que estás haciendo en el front)
    Optional<PacientesEntity> findByDui(String dui);

    // Buscar por DUE
    Optional<PacientesEntity> findByDue(String due);

    // Buscar pacientes por municipio (Para reportes)
    List<PacientesEntity> findByMunicipioContainingIgnoreCase(String municipio);

    // Buscar por el ID del Usuario relacionado
    Optional<PacientesEntity> findByUsuarioId(Long idUsuario);
}
