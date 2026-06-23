package crsv.fisioterapia.Service;

import crsv.fisioterapia.Entities.*;
import crsv.fisioterapia.Models.DTO.CitaFisioterapiaDTO;
import crsv.fisioterapia.Repositories.*;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class CitaFisioterapiaService {

    @Autowired private CitaFisioterapiaRepository repository;
    @Autowired private PacientesRepository pacienteRepo;
    @Autowired private ExpedientesRepository expedienteRepo;
    @Autowired private LicenciadosRepository licenciadoRepo;
    @Autowired private TiposMarchasRepository marchaRepo;
    @Autowired private TiposApoyosRepository apoyoRepo;

    public List<CitaFisioterapiaDTO> obtenerTodas() {
        return repository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public CitaFisioterapiaDTO registrarNuevaCita(CitaFisioterapiaDTO json) {
        try {
            PacientesEntity paciente = pacienteRepo.findById(json.getIdPaciente())
                    .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

            ExpedientesEntity expediente = expedienteRepo.findById(json.getIdExpediente())
                    .orElseThrow(() -> new RuntimeException("Expediente no encontrado"));

            LicenciadosEntity licenciado = licenciadoRepo.findById(json.getIdLicenciado())
                    .orElseThrow(() -> new RuntimeException("Licenciado asignado no existe"));

            CitaFisioterapiaEntity entity = new CitaFisioterapiaEntity();
            mapearDtoAEntity(json, entity);

            entity.setPaciente(paciente);
            entity.setExpediente(expediente);
            entity.setLicenciado(licenciado);

            // Asignación condicional de llaves foráneas maestras (Marchas y Apoyos)
            if (json.getIdTipoMarcha() != null) {
                marchaRepo.findById(json.getIdTipoMarcha()).ifPresent(entity::setTipoMarcha);
            }
            if (json.getIdTipoApoyo() != null) {
                apoyoRepo.findById(json.getIdTipoApoyo()).ifPresent(entity::setTipoApoyo);
            }

            return convertirADTO(repository.save(entity));
        } catch (Exception e) {
            log.error("Error al registrar ficha de fisioterapia: {}", e.getMessage());
            throw new RuntimeException("Error al procesar el guardado: " + e.getMessage());
        }
    }

    @Transactional
    public CitaFisioterapiaDTO actualizarCita(Long id, CitaFisioterapiaDTO json) {
        CitaFisioterapiaEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe registro clínico con ID: " + id));

        // Actualización minuciosa para evitar sobreescritura destructiva
        if (json.getEdad() != null) entity.setEdad(json.getEdad());
        if (json.getSexo() != null) entity.setSexo(json.getSexo());
        if (json.getNumeroRecibo() != null) entity.setNumeroRecibo(json.getNumeroRecibo());
        if (json.getHistoriaClinica() != null) entity.setHistoriaClinica(json.getHistoriaClinica());
        if (json.getEvaluacionPalpatoria() != null) entity.setEvaluacionPalpatoria(json.getEvaluacionPalpatoria());
        if (json.getTono() != null) entity.setTono(json.getTono());
        if (json.getTrofismo() != null) entity.setTrofismo(json.getTrofismo());
        if (json.getPiel() != null) entity.setPiel(json.getPiel());
        if (json.getInflamacion() != null) entity.setInflamacion(json.getInflamacion());
        if (json.getCicatriz() != null) entity.setCicatriz(json.getCicatriz());
        if (json.getEstadoPiel() != null) entity.setEstadoPiel(json.getEstadoPiel());
        if (json.getEdema() != null) entity.setEdema(json.getEdema());
        if (json.getUsoAditamentos() != null) entity.setUsoAditamentos(json.getUsoAditamentos());
        if (json.getUsoAditamentoTipo() != null) entity.setUsoAditamentoTipo(json.getUsoAditamentoTipo());
        if (json.getObjetivosPlanTratamiento() != null) entity.setObjetivosPlanTratamiento(json.getObjetivosPlanTratamiento());

        // Manejo híbrido de actualizaciones de texto o relaciones maestras
        entity.setDetalleMarchaExtra(json.getDetalleMarchaExtra());
        entity.setDetalleApoyoExtra(json.getDetalleApoyoExtra());

        if (json.getIdTipoMarcha() != null) {
            marchaRepo.findById(json.getIdTipoMarcha()).ifPresent(entity::setTipoMarcha);
        } else {
            entity.setTipoMarcha(null); // Si ahora es manual, borra la relación fija
        }

        if (json.getIdTipoApoyo() != null) {
            apoyoRepo.findById(json.getIdTipoApoyo()).ifPresent(entity::setTipoApoyo);
        } else {
            entity.setTipoApoyo(null);
        }

        return convertirADTO(repository.save(entity));
    }

    private void mapearDtoAEntity(CitaFisioterapiaDTO dto, CitaFisioterapiaEntity entity) {
        entity.setEdad(dto.getEdad());
        entity.setSexo(dto.getSexo());
        entity.setNumeroRecibo(dto.getNumeroRecibo());
        entity.setHistoriaClinica(dto.getHistoriaClinica());
        entity.setEvaluacionPalpatoria(dto.getEvaluacionPalpatoria());
        entity.setTono(dto.getTono());
        entity.setTrofismo(dto.getTrofismo());
        entity.setPiel(dto.getPiel());
        entity.setInflamacion(dto.getInflamacion());
        entity.setCicatriz(dto.getCicatriz());
        entity.setEstadoPiel(dto.getEstadoPiel());
        entity.setEdema(dto.getEdema());
        entity.setSensibilidadSuperficial(dto.getSensibilidadSuperficial());
        entity.setSensibilidadProfunda(dto.getSensibilidadProfunda());
        entity.setExamenPostural(dto.getExamenPostural());
        entity.setEvaluacionMuscular(dto.getEvaluacionMuscular());
        entity.setEvaluacionArticular(dto.getEvaluacionArticular());
        entity.setPruebasARealizar(dto.getPruebasARealizar());
        entity.setPositivoNegativo(dto.getPositivoNegativo());
        entity.setObservaciones(dto.getObservaciones());
        entity.setUsoAditamentos(dto.getUsoAditamentos());
        entity.setUsoAditamentoTipo(dto.getUsoAditamentoTipo());
        entity.setObjetivosPlanTratamiento(dto.getObjetivosPlanTratamiento());
        entity.setDetalleMarchaExtra(dto.getDetalleMarchaExtra());
        entity.setDetalleApoyoExtra(dto.getDetalleApoyoExtra());
    }

    private CitaFisioterapiaDTO convertirADTO(CitaFisioterapiaEntity entity) {
        CitaFisioterapiaDTO dto = new CitaFisioterapiaDTO();
        dto.setId(entity.getId());
        dto.setEdad(entity.getEdad());
        dto.setSexo(entity.getSexo());
        dto.setNumeroRecibo(entity.getNumeroRecibo());
        dto.setHistoriaClinica(entity.getHistoriaClinica());
        dto.setEvaluacionPalpatoria(entity.getEvaluacionPalpatoria());
        dto.setTono(entity.getTono());
        dto.setTrofismo(entity.getTrofismo());
        dto.setPiel(entity.getPiel());
        dto.setInflamacion(entity.getInflamacion());
        dto.setCicatriz(entity.getCicatriz());
        dto.setEstadoPiel(entity.getEstadoPiel());
        dto.setEdema(entity.getEdema());
        dto.setSensibilidadSuperficial(entity.getSensibilidadSuperficial());
        dto.setSensibilidadProfunda(entity.getSensibilidadProfunda());
        dto.setExamenPostural(entity.getExamenPostural());
        dto.setEvaluacionMuscular(entity.getEvaluacionMuscular());
        dto.setEvaluacionArticular(entity.getEvaluacionArticular());
        dto.setPruebasARealizar(entity.getPruebasARealizar());
        dto.setPositivoNegativo(entity.getPositivoNegativo());
        dto.setObservaciones(entity.getObservaciones());
        dto.setUsoAditamentos(entity.getUsoAditamentos());
        dto.setUsoAditamentoTipo(entity.getUsoAditamentoTipo());
        dto.setObjetivosPlanTratamiento(entity.getObjetivosPlanTratamiento());
        dto.setDetalleMarchaExtra(entity.getDetalleMarchaExtra());
        dto.setDetalleApoyoExtra(entity.getDetalleApoyoExtra());

        if (entity.getPaciente() != null) dto.setIdPaciente(entity.getPaciente().getId());
        if (entity.getExpediente() != null) dto.setIdExpediente(entity.getExpediente().getId());
        if (entity.getLicenciado() != null) dto.setIdLicenciado(entity.getLicenciado().getId());
        if (entity.getTipoMarcha() != null) dto.setIdTipoMarcha(entity.getTipoMarcha().getId());
        if (entity.getTipoApoyo() != null) dto.setIdTipoApoyo(entity.getTipoApoyo().getId());

        return dto;
    }
}