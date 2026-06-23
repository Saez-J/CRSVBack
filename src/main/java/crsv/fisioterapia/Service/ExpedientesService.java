package crsv.fisioterapia.Service;

import crsv.fisioterapia.Entities.ExpedientesEntity;
import crsv.fisioterapia.Repositories.ExpedientesRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ExpedientesService {

    @Autowired
    private ExpedientesRepository expedientesRepo;

    // 1. LISTAR TODOS LOS EXPEDIENTES
    public List<ExpedientesEntity> obtenerTodos() {
        return expedientesRepo.findAll();
    }

    // 2. BUSCAR POR ID
    public ExpedientesEntity obtenerPorId(Long id) {
        return expedientesRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Expediente clínico no encontrado con el ID: " + id));
    }

    // 3. REGISTRAR NUEVO EXPEDIENTE
    @Transactional
    public ExpedientesEntity registrarExpediente(ExpedientesEntity expediente) {
        try {
            // Validar únicamente que el número de expediente no esté duplicado en Oracle
            if (expediente.getNumeroExpediente() != null) {
                expedientesRepo.findByNumeroExpediente(expediente.getNumeroExpediente()).ifPresent(e -> {
                    throw new RuntimeException("El número de expediente ya se encuentra registrado.");
                });
            }

            return expedientesRepo.save(expediente);
        } catch (Exception e) {
            throw new RuntimeException("Error en el guardado del expediente: " + e.getMessage());
        }
    }

    // 4. ACTUALIZAR EXPEDIENTE
    @Transactional
    public ExpedientesEntity actualizarExpediente(Long id, ExpedientesEntity json) {
        ExpedientesEntity expedienteExistente = expedientesRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el expediente a actualizar con ID: " + id));

        if (json.getNumeroExpediente() != null) {
            expedienteExistente.setNumeroExpediente(json.getNumeroExpediente());
        }

        return expedientesRepo.save(expedienteExistente);
    }
}