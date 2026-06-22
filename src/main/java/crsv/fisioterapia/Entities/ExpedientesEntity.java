package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="EXPEDIENTES")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ExpedientesEntity {
    @Id
    @Column(name = "IDEXPEDIENTE")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_Expedientes")
    @SequenceGenerator(name = "seq_Expedientes", sequenceName = "seq_Expedientes", allocationSize = 1)
    private Long id;

    @Column(name = "EXPEDIENTE")
    private Long numeroExpediente;
}
