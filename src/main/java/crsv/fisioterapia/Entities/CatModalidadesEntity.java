package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "CATMODALIDADES")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class CatModalidadesEntity {

    @Id
    @Column(name = "IDMODALIDAD")
    private Long id;

    @Column(name = "NOMBREMODALIDAD", length = 50)
    private String nombreModalidad;
}
