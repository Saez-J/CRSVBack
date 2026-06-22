package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="DEPARTAMENTOS")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DepartamentosEntity {
    @Id
    @Column(name = "IDDEPARTAMENTO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_Departamentos")
    @SequenceGenerator(name = "seq_Departamentos", sequenceName = "seq_Departamentos", allocationSize = 1)
    private Long id;

    @Column(name = "DEPARTAMENTO")
    private String nombre;
}
