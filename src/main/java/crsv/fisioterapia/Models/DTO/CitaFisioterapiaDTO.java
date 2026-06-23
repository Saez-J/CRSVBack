package crsv.fisioterapia.Models.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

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

    private String evaluacionPalpatoria;
    private String tono;
    private String trofismo;
    private String piel;
    private String inflamacion;
    private String cicatriz;
    private String estadoPiel;
    private String edema;
    private String sensibilidadSuperficial;
    private String sensibilidadProfunda;
    private String examenPostural;
    private String evaluacionMuscular;
    private String evaluacionArticular;
    private String pruebasARealizar;
    private String positivoNegativo;
    private String observaciones;
    private String usoAditamentos;
    private String usoAditamentoTipo;
    private String objetivosPlanTratamiento;

    // Mapeo híbrido de marchas y apoyos
    private Long idTipoMarcha;        // Puede venir null si escribe texto libre
    private String detalleMarchaExtra; // Puede venir null si selecciona botón fijo
    private Long idTipoApoyo;         // Puede venir null si escribe texto libre
    private String detalleApoyoExtra;  // Puede venir null si selecciona botón fijo

    @NotNull(message = "El ID del paciente es necesario")
    private Long idPaciente;

    @NotNull(message = "El ID del expediente es necesario")
    private Long idExpediente;

    @NotNull(message = "El ID del licenciado es necesario")
    private Long idLicenciado;
}