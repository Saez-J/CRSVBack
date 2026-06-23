package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Entity
@Table(name = "CITAFISIOTERAPIA")
@Getter
@Setter
@ToString(exclude = "detalles")
@EqualsAndHashCode(exclude = "detalles")
public class CitaFisioterapiaEntity {

    @Id
    @Column(name = "IDCITAFISIOTERAPIA")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_CitaFisioterapia")
    @SequenceGenerator(name = "seq_CitaFisioterapia", sequenceName = "seq_CitaFisioterapia", allocationSize = 1)
    private Long id;

    @Column(name = "EDAD")
    private Integer edad;

    @Column(name = "SEXO", length = 9)
    private String sexo;

    @Column(name = "NUMERORECIBO", length = 50)
    private String numeroRecibo;

    @Column(name = "HISTORIACLINICA", length = 2000)
    private String historiaClinica;

    @Column(name = "OBJETIVOSPLANTRATAMIENTO", length = 2000)
    private String objetivosPlanTratamiento;

    // Relación con Pacientes
    @ManyToOne
    @JoinColumn(name = "IDPACIENTE", referencedColumnName = "IDPACIENTE", nullable = false)
    private PacientesEntity paciente;

    // Relación con Licenciados
    @ManyToOne
    @JoinColumn(name = "IDLICENCIADO", referencedColumnName = "IDLICENCIADO", nullable = false)
    private LicenciadosEntity licenciado;

    // Relación inversa con DetallePlanTratamiento (uno a muchos)
    @OneToMany(mappedBy = "citaFisioterapia", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetallePlanTratamientoEntity> detalles;
}
