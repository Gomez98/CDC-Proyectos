package gob.cdc.mastersservice.domain.entity;

import gob.cdc.mastersservice.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name = "MAE_interOper_tipo_documento")
public class TipoDocumento extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "inTipoDoc") private Integer id;

    @Column(name = "inTipoDoc_CDC") private Integer idCdc;
    @Column(name = "vcTipoDoc_Minsa", length = 20) private String tipoMinsa;
    @Column(name = "vcTipoDoc_Descripcion", length = 200) private String descripcion;
}
