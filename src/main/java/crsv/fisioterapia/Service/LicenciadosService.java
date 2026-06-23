package crsv.fisioterapia.Service;

import crsv.fisioterapia.Entities.LicenciadosEntity;
import crsv.fisioterapia.Repositories.LicenciadosRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class LicenciadosService {

    @Autowired
    private LicenciadosRepository licenciadosRepo;

    // 1. LISTAR TODOS LOS LICENCIADOS
    public List<LicenciadosEntity> obtenerTodos() {
        return licenciadosRepo.findAll();
    }

    // 2. BUSCAR POR ID
    public LicenciadosEntity obtenerPorId(Long id) {
        return licenciadosRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Licenciado no encontrado con el ID: " + id));
    }

    // 3. REGISTRAR NUEVO LICENCIADO
    @Transactional
    public LicenciadosEntity registrarLicenciado(LicenciadosEntity licenciado) {
        try {
            // Se remueve la validación manual del ID ya que Oracle
            // se encargará de generarlo automáticamente con la secuencia.
            return licenciadosRepo.save(licenciado);
        } catch (Exception e) {
            log.error("Error al registrar el licenciado: ", e);
            throw new RuntimeException("Error al guardar el licenciado: " + e.getMessage());
        }
    }

    // 4. ACTUALIZAR LICENCIADO
    @Transactional
    public LicenciadosEntity actualizarLicenciado(Long id, LicenciadosEntity json) {
        LicenciadosEntity existente = licenciadosRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el licenciado a actualizar con ID: " + id));

        // Actualizar relaciones si se envían en el JSON
        if (json.getUsuario() != null) {
            existente.setUsuario(json.getUsuario());
        }
        if (json.getClinica() != null) {
            existente.setClinica(json.getClinica());
        }

        return licenciadosRepo.save(existente);
    }

    // 5. ELIMINAR LICENCIADO
    @Transactional
    public void eliminarLicenciado(Long id) {
        LicenciadosEntity existente = licenciadosRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el licenciado a eliminar con ID: " + id));
        licenciadosRepo.delete(existente);
    }
}