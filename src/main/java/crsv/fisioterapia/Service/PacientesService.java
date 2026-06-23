package crsv.fisioterapia.Service;

import crsv.fisioterapia.Entities.*;
import crsv.fisioterapia.Exceptions.ExceptionUsuarioNoEncontrado;
import crsv.fisioterapia.Exceptions.ExceptionUsuarioNoRegistrado;
import crsv.fisioterapia.Models.DTO.PacientesDTO;
import crsv.fisioterapia.Repositories.DepartamentosRepository;
import crsv.fisioterapia.Repositories.PacientesRepository;
import crsv.fisioterapia.Repositories.ResponsableRepository;
import crsv.fisioterapia.Repositories.UsuariosRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PacientesService {

    @Autowired
    private PacientesRepository pacienteRepo;
    @Autowired
    private UsuariosRepository usuarioRepo;
    @Autowired
    private DepartamentosRepository deptoRepo;
    @Autowired
    private ResponsableRepository responsableRepo;

    public List<PacientesDTO> obtenerTodos() {
        try {
            return pacienteRepo.findAll().stream()
                    .map(this::convertirADTO)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            log.error("Error al listar pacientes: {}", e.getMessage());
            throw new RuntimeException("Error interno al procesar la lista");
        }
    }

    @Transactional
    public PacientesDTO registrarNuevoPaciente(PacientesDTO json) {
        try {
            UsuariosEntity usuario = usuarioRepo.findById(json.getIdUsuario())
                    .orElseThrow(() -> new ExceptionUsuarioNoEncontrado("Usuario base no existe"));

            DepartamentosEntity depto = deptoRepo.findById(json.getIdDepartamento())
                    .orElseThrow(() -> new RuntimeException("Departamento no válido"));

            ExpedientesEntity expediente = new ExpedientesEntity();
            // Generación simple de número de expediente
            expediente.setNumeroExpediente(System.currentTimeMillis() / 1000);

            PacientesEntity paciente = new PacientesEntity();
            mapearDtoAEntity(json, paciente);

            paciente.setUsuario(usuario);
            paciente.setDepartamento(depto);
            paciente.setExpediente(expediente);

            // Lógica para menores de edad y responsables
            if (json.getFechaNacimiento() != null) {
                int edad = Period.between(json.getFechaNacimiento(), LocalDate.now()).getYears();
                if (edad < 18) {
                    if (json.getResponsableNombre() == null) {
                        throw new RuntimeException("Se requiere un responsable para pacientes menores de edad.");
                    }
                    ResponsableEntity responsable = new ResponsableEntity();
                    responsable.setNombre(json.getResponsableNombre().getNombre());
                    responsable.setApellido(json.getResponsableNombre().getApellido());
                    responsable.setDui(json.getResponsableNombre().getDui());
                    responsable.setTelefono(json.getResponsableNombre().getTelefono());
                    responsable.setParentesco(json.getResponsableNombre().getParentesco());
                    responsable.setPaciente(paciente);
                    paciente.setResponsable(responsable);
                }
            }

            return convertirADTO(pacienteRepo.save(paciente));
        } catch (Exception e) {
            log.error("Error al registrar paciente: {}", e.getMessage());
            throw new ExceptionUsuarioNoRegistrado("Error: " + e.getMessage());
        }
    }

    @Transactional
    public PacientesDTO actualizarPaciente(Long id, PacientesDTO json) {
        PacientesEntity paciente = pacienteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("No existe el paciente con ID: " + id));

        // Validaciones minuciosas campo por campo para evitar la sobrescritura con nulos
        if (json.getNombre() != null && !json.getNombre().trim().isEmpty()) {
            paciente.setNombre(json.getNombre());
        }
        if (json.getDui() != null && !json.getDui().trim().isEmpty()) {
            paciente.setDui(json.getDui());
        }
        if (json.getDue() != null && !json.getDue().trim().isEmpty()) {
            paciente.setDue(json.getDue());
        }
        if (json.getFechaNacimiento() != null) {
            paciente.setFechaNacimiento(json.getFechaNacimiento());
        }
        if (json.getTelefono() != null && !json.getTelefono().trim().isEmpty()) {
            paciente.setTelefono(json.getTelefono());
        }
        if (json.getMunicipio() != null && !json.getMunicipio().trim().isEmpty()) {
            paciente.setMunicipio(json.getMunicipio());
        }
        if (json.getDireccion() != null && !json.getDireccion().trim().isEmpty()) {
            paciente.setDireccion(json.getDireccion());
        }
        if (json.getEscolaridad() != null && !json.getEscolaridad().trim().isEmpty()) {
            paciente.setEscolaridad(json.getEscolaridad());
        }
        if (json.getEstadoCivil() != null && !json.getEstadoCivil().trim().isEmpty()) {
            paciente.setEstadoCivil(json.getEstadoCivil());
        }

        // Actualización condicional del departamento relacional
        if (json.getIdDepartamento() != null) {
            deptoRepo.findById(json.getIdDepartamento()).ifPresent(paciente::setDepartamento);
        }

        // Manejo y actualización selectiva de los datos del responsable si aplican
        if (json.getResponsableNombre() != null) {
            ResponsableEntity responsable = paciente.getResponsable();
            if (responsable == null) {
                responsable = new ResponsableEntity();
                responsable.setPaciente(paciente);
            }
            if (json.getResponsableNombre().getNombre() != null) responsable.setNombre(json.getResponsableNombre().getNombre());
            if (json.getResponsableNombre().getApellido() != null) responsable.setApellido(json.getResponsableNombre().getApellido());
            if (json.getResponsableNombre().getDui() != null) responsable.setDui(json.getResponsableNombre().getDui());
            if (json.getResponsableNombre().getTelefono() != null) responsable.setTelefono(json.getResponsableNombre().getTelefono());
            if (json.getResponsableNombre().getParentesco() != null) responsable.setParentesco(json.getResponsableNombre().getParentesco());

            paciente.setResponsable(responsable);
        }

        return convertirADTO(pacienteRepo.save(paciente));
    }

    @Transactional
    public void eliminarPaciente(Long id) {
        if (!pacienteRepo.existsById(id)) {
            throw new RuntimeException("ID de paciente inexistente");
        }
        pacienteRepo.deleteById(id);
    }

    private void mapearDtoAEntity(PacientesDTO dto, PacientesEntity entity) {
        entity.setNombre(dto.getNombre());
        entity.setDui(dto.getDui());
        entity.setDue(dto.getDue());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setTelefono(dto.getTelefono());
        entity.setMunicipio(dto.getMunicipio());
        entity.setDireccion(dto.getDireccion());
        entity.setEscolaridad(dto.getEscolaridad());
        entity.setEstadoCivil(dto.getEstadoCivil());
    }

    private PacientesDTO convertirADTO(PacientesEntity entity) {
        PacientesDTO dto = new PacientesDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre() != null ? entity.getNombre() : "Sin Nombre");
        dto.setDui(entity.getDui());
        dto.setDue(entity.getDue());
        dto.setFechaNacimiento(entity.getFechaNacimiento());
        dto.setTelefono(entity.getTelefono());
        dto.setMunicipio(entity.getMunicipio());
        dto.setDireccion(entity.getDireccion());
        dto.setEscolaridad(entity.getEscolaridad());
        dto.setEstadoCivil(entity.getEstadoCivil());

        if (entity.getUsuario() != null) dto.setIdUsuario(entity.getUsuario().getId());
        if (entity.getDepartamento() != null) dto.setIdDepartamento(entity.getDepartamento().getId());
        if (entity.getExpediente() != null) dto.setNumeroExpediente(entity.getExpediente().getNumeroExpediente());

        if (entity.getResponsable() != null) {
            PacientesDTO.ResponsableDTO respDto = new PacientesDTO.ResponsableDTO();
            respDto.setNombre(entity.getResponsable().getNombre());
            respDto.setApellido(entity.getResponsable().getApellido());
            respDto.setDui(entity.getResponsable().getDui());
            respDto.setTelefono(entity.getResponsable().getTelefono());
            respDto.setParentesco(entity.getResponsable().getParentesco());
            dto.setResponsableNombre(respDto);
        }

        return dto;
    }
}