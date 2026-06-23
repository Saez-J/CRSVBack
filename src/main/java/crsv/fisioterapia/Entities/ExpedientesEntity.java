package crsv.fisioterapia.Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="EXPEDIENTES")
@Getter
@Setter
@ToString(exclude = "paciente") // Evita recursión en el toString() de Lombok
@EqualsAndHashCode(exclude = "paciente") // Evita recursión en el hashCode() de Lombok
public class ExpedientesEntity {
    @Id
    @Column(name = "IDEXPEDIENTE")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_Expedientes")
    @SequenceGenerator(name = "seq_Expedientes", sequenceName = "seq_Expedientes", allocationSize = 1)
    private Long id;

    @Column(name = "EXPEDIENTE")
    private Long numeroExpediente;

    @OneToOne(mappedBy = "expediente")
    @JsonIgnoreProperties("expediente") // Rompe el bucle infinito al serializar a JSON
    private PacientesEntity paciente;
}