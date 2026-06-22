package crsv.fisioterapia.Entities;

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
@ToString
@EqualsAndHashCode
public class PacientesEntity {

    @Id
    @Column(name = "IDPACIENTE")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_Pacientes")
    @SequenceGenerator(name = "seq_Pacientes", sequenceName = "seq_Pacientes", allocationSize = 1)
    private Long id;

    // Se mapea a la columna física en Oracle. Asegúrate de haber ejecutado:
    // ALTER TABLE PACIENTES ADD NOMBRE VARCHAR2(255);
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
    private ResponsableEntity responsable;
}