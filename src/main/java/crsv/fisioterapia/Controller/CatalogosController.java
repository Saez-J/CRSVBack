package crsv.fisioterapia.Controller;

import crsv.fisioterapia.Entities.CatModalidadesEntity;
import crsv.fisioterapia.Entities.CatTecnicasEntity;
import crsv.fisioterapia.Entities.TiposApoyosEntity;
import crsv.fisioterapia.Entities.TiposMarchasEntity;
import crsv.fisioterapia.Models.DTO.DepartamentosDTO;
import crsv.fisioterapia.Repositories.CatModalidadesRepository;
import crsv.fisioterapia.Repositories.CatTecnicasRepository;
import crsv.fisioterapia.Repositories.TiposApoyosRepository;
import crsv.fisioterapia.Repositories.TiposMarchasRepository;
import crsv.fisioterapia.Service.DepartamentosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ApiCatalogos")
@CrossOrigin(origins = "*")
public class CatalogosController {

    @Autowired private CatModalidadesRepository modalidadesRepo;
    @Autowired private CatTecnicasRepository tecnicasRepo;
    @Autowired private TiposMarchasRepository marchasRepo;
    @Autowired private TiposApoyosRepository apoyosRepo;
    @Autowired private DepartamentosService deptoService;

    // --- Catálogos del plan de tratamiento ---

    @GetMapping("/modalidades")
    public ResponseEntity<List<CatModalidadesEntity>> getModalidades() {
        return ResponseEntity.ok(modalidadesRepo.findAll());
    }

    @GetMapping("/tecnicas")
    public ResponseEntity<List<CatTecnicasEntity>> getTecnicas() {
        return ResponseEntity.ok(tecnicasRepo.findAll());
    }

    // --- Catálogos de exploración física ---

    @GetMapping("/marchas")
    public ResponseEntity<List<TiposMarchasEntity>> getMarchas() {
        return ResponseEntity.ok(marchasRepo.findAll());
    }

    @GetMapping("/apoyos")
    public ResponseEntity<List<TiposApoyosEntity>> getApoyos() {
        return ResponseEntity.ok(apoyosRepo.findAll());
    }

    // --- Departamentos (para el formulario de Pacientes) ---

    @GetMapping("/departamentos")
    public ResponseEntity<List<DepartamentosDTO>> getDepartamentos() {
        return ResponseEntity.ok(deptoService.obtenerDepartamentos());
    }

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
