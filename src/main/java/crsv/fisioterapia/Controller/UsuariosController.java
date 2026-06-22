package crsv.fisioterapia.Controller;

import crsv.fisioterapia.Exceptions.ExceptionUsuarioDuplicado;
import crsv.fisioterapia.Exceptions.ExceptionUsuarioNoEncontrado;
import crsv.fisioterapia.Exceptions.ExceptionUsuarioNoRegistrado;
import crsv.fisioterapia.Models.DTO.UsuariosDTO;
import crsv.fisioterapia.Service.UsuariosService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ApiUsuarios")
public class UsuariosController {
    @Autowired
    UsuariosService service;

    @GetMapping("/obtenerUsuarios")
    public List <UsuariosDTO> obtenerDatos(){
        return service.obtenerUsuarios();
    }

    @PostMapping("/IngresoUsuarios")
    public ResponseEntity<?> ingresarUsuarios(@Valid @RequestBody UsuariosDTO json, BindingResult bindingResult) {
        // 1. Validar errores de anotaciones (@NotEmpty, @Email, etc.)
        if (bindingResult.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(err -> errores.put(err.getField(), err.getDefaultMessage()));
            return ResponseEntity.badRequest().body(errores);
        }

        try {
            UsuariosDTO respuesta = service.insertarDatos(json);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "status", "Success",
                    "data", respuesta
            ));
        } catch (ExceptionUsuarioNoRegistrado e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "status", "Error",
                    "message", e.getMessage()
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "Error",
                    "detail", e.getMessage()
            ));
        }
    }

    @PutMapping("/editarUsuarios/{id}")
    public ResponseEntity <?> modificarUsuario(@PathVariable Long id, @Valid @RequestBody UsuariosDTO json, BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error -> errores.put(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(errores);
        }
        try {
            UsuariosDTO dto = service.actualizarUsuario(id, json);
            return ResponseEntity.ok(dto);
        } catch (ExceptionUsuarioNoEncontrado e){
            return ResponseEntity.notFound().build();
        } catch (ExceptionUsuarioDuplicado e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of(
                    "Error", "Datos duplicados",
                    "Campo", e.getCampoDuplicado()
            ));
        }
    }

    @DeleteMapping("/deleteUser/{id}")
    public ResponseEntity<Map<String, Object>> eliminarUsuario(@PathVariable Long id){
        try {
            if (!service.deleteUser(id)){
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .header("Error", "El usuario no Encontrado")
                        .body(Map.of(
                                "Error", "NOT FOUND",
                                "Mensaje", "El usuario no fue encontrado",
                                "Fehca  y Hora", Instant.now().toString()
                        ));
            }
            return ResponseEntity.ok().body(Map.of(
                    "status", "proceso completado",
                    "mensaje", "usuario eliminado exitosamente"
            ));
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "Error",
                    "message", "Error al Eliminar usuario",
                    "detail", e.getMessage()
            ));
        }
    }

}

