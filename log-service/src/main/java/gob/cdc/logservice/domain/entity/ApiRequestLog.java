package gob.cdc.logservice.domain.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "TAB_interOper_Api_RequestLog",
        indexes = {
                @Index(name="idx_req_endpoint", columnList = "vcApiReq_Endpoint"),
                @Index(name="idx_req_method", columnList = "vcApiReq_Http_Method"),
                @Index(name="idx_req_status", columnList = "vcApiReq_Resp_Status"),
                @Index(name="idx_req_ip", columnList = "vcApiReq_Ip_Address"),
                @Index(name="idx_req_created", columnList = "dtAudit_FechaCreacion")
        }
)
public class ApiRequestLog {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="inIdRequest") private Integer id;

    @Column(name="inIdApiUsuario", nullable=false) private Integer apiUsuarioId;
    @Column(name="vcApiReq_Endpoint", length=100, nullable=false) private String endpoint;
    @Column(name="vcApiReq_Http_Method", length=100, nullable=false) private String httpMethod;
    @Column(name="vcApiReq_Payload", length=2000) private String requestPayload;
    @Column(name="vcApiReq_Resp_Status", length=100) private String responseStatus;
    @Column(name="vcApiReq_Resp_Payload", length=2000) private String responsePayload;
    @Column(name="vcApiReq_Ip_Address", length=100) private String ipAddress;
    @Column(name="vcApiReq_Usuario_Agent", length=100) private String userAgent;
    @Column(name="dtAudit_FechaCreacion", nullable=false) private LocalDateTime createdAt;

}
