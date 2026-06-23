package crsv.fisioterapia.Controller;

import crsv.fisioterapia.Models.DTO.CitaFisioterapiaDTO;
import crsv.fisioterapia.Service.CitaFisioterapiaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ApiFisioterapia")
@CrossOrigin(origins = "*") // Permite la conexión desde tu frontend local en el puerto 5501
public class CitaFisioterapiaController {

    @Autowired
    private CitaFisioterapiaService fisioService;

    @GetMapping("/Listar")
    public ResponseEntity<List<CitaFisioterapiaDTO>> listarTodas() {
        return ResponseEntity.ok(fisioService.obtenerTodas());
    }

    @PostMapping("/Registro")
    public ResponseEntity<?> registrarCita(@Valid @RequestBody CitaFisioterapiaDTO dto) {
        try {
            CitaFisioterapiaDTO nuevaCita = fisioService.registrarNuevaCita(dto);
            return ResponseEntity.ok(nuevaCita);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ResponseMensaje("Error: " + e.getMessage()));
        }
    }

    @PutMapping("/Actualizar/{id}")
    public ResponseEntity<?> actualizarCita(@PathVariable Long id, @Valid @RequestBody CitaFisioterapiaDTO dto) {
        try {
            CitaFisioterapiaDTO citaActualizada = fisioService.actualizarCita(id, dto);
            return ResponseEntity.ok(citaActualizada);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ResponseMensaje("Error: " + e.getMessage()));
        }
    }

    // Clase interna auxiliar para formatear los mensajes de error en JSON de forma limpia
    private static class ResponseMensaje {
        private String mensaje;
        public ResponseMensaje(String mensaje) { this.mensaje = mensaje; }
        public String getMensaje() { return mensaje; }
        public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    }
}