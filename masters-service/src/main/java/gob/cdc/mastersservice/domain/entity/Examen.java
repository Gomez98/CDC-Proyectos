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
@Table(name="MAE_interOper_Examenes")
public class Examen extends BaseEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="inIdExamen") private Integer id;
    @Column(name="vcExamen_Codigo", length=50) private String codigo;
    @Column(name="vcExamen_Descripcion", length=200) private String descripcion;
    @Column(name="inIdTipoMetodo") private Integer idTipoMetodo;
}
