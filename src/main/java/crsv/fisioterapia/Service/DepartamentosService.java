package crsv.fisioterapia.Service;

import crsv.fisioterapia.Entities.DepartamentosEntity;
import crsv.fisioterapia.Models.DTO.DepartamentosDTO;
import crsv.fisioterapia.Repositories.DepartamentosRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DepartamentosService {

    @Autowired
    DepartamentosRepository repo;

    /**
     * Obtiene todos los departamentos para llenar los Selects del formulario de Pacientes.
     */
    public List<DepartamentosDTO> obtenerDepartamentos() {
        try {
            List<DepartamentosEntity> lista = repo.findAll();
            return lista.stream()
                    .map(this::convertirADTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error al obtener la lista de departamentos: " + e.getMessage());
            throw new RuntimeException("Error al cargar el catálogo de departamentos");
        }
    }

    /**
     * Mapeo manual de Entity a DTO siguiendo tu estándar
     */
    private DepartamentosDTO convertirADTO(DepartamentosEntity entity) {
        DepartamentosDTO dto = new DepartamentosDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        return dto;
    }

    /**
     * Opcional: Si necesitas agregar nuevos departamentos desde el sistema
     */
    public DepartamentosDTO insertarDepartamento(DepartamentosDTO dto) {
        DepartamentosEntity entity = new DepartamentosEntity();
        entity.setNombre(dto.getNombre());

        DepartamentosEntity guardado = repo.save(entity);
        return convertirADTO(guardado);
    }
}
