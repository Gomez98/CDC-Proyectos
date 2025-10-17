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
@Table(name="TAB_interOper_EnfermedadMetodo_Condicion")
public class EnfMetodoCondicion extends BaseEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="inIdReglaCondicion") private Integer id;
    @Column(name="inIdEnfermedadMetodo") private Integer idEnfermedadMetodo;
    @Column(name="inIdCondicion") private Integer idCondicion;
}
