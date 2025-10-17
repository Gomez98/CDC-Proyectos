package gob.cdc.mastersservice.domain.entity;

import gob.cdc.mastersservice.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="TAB_interOper_EnfermedadMetodo")
public class EnfermedadMetodo extends BaseEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="inIdEnfermedadMetodo") private Integer id;
    @Column(name="inIdTipoMetodo") private Integer idTipoMetodo;
    @Column(name="inIdEnfermedad") private Integer idEnfermedad;
    @Column(name="chClasificacion", length=1) private String clasificacion;
}
