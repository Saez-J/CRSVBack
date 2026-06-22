package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.ResponsableEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ResponsableRepository extends JpaRepository<crsv.fisioterapia.Entities.ResponsableEntity, Long> {
    // Aquí podrías agregar búsquedas por DUI del responsable si fuera necesario
    Optional<crsv.fisioterapia.Entities.ResponsableEntity> findByDui(String dui);
}