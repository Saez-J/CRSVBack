package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="USUARIOS")
@Getter @Setter @ToString @EqualsAndHashCode
public class UsuariosEntity {
    @Id
    @Column(name = "IDUSUARIO")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_Usuarios")
    @SequenceGenerator(name = "seq_Usuarios", sequenceName = "seq_Usuarios", allocationSize = 1)
    private Long id;

    @Column(name = "NOMBREUSUARIO")
    private String nombre;

    @Column(name = "APELLIDOUSUARIO")
    private String apellido;

    @Column(name = "CORREO")
    private String email;

    @Column(name = "CONTRASENIA")
    private String contrasenia;
}
