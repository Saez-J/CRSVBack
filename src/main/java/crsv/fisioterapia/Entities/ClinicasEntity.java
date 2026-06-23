package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "CLINICAS")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ClinicasEntity {

    @Id
    @Column(name = "IDCLINICA")
    private Long id;

    @Column(name = "NOMBRECLINICA", length = 25)
    private String nombreClinica;
}