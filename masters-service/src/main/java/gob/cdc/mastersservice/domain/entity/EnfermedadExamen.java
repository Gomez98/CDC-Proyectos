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
@Table(name="TAB_interOper_EnfermedadExamenes")
public class EnfermedadExamen extends BaseEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="inIdEnfermedadExamen") private Integer id;
    @Column(name="inIdEnfermedad") private Integer idEnfermedad;
    @Column(name="inIdExamen") private Integer idExamen;
}
