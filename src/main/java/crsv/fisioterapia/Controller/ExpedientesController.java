package crsv.fisioterapia.Controllers;

import crsv.fisioterapia.Entities.ExpedientesEntity;
import crsv.fisioterapia.Repositories.ExpedientesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ApiExpedientes")
@CrossOrigin(origins = "*")
public class ExpedientesController {

    @Autowired
    private ExpedientesRepository expedientesRepo;

    @GetMapping("/Listar")
    public ResponseEntity<List<ExpedientesEntity>> listarTodos() {
        return ResponseEntity.ok(expedientesRepo.findAll());
    }
}