package gob.cdc.mastersservice.domain;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter; import lombok.Setter;
import java.time.LocalDateTime;

@Getter @Setter
@MappedSuperclass
public abstract class BaseEntity {
    @Column(name = "biEliminado") private Boolean eliminado = false;
    @Column(name = "dtAudit_FechaCreacion") private LocalDateTime fechaCreacion;
    @Column(name = "dtAudit_FechaModificacion") private LocalDateTime fechaModificacion;
    @Column(name = "chAudit_TipoOperacion") private String tipoOperacion;
    @Column(name = "inAudit_IdUsuario") private Integer idUsuario;
    @Column(name = "vcAudit_NombreSistema") private String nombreSistema;
    @Column(name = "vcAudit_NombreModulo") private String nombreModulo;
    @Column(name = "vcAudit_NombreProcedimiento") private String nombreProcedimiento;
}
