package crsv.fisioterapia.Controller;

import crsv.fisioterapia.Models.DTO.CitaFisioterapiaDTO;
import crsv.fisioterapia.Service.CitaFisioterapiaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ApiFisioterapia")
@CrossOrigin(origins = "*")
public class CitaFisioterapiaController {

    @Autowired
    private CitaFisioterapiaService fisioService;

    @GetMapping("/Listar")
    public ResponseEntity<List<CitaFisioterapiaDTO>> listarTodas() {
        return ResponseEntity.ok(fisioService.obtenerTodas());
    }

    @GetMapping("/Buscar/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(fisioService.obtenerPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensaje", e.getMessage()));
        }
    }

    @PostMapping("/Registro")
    public ResponseEntity<?> registrarCita(@Valid @RequestBody CitaFisioterapiaDTO dto) {
        try {
            CitaFisioterapiaDTO nuevaCita = fisioService.registrarNuevaCita(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "status", "Success",
                    "mensaje", "Cita registrada correctamente",
                    "data", nuevaCita
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "Error: " + e.getMessage()));
        }
    }

    @PutMapping("/Actualizar/{id}")
    public ResponseEntity<?> actualizarCita(@PathVariable Long id, @Valid @RequestBody CitaFisioterapiaDTO dto) {
        try {
            CitaFisioterapiaDTO citaActualizada = fisioService.actualizarCita(id, dto);
            return ResponseEntity.ok(Map.of(
                    "status", "Success",
                    "mensaje", "Cita actualizada correctamente",
                    "data", citaActualizada
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("mensaje", "Error: " + e.getMessage()));
        }
    }

    @DeleteMapping("/Eliminar/{id}")
    public ResponseEntity<?> eliminarCita(@PathVariable Long id) {
        try {
            fisioService.eliminarCita(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("mensaje", "No se pudo eliminar: " + e.getMessage()));
        }
    }
}
