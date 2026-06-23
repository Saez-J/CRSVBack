package crsv.fisioterapia.Controller;

import crsv.fisioterapia.Models.DTO.PacientesDTO;
import crsv.fisioterapia.Service.PacientesService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ApiPacientes")
@CrossOrigin(origins = "*")
public class PacientesController {

    // Declaración nativa del Logger para solucionar el error de compilación
    private static final Logger log = LoggerFactory.getLogger(PacientesController.class);

    @Autowired
    private PacientesService service;

    // --- REGISTRO DE PACIENTE ---
    @PostMapping("/Registro")
    public ResponseEntity<?> registrar(@Valid @RequestBody PacientesDTO json, BindingResult result) {

        // 1. Validaciones de anotaciones (@NotBlank, @NotNull, @Size)
        if (result.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            result.getFieldErrors().forEach(err ->
                    errores.put(err.getField(), err.getDefaultMessage())
            );
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "Error",
                    "mensaje", "Datos de formulario inválidos",
                    "errores", errores
            ));
        }

        try {
            // 2. Llamada al servicio que maneja la lógica de menores de edad
            PacientesDTO respuesta = service.registrarNuevoPaciente(json);

            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "status", "Success",
                    "mensaje", "Paciente, Expediente y Responsable procesados correctamente",
                    "data", respuesta
            ));

        } catch (RuntimeException e) {
            // 3. Captura errores de lógica (Ej: "El paciente es menor y requiere responsable")
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "status", "Error",
                    "mensaje", e.getMessage()
            ));
        } catch (Exception e) {
            // 4. Errores inesperados de base de datos o servidor
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "Error",
                    "mensaje", "Error interno al procesar el registro",
                    "detail", e.getMessage()
            ));
        }
    }

    // --- LISTAR TODOS ---
    @GetMapping("/Listar")
    public ResponseEntity<?> listarTodos() {
        try {
            List<PacientesDTO> lista = service.obtenerTodos();
            return ResponseEntity.ok(lista);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("status", "Error", "detail", e.getMessage()));
        }
    }

    // --- ACTUALIZAR ---
    @PutMapping("/Actualizar/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody PacientesDTO json, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(Map.of("status", "Error", "mensaje", "Datos inválidos"));
        }
        try {
            PacientesDTO actualizado = service.actualizarPaciente(id, json);
            return ResponseEntity.ok(Map.of(
                    "status", "Success",
                    "mensaje", "Datos actualizados correctamente",
                    "data", actualizado
            ));
        } catch (Exception e) {
            // Cambiamos temporalmente a 500 y mapeamos a "mensaje" para que tu JS lo capture en el alert
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("status", "Error", "mensaje", "Fallo crítico en el servidor: " + e.getMessage()));
        }
    }

    // --- ELIMINAR (Estructura Ideal Estándar) ---
    @DeleteMapping("/Eliminar/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            service.eliminarPaciente(id);
            // Retorna HTTP 204 (No Content) sin cuerpo, perfectamente compatible con el nuevo JS
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            // Registra el error detallado de forma segura en la consola de Spring Boot
            log.error("Error al eliminar el paciente con ID {}: {}", id, e.getMessage());

            // Retorna un HTTP 500 con la clave "mensaje" sincronizada para capturarla en el alert
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("status", "Error", "mensaje", "No se pudo eliminar el registro: " + e.getMessage()));
        }
    }
}