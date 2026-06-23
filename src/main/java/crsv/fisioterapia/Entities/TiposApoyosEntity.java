package crsv.fisioterapia.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "TIPOSAPOYOS")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class TiposApoyosEntity {

    @Id
    @Column(name = "IDTIPOAPOYO")
    private Long id;

    @Column(name = "TIPOAPOYO", length = 30)
    private String tipoApoyo;
}