package gob.cdc.mastersservice.domain.entity;

import gob.cdc.mastersservice.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name="TAB_Interop_EmpresasIntegrada")
public class Empresa extends BaseEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="inIdEmpresa") private Integer id;
    @Column(name="vcEntidad_RazonSocial", length=200) private String razonSocial;
    @Column(name="vcEntidad_RUC", length=11) private String ruc;
}