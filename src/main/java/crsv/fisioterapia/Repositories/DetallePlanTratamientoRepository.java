package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.DetallePlanTratamientoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetallePlanTratamientoRepository extends JpaRepository<DetallePlanTratamientoEntity, Long> {
    List<DetallePlanTratamientoEntity> findByCitaFisioterapiaId(Long idCita);
}
