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
@Table(name="TAB_interOper_ApiUsuario")
public class ApiUsuario extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="inIdApiUsuario") private Integer id;

    @Column(name="inIdEmpresa") private Integer idEmpresa; // FK por id
    @Column(name="vcClient_Usuario", length=100) private String usuario;
    @Column(name="vcClient_Nombre", length=100) private String nombre;
    @Column(name="vcClient_Contrasenia", length=200) private String contrasenia;
    @Column(name="inClient_Token_val_hours") private Integer tokenHoras;
    @Column(name="inClient_Expiracion") private java.time.LocalDateTime expiracion;
}
