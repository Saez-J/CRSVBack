package crsv.fisioterapia.Models.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class CitaFisioterapiaDTO {

    private Long id;

    @NotNull(message = "La edad es obligatoria")
    private Integer edad;

    @NotBlank(message = "El sexo es obligatorio")
    private String sexo;

    @NotBlank(message = "El número de recibo es obligatorio")
    private String numeroRecibo;

    @NotBlank(message = "La historia clínica es obligatoria")
    private String historiaClinica;

    private String objetivosPlanTratamiento;

    @NotNull(message = "El ID del paciente es necesario")
    private Long idPaciente;

    @NotNull(message = "El ID del licenciado es necesario")
    private Long idLicenciado;

    // IDs de modalidades y técnicas seleccionadas (pueden ser varios)
    private List<Long> idsModalidades;
    private List<Long> idsTecnicas;

    // Para lectura: devuelve los detalles del plan de tratamiento
    private List<DetalleDTO> detallesPlanTratamiento;

    @Getter
    @Setter
    public static class DetalleDTO {
        private Long idDetalle;
        private Long idModalidad;
        private String nombreModalidad;
        private Long idTecnica;
        private String nombreTecnica;
    }
}
