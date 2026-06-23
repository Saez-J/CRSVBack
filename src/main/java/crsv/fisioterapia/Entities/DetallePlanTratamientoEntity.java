package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "DETALLEPLANTRATAMIENTO")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class DetallePlanTratamientoEntity {

    @Id
    @Column(name = "IDDETALLE")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_DetallePlan")
    @SequenceGenerator(name = "seq_DetallePlan", sequenceName = "seq_DetallePlan", allocationSize = 1)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "IDCITAFISIOTERAPIA", referencedColumnName = "IDCITAFISIOTERAPIA", nullable = false)
    private CitaFisioterapiaEntity citaFisioterapia;

    @ManyToOne
    @JoinColumn(name = "IDMODALIDAD", referencedColumnName = "IDMODALIDAD")
    private CatModalidadesEntity modalidad;

    @ManyToOne
    @JoinColumn(name = "IDTECNICA", referencedColumnName = "IDTECNICA")
    private CatTecnicasEntity tecnica;
}
