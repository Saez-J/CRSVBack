package crsv.fisioterapia.Repositories;

import crsv.fisioterapia.Entities.LicenciadosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LicenciadosRepository extends JpaRepository<LicenciadosEntity, Long> {
    // Por si necesitas buscar a un licenciado directamente por su ID de usuario asociado
    Optional<LicenciadosEntity> findByUsuarioId(Long idUsuario);
}