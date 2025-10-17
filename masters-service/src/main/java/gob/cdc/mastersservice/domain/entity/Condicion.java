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
@Table(name="TAB_interOper_Condicion")
public class Condicion extends BaseEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="inIdCondicion") private Integer id;
    @Column(name="vcCondicion_Descripcion", length=200) private String descripcion;
    @Column(name="vcCondicion_AbrevSql", length=2) private String abrevSql;
    @Column(name="biAplicaCondicion") private Boolean aplica = true;
}
