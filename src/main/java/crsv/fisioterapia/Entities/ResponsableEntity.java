package crsv.fisioterapia.Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "RESPONSABLES")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponsableEntity {

    @Id
    @Column(name = "IDRESPONSABLE")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_responsables")
    @SequenceGenerator(name = "seq_responsables", sequenceName = "seq_Responsables", allocationSize = 1)
    private Long id;

    @Column(name = "NOMBRERESPONSABLE", nullable = false, length = 100)
    private String nombre;

    @Column(name = "APELLIDORESPONSABLE", nullable = false, length = 100)
    private String apellido;

    @Column(name = "DUI", length = 10)
    private String dui;

    @Column(name = "TELEFONORESPONSABLE", nullable = false, length = 9)
    private String telefono;

    @Column(name = "PARENTESCO", nullable = false, length = 50)
    private String parentesco;

    @OneToOne
    @JoinColumn(name = "IDPACIENTE", referencedColumnName = "IDPACIENTE", nullable = false)
    @JsonIgnoreProperties("responsable")
    private PacientesEntity paciente;
}
