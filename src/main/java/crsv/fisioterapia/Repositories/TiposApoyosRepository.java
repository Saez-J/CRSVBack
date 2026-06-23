package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.TiposApoyosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TiposApoyosRepository extends JpaRepository<TiposApoyosEntity, Long> {
}