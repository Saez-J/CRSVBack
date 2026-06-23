package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.CatTecnicasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatTecnicasRepository extends JpaRepository<CatTecnicasEntity, Long> {
}
