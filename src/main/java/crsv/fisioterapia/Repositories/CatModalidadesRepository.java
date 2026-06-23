package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.CatModalidadesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatModalidadesRepository extends JpaRepository<CatModalidadesEntity, Long> {
}
