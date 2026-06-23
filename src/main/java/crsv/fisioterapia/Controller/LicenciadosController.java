package crsv.fisioterapia.Controllers;

import crsv.fisioterapia.Entities.LicenciadosEntity;
import crsv.fisioterapia.Service.LicenciadosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/licenciados")
@CrossOrigin(origins = "*")
public class LicenciadosController {

    @Autowired
    private LicenciadosService licenciadosService;

    // GET: Listar todos
    @GetMapping
    public ResponseEntity<List<LicenciadosEntity>> listarTodos() {
        return ResponseEntity.ok(licenciadosService.obtenerTodos());
    }

    // GET: Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(licenciadosService.obtenerPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // POST: Registrar nuevo (Cambiado de @HttpPost a @PostMapping de Spring)
    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody LicenciadosEntity licenciado) {
        try {
            LicenciadosEntity nuevo = licenciadosService.registrarLicenciado(licenciado);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // PUT: Actualizar existente
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody LicenciadosEntity json) {
        try {
            LicenciadosEntity actualizado = licenciadosService.actualizarLicenciado(id, json);
            return ResponseEntity.ok(actualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // DELETE: Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            licenciadosService.eliminarLicenciado(id);
            return ResponseEntity.ok("Licenciado eliminado correctamente.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}