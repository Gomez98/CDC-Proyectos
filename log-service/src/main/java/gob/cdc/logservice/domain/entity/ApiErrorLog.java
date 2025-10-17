// src/main/java/gob/cdc/logservice/domain/entity/ApiErrorLog.java
package gob.cdc.logservice.domain.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name="TAB_interOper_Api_ErrorLog",
        indexes = {
                @Index(name="idx_err_req", columnList="inIdRequest"),
                @Index(name="idx_err_status", columnList="vcApiError_Resp_status"),
                @Index(name="idx_err_created", columnList="dtAudit_FechaCreacion")
        }
)
public class ApiErrorLog {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="inIdError") private Integer id;

    @Column(name="inIdRequest", nullable=false) private Integer requestId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="inIdRequest", referencedColumnName="inIdRequest", insertable=false, updatable=false)
    private ApiRequestLog request; // solo lectura para armar la vista

    @Column(name="vcApiError_Resp_status", length=100) private String responseStatus;
    @Column(name="vcApiError_message", length=200) private String message;
    @Column(name="vcApiError_data", length=100) private String data;
    @Column(name="dtAudit_FechaCreacion", nullable=false) private LocalDateTime createdAt;
}
