package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "CITAFISIOTERAPIA")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CitaFisioterapiaEntity {

    @Id
    @Column(name = "IDCITAFISIOTERAPIA")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_CitaFisioterapia")
    @SequenceGenerator(name = "seq_CitaFisioterapia", sequenceName = "seq_CitaFisioterapia", allocationSize = 1)
    private Long id;

    @Column(name = "EDAD")
    private Integer edad;

    @Column(name = "SEXO")
    private String sexo;

    @Column(name = "NUMERORECIBO")
    private String numeroRecibo;

    @Column(name = "HISTORIACLINICA")
    private String historiaClinica;

    @Column(name = "EVALUACIONPALPATORIA")
    private String evaluacionPalpatoria;

    @Column(name = "TONO")
    private String tono;

    @Column(name = "TROFISMO")
    private String trofismo;

    @Column(name = "PIEL")
    private String piel;

    @Column(name = "INFLAMACION")
    private String inflamacion;

    @Column(name = "CICATRIZ")
    private String cicatriz;

    @Column(name = "ESTADOPIEL")
    private String estadoPiel;

    @Column(name = "EDEMA")
    private String edema;

    @Column(name = "SENSIBILIDADSUPERFICIAL")
    private String sensibilidadSuperficial;

    @Column(name = "SENSIBILIDADPROFUNDA")
    private String sensibilidadProfunda;

    @Column(name = "EXAMENPOSTURAL")
    private String examenPostural;

    @Column(name = "EVALUACIONMUCULAR")
    private String evaluacionMuscular;

    @Column(name = "EVALUACIONARTICULAR")
    private String evaluacionArticular;

    @Column(name = "PRUEBASAREALIZAR")
    private String pruebasARealizar;

    @Column(name = "POSITIVONEGATIVO")
    private String positivoNegativo;

    @Column(name = "OBSERVACIONES")
    private String observaciones;

    @Column(name = "USOADITAMENTOS")
    private String usoAditamentos; // 'S' o 'N'

    @Column(name = "USOADITAMENTOTIPO")
    private String usoAditamentoTipo;

    @Column(name = "OBJETIVOSPLANTRATAMIENTO")
    private String objetivosPlanTratamiento;

    // --- NUEVOS CAMPOS HÍBRIDOS PARA TEXTO LIBRE ---
    @Column(name = "DETALLEMARCHAEXTRA")
    private String detalleMarchaExtra;

    @Column(name = "DETALLEAPOYOEXTRA")
    private String detalleApoyoExtra;

    // --- RELACIONES CON TABLAS MAESTRAS (OPCIONALES) ---
    @ManyToOne
    @JoinColumn(name = "IDTIPOMARCHA", referencedColumnName = "IDTIPOMARCHA")
    private TiposMarchasEntity tipoMarcha;

    @ManyToOne
    @JoinColumn(name = "IDTIPOAPOYO", referencedColumnName = "IDTIPOAPOYO")
    private TiposApoyosEntity tipoApoyo;

    // --- RELACIONES OBLIGATORIAS ---
    @ManyToOne
    @JoinColumn(name = "IDPACIENTE", referencedColumnName = "IDPACIENTE")
    private PacientesEntity paciente;

    @ManyToOne
    @JoinColumn(name = "IDEXPEDIENTE", referencedColumnName = "IDEXPEDIENTE")
    private ExpedientesEntity expediente;

    @ManyToOne
    @JoinColumn(name = "IDLICENCIADO", referencedColumnName = "IDLICENCIADO")
    private LicenciadosEntity licenciado;
}