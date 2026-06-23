package crsv.fisioterapia.Models.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDate;

@Getter
@Setter
@ToString
public class PacientesDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El DUI es obligatorio")
    @Size(max = 10)
    private String dui;

    @Size(max = 7)
    private String due;

    @NotNull(message = "La fecha de nacimiento es requerida")
    private LocalDate fechaNacimiento;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(max = 9)
    private String telefono;

    private String municipio;
    private String direccion;
    private String escolaridad;
    private String estadoCivil;

    @NotNull(message = "El ID de departamento es necesario")
    private Long idDepartamento;

    // Número de expediente legible (el número natural, no el ID interno)
    private Long numeroExpediente;

    // Datos del responsable (solo requerido si el paciente es menor de edad)
    private ResponsableDTO responsable;

    @Getter
    @Setter
    public static class ResponsableDTO {
        private String nombre;
        private String apellido;
        private String dui;
        private String telefono;
        private String parentesco;
    }
}
