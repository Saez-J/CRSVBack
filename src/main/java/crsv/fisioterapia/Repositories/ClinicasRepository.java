package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.ClinicasEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClinicasRepository extends JpaRepository<ClinicasEntity, Long> {
}