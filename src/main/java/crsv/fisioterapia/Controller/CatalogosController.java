package crsv.fisioterapia.Controller;

import crsv.fisioterapia.Models.DTO.DepartamentosDTO;
import crsv.fisioterapia.Service.DepartamentosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ApiCatalogos")
public class CatalogosController {

    @Autowired
    DepartamentosService deptoService;

    // Endpoint para obtener los departamentos (GET)
    @GetMapping("/departamentos")
    public ResponseEntity<List<DepartamentosDTO>> getDepartamentos() {
        return ResponseEntity.ok(deptoService.obtenerDepartamentos());
    }

    // Endpoint para insertar departamentos (POST) - EL QUE NECESITAS AHORA
    @PostMapping("/ingresarDepartamento")
    public ResponseEntity<?> guardarDepartamento(@RequestBody DepartamentosDTO dto) {
        try {
            DepartamentosDTO respuesta = deptoService.insertarDepartamento(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al guardar departamento: " + e.getMessage());
        }
    }
}