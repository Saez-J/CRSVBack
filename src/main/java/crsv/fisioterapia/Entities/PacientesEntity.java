package crsv.fisioterapia.Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDate;

@Entity
@Table(name = "PACIENTES")
@Getter
@Setter
@ToString(exclude = {"expediente", "responsable"})
@EqualsAndHashCode(exclude = {"expediente", "responsable"})
public class PacientesEntity {

    @Id
    @Column(name = "IDPACIENTE")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_Pacientes")
    @SequenceGenerator(name = "seq_Pacientes", sequenceName = "seq_Pacientes", allocationSize = 1)
    private Long id;

    @Column(name = "NOMBRE", length = 255)
    private String nombre;

    @Column(name = "DUI", length = 10)
    private String dui;

    @Column(name = "DUE", length = 7)
    private String due;

    @Column(name = "FECHANACIMIENTO")
    private LocalDate fechaNacimiento;

    @Column(name = "TELEFONO", length = 9)
    private String telefono;

    @Column(name = "MUNICIPIO", length = 50)
    private String municipio;

    @Column(name = "DIRECCION", length = 400)
    private String direccion;

    @Column(name = "ESCOLARIDAD", length = 50)
    private String escolaridad;

    @Column(name = "ESTADOCIVIL", length = 50)
    private String estadoCivil;

    // FK a Expedientes
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "IDEXPEDIENTE", referencedColumnName = "IDEXPEDIENTE")
    @JsonIgnoreProperties("pacientes")
    private ExpedientesEntity expediente;

    // FK a Departamentos
    @ManyToOne
    @JoinColumn(name = "IDDEPARTAMENTO", referencedColumnName = "IDDEPARTAMENTO")
    private DepartamentosEntity departamento;

    // Relación inversa con Responsable (un paciente puede tener un responsable)
    @OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("paciente")
    private ResponsableEntity responsable;
}
