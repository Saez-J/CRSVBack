package crsv.fisioterapia.Service;

import crsv.fisioterapia.Entities.UsuariosEntity;
import crsv.fisioterapia.Exceptions.ExceptionUsuarioNoEncontrado;
import crsv.fisioterapia.Exceptions.ExceptionUsuarioNoRegistrado;
import crsv.fisioterapia.Models.DTO.UsuariosDTO;
import crsv.fisioterapia.Repositories.UsuariosRepository;
import jakarta.validation.Valid;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@Slf4j
public class UsuariosService {
    @Autowired
    UsuariosRepository repo;

    public List<UsuariosDTO> obtenerUsuarios() {
        List<UsuariosEntity> lista =repo.findAll();
        return lista.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    private UsuariosDTO convertirADTO(UsuariosEntity entity){
        UsuariosDTO dto = new UsuariosDTO();
        dto.setId (entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setApellido(entity.getApellido());
        dto.setEmail(entity.getEmail());
        dto.setContrasenia(entity.getContrasenia());
        return dto;
    }


    public UsuariosDTO insertarDatos(@Valid UsuariosDTO json) {
        if (json == null || json.getContrasenia() == null || json.getContrasenia().isEmpty()){
            throw new IllegalArgumentException("Usuario o contraseña no pueden ser nulas");
        }
        try {
            UsuariosEntity entity = convertirAEntity(json);
            UsuariosEntity respuesta = repo.save(entity);
            return convertirADTO(respuesta);
        } catch (Exception e){
            log.error("Error al registrar el usuario: " + e.getMessage());
            throw new ExceptionUsuarioNoRegistrado("Error al registrar Usuario");
        }
    }

    private UsuariosEntity convertirAEntity(@Valid UsuariosDTO json){
        UsuariosEntity entity = new UsuariosEntity();
        entity.setId (json.getId());
        entity.setNombre(json.getNombre());
        entity.setApellido(json.getApellido());
        entity.setEmail(json.getEmail());
        entity.setContrasenia(json.getContrasenia());
        return entity;
    }

    public UsuariosDTO actualizarUsuario(Long id, @Valid UsuariosDTO json) {
        // 1. Buscamos el objeto REAL que está en la DB
        UsuariosEntity usuarioDB = repo.findById(id)
                .orElseThrow(() -> new ExceptionUsuarioNoEncontrado("Usuario no Encontrado"));

        // 2. En lugar de crear un objeto nuevo, "pasamos" los datos del JSON al objeto de la DB
        usuarioDB.setNombre(json.getNombre());
        usuarioDB.setApellido(json.getApellido());
        usuarioDB.setEmail(json.getEmail());
        usuarioDB.setContrasenia(json.getContrasenia());

        // 3. Al guardar el objeto que ya estaba "Managed", Hibernate hace un UPDATE limpio
        UsuariosEntity usuarioActualizado = repo.save(usuarioDB);
        return convertirADTO(usuarioActualizado);
    }

    public boolean deleteUser(Long id) {
        UsuariosEntity existente = repo.findById(id).orElse(null);
        if (existente !=null){
            repo.deleteById(id);
            return true;
        } else {
            log.error("Usuario no Encontrado");
            return false;
        }
    }
}
