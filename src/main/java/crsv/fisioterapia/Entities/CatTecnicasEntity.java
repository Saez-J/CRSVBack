package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "CATTECNICAS")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CatTecnicasEntity {

    @Id
    @Column(name = "IDTECNICA")
    private Long id;

    @Column(name = "NOMBRETECNICA", length = 50)
    private String nombreTecnica;
}
