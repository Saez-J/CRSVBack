package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "LICENCIADOS")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class LicenciadosEntity {

    @Id
    @Column(name = "IDLICENCIADO")
    // 🔥 Añadimos la generación automática con la secuencia de Oracle
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_Licenciados")
    @SequenceGenerator(name = "seq_Licenciados", sequenceName = "seq_Licenciados", allocationSize = 1)
    private Long id;

    // Relación muchos a uno con Usuarios
    @ManyToOne
    @JoinColumn(name = "IDUSUARIO", referencedColumnName = "IDUSUARIO", nullable = false)
    private UsuariosEntity usuario;

    // Relación muchos a uno con Clínicas
    @ManyToOne
    @JoinColumn(name = "IDCLINICA", referencedColumnName = "IDCLINICA", nullable = false)
    private ClinicasEntity clinica;
}