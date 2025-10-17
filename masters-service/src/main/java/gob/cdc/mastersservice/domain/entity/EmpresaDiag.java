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
@Table(name="TAB_interOper_Empresa_diagno")
public class EmpresaDiag extends BaseEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="inIdEmpresaDiag") private Integer id;
    @Column(name="inIdEmpresa") private Integer idEmpresa;
    @Column(name="inIdDiag") private Integer idDiag;
    @Column(name="chcie_10", length=10) private String cie10;
}
