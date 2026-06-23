package crsv.fisioterapia.Service;

import crsv.fisioterapia.Entities.CitaFisioterapiaEntity;
import crsv.fisioterapia.Entities.DetallePlanTratamientoEntity;
import crsv.fisioterapia.Entities.LicenciadosEntity;
import crsv.fisioterapia.Entities.PacientesEntity;
import crsv.fisioterapia.Models.DTO.CitaFisioterapiaDTO;
import crsv.fisioterapia.Repositories.*;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class CitaFisioterapiaService {

    @Autowired private CitaFisioterapiaRepository repository;
    @Autowired private PacientesRepository pacienteRepo;
    @Autowired private LicenciadosRepository licenciadoRepo;
    @Autowired private CatModalidadesRepository modalidadRepo;
    @Autowired private CatTecnicasRepository tecnicaRepo;
    @Autowired private DetallePlanTratamientoRepository detalleRepo;

    public List<CitaFisioterapiaDTO> obtenerTodas() {
        return repository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public CitaFisioterapiaDTO obtenerPorId(Long id) {
        CitaFisioterapiaEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cita no encontrada con ID: " + id));
        return convertirADTO(entity);
    }

    @Transactional
    public CitaFisioterapiaDTO registrarNuevaCita(CitaFisioterapiaDTO json) {
        try {
            PacientesEntity paciente = pacienteRepo.findById(json.getIdPaciente())
                    .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

            LicenciadosEntity licenciado = licenciadoRepo.findById(json.getIdLicenciado())
                    .orElseThrow(() -> new RuntimeException("Licenciado asignado no existe"));

            CitaFisioterapiaEntity entity = new CitaFisioterapiaEntity();
            mapearDtoAEntity(json, entity);
            entity.setPaciente(paciente);
            entity.setLicenciado(licenciado);

            CitaFisioterapiaEntity guardada = repository.save(entity);

            // Guardar detalles del plan de tratamiento
            guardarDetalles(guardada, json);

            return convertirADTO(repository.findById(guardada.getId()).orElse(guardada));
        } catch (Exception e) {
            log.error("Error al registrar cita de fisioterapia: {}", e.getMessage());
            throw new RuntimeException("Error al procesar el guardado: " + e.getMessage());
        }
    }

    @Transactional
    public CitaFisioterapiaDTO actualizarCita(Long id, CitaFisioterapiaDTO json) {
        CitaFisioterapiaEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe registro clínico con ID: " + id));

        if (json.getEdad() != null) entity.setEdad(json.getEdad());
        if (json.getSexo() != null) entity.setSexo(json.getSexo());
        if (json.getNumeroRecibo() != null) entity.setNumeroRecibo(json.getNumeroRecibo());
        if (json.getHistoriaClinica() != null) entity.setHistoriaClinica(json.getHistoriaClinica());
        if (json.getObjetivosPlanTratamiento() != null) entity.setObjetivosPlanTratamiento(json.getObjetivosPlanTratamiento());

        if (json.getIdPaciente() != null) {
            pacienteRepo.findById(json.getIdPaciente()).ifPresent(entity::setPaciente);
        }
        if (json.getIdLicenciado() != null) {
            licenciadoRepo.findById(json.getIdLicenciado()).ifPresent(entity::setLicenciado);
        }

        CitaFisioterapiaEntity guardada = repository.save(entity);

        // Reemplazar detalles del plan de tratamiento si se envían
        if (json.getIdsModalidades() != null || json.getIdsTecnicas() != null) {
            detalleRepo.deleteAll(detalleRepo.findByCitaFisioterapiaId(id));
            guardarDetalles(guardada, json);
        }

        return convertirADTO(repository.findById(guardada.getId()).orElse(guardada));
    }

    @Transactional
    public void eliminarCita(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("ID de cita inexistente");
        }
        repository.deleteById(id);
    }

    // ---- MÉTODOS PRIVADOS ----

    private void guardarDetalles(CitaFisioterapiaEntity cita, CitaFisioterapiaDTO json) {
        List<Long> idsModalidades = json.getIdsModalidades() != null ? json.getIdsModalidades() : new ArrayList<>();
        List<Long> idsTecnicas = json.getIdsTecnicas() != null ? json.getIdsTecnicas() : new ArrayList<>();

        int maxSize = Math.max(idsModalidades.size(), idsTecnicas.size());

        for (int i = 0; i < maxSize; i++) {
            DetallePlanTratamientoEntity detalle = new DetallePlanTratamientoEntity();
            detalle.setCitaFisioterapia(cita);

            if (i < idsModalidades.size() && idsModalidades.get(i) != null) {
                modalidadRepo.findById(idsModalidades.get(i)).ifPresent(detalle::setModalidad);
            }
            if (i < idsTecnicas.size() && idsTecnicas.get(i) != null) {
                tecnicaRepo.findById(idsTecnicas.get(i)).ifPresent(detalle::setTecnica);
            }

            detalleRepo.save(detalle);
        }
    }

    private void mapearDtoAEntity(CitaFisioterapiaDTO dto, CitaFisioterapiaEntity entity) {
        entity.setEdad(dto.getEdad());
        entity.setSexo(dto.getSexo());
        entity.setNumeroRecibo(dto.getNumeroRecibo());
        entity.setHistoriaClinica(dto.getHistoriaClinica());
        entity.setObjetivosPlanTratamiento(dto.getObjetivosPlanTratamiento());
    }

    private CitaFisioterapiaDTO convertirADTO(CitaFisioterapiaEntity entity) {
        CitaFisioterapiaDTO dto = new CitaFisioterapiaDTO();
        dto.setId(entity.getId());
        dto.setEdad(entity.getEdad());
        dto.setSexo(entity.getSexo());
        dto.setNumeroRecibo(entity.getNumeroRecibo());
        dto.setHistoriaClinica(entity.getHistoriaClinica());
        dto.setObjetivosPlanTratamiento(entity.getObjetivosPlanTratamiento());

        if (entity.getPaciente() != null) dto.setIdPaciente(entity.getPaciente().getId());
        if (entity.getLicenciado() != null) dto.setIdLicenciado(entity.getLicenciado().getId());

        // Mapear detalles del plan de tratamiento
        if (entity.getDetalles() != null) {
            List<CitaFisioterapiaDTO.DetalleDTO> detallesDTO = entity.getDetalles().stream().map(d -> {
                CitaFisioterapiaDTO.DetalleDTO det = new CitaFisioterapiaDTO.DetalleDTO();
                det.setIdDetalle(d.getId());
                if (d.getModalidad() != null) {
                    det.setIdModalidad(d.getModalidad().getId());
                    det.setNombreModalidad(d.getModalidad().getNombreModalidad());
                }
                if (d.getTecnica() != null) {
                    det.setIdTecnica(d.getTecnica().getId());
                    det.setNombreTecnica(d.getTecnica().getNombreTecnica());
                }
                return det;
            }).collect(Collectors.toList());
            dto.setDetallesPlanTratamiento(detallesDTO);
        }

        return dto;
    }
}
