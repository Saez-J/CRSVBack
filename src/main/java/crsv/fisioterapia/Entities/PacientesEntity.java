package crsv.fisioterapia.Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.time.LocalDate;

@Entity
@Table(name="PACIENTES")
@Getter
@Setter
@ToString(exclude = {"expediente", "responsable"}) // Evita recursión de Lombok
@EqualsAndHashCode(exclude = {"expediente", "responsable"}) // Evita recursión de Lombok
public class PacientesEntity {

    @Id
    @Column(name = "IDPACIENTE")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_Pacientes")
    @SequenceGenerator(name = "seq_Pacientes", sequenceName = "seq_Pacientes", allocationSize = 1)
    private Long id;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "DUI")
    private String dui;

    @Column(name = "DUE")
    private String due;

    @Column(name = "FECHANACIMIENTO")
    private LocalDate fechaNacimiento;

    @Column(name = "TELEFONO")
    private String telefono;

    @Column(name = "MUNICIPIO")
    private String municipio;

    @Column(name = "DIRECCION")
    private String direccion;

    @Column(name = "ESCOLARIDAD")
    private String escolaridad;

    @Column(name = "ESTADOCIVIL")
    private String estadoCivil;

    // Relación uno a uno con la tabla Expedientes
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "IDEXPEDIENTE", referencedColumnName = "IDEXPEDIENTE")
    @JsonIgnoreProperties("paciente") // Rompe el bucle infinito al serializar a JSON
    private ExpedientesEntity expediente;

    // Relación muchos a uno con Usuarios
    @ManyToOne
    @JoinColumn(name = "IDUSUARIO", referencedColumnName = "IDUSUARIO")
    private UsuariosEntity usuario;

    // Relación muchos a uno con Departamentos
    @ManyToOne
    @JoinColumn(name = "IDDEPARTAMENTO", referencedColumnName = "IDDEPARTAMENTO")
    private DepartamentosEntity departamento;

    // Relación inversa con ResponsableEntity
    @OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("paciente") // Aseguramos romper ciclo también con el responsable si es bidireccional
    private ResponsableEntity responsable;
}