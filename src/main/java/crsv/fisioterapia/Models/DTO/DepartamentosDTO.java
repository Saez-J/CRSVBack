package crsv.fisioterapia.Models.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DepartamentosDTO {
    private Long id;

    @NotBlank(message = "El nombre del departamento es obligatorio")
    private String nombre;
}