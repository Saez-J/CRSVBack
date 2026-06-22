package crsv.fisioterapia.Models.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString @EqualsAndHashCode
public class UsuariosDTO {
    @Positive(message = "El Id debe de  ser positivo")
    private Long id;

    @NotBlank
    private String nombre;

    @NotBlank
    private String apellido;

    @NotBlank
    @Email(message = "Debe ingresar un Formato de Correo Valido")
    private String email;

    @NotBlank
    @Size(min = 8, message = "La contraseña debe tener minimo 8 caracteres")
    private String contrasenia;
}
