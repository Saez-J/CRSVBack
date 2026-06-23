package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "TIPOSMARCHAS")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TiposMarchasEntity {

    @Id
    @Column(name = "IDTIPOMARCHA")
    private Long id;

    @Column(name = "TIPOMARCHA", length = 30)
    private String tipoMarcha;
}