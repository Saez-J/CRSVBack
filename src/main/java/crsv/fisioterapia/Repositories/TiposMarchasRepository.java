package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.TiposMarchasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TiposMarchasRepository extends JpaRepository<TiposMarchasEntity, Long> {
}